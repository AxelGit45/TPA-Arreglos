import java.time.LocalDate;

public class NecesidadRecurrente extends Necesidad {

  private LocalDate fechaInicioPedido;
  private int cantidadRequerida;

  private int cantidadRecibidad;
  private ComprobarFechaEstablecida periodoEstablecido;

  public NecesidadRecurrente(Bien categoria, String descripcion, int cantidadRequerida, ComprobarFechaEstablecida periodo) {
    super(categoria, descripcion);
    validarConstructor(cantidadRequerida,periodo);
    this.cantidadRequerida = cantidadRequerida;
    this.cantidadRecibidad = 0;
    this.fechaInicioPedido = LocalDate.now();
    this.periodoEstablecido = periodo;
  }

  public void registrarItems(int cantidad){
    cantidadRecibidad += cantidad;
  }

  private boolean verificarCantiadadNecesaria(){
    return  cantidadRecibidad >= cantidadRequerida;
  }

  public void setCantidadRecibidad(int cantidadRecibidad) {
    this.cantidadRecibidad = cantidadRecibidad;
  }

  public void setFechaInicioPedido(LocalDate fechaInicioPedido) {
    this.fechaInicioPedido = fechaInicioPedido;
  }

  public void renovarPeriodo(){
    LocalDate hoy = LocalDate.now();
    if(necesidadSatisfecha()){
      setFechaInicioPedido(hoy);
      setCantidadRecibidad(0);
    }
  }

  private boolean verificarPeriodo(){
    return periodoEstablecido.cumplePeriodo(fechaInicioPedido,LocalDate.now());
  }

  @Override
  public boolean necesidadSatisfecha() {
    return  verificarCantiadadNecesaria() && verificarPeriodo();
  }

  private void validarConstructor( int cantidadRequerida, ComprobarFechaEstablecida periodo) {
    if ( periodo == null){
      throw new ErrorParametrosConstructor("Se necesita un periodo establecido");
    }

    if(cantidadRequerida <= 0 ){
      throw new ErrorParametrosConstructor("CantidadRequerida debe ser un numero positivo");
    }
  }
}
