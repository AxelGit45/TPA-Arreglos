import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Donacion {
  private String nombreDonante;
  private List<Bien> bienes;
  private int id;
  private String descripcionGeneral;

  private EstadoDeLaDonacion estado;
  private List<EstadoDeLaDonacion> historialDeEstados;
  private Boolean realizada;
  private EstadoDonacion estadoDonacion;

  public List<Bien> getBienes() {
    return bienes;
  }

  public String getNombreDonante() {
    return nombreDonante;
  }

  public Donacion(String nombreDonante, List<Bien> bienes, int id, String descripcionGeneral, EstadoDonacion estadoDonacion) {
    validarConstructor(nombreDonante, bienes, id, descripcionGeneral, estadoDonacion);
    this.descripcionGeneral = descripcionGeneral;
    this.nombreDonante = nombreDonante;
    this.bienes = bienes;
    this.estado = new Deposito();
    this.historialDeEstados = new ArrayList<>();
    this.id = id;
    this.realizada = false;
    this.estadoDonacion = estadoDonacion;
  }

  public void agregarEstadoAHistorial(EstadoDeLaDonacion estadoParaAgregar) {
    historialDeEstados.add(estadoParaAgregar);
  }

  private void validarConstructor(String nombreDonante, List<Bien> bienes, int id,String descripcionGeneral, EstadoDonacion estadoDonacion) {
    if(nombreDonante == null || bienes == null || id <= 0 || descripcionGeneral == null || estadoDonacion == null){
      throw new ErrorParametrosConstructor("Faltan parámetros en el constructor."); //MISMO MENSAJE QUE EL BIEN
    }
  }

  public void setEstado(EstadoDeLaDonacion estado) {  //GENERA PROBLEMAS EL SETTER
    this.estado = estado;
  }
  //---------------------------------DonacionService----------------------------------

  private String generarClaveParaHash(Bien bien) {
    String subcategoria = bien.getSubcategoria();

    if(bien.getTipoDelBien() instanceof Perecedero perecedero) {
      return subcategoria + '/' + perecedero.getFechaVencimiento();
    }

    return subcategoria;
  }

  public List<Donacion> dividirPorSubcategoria(Donacion donacionOriginal){

    Map<String, List<Bien>> bienesporSubcategoria = new HashMap<>();

    for(Bien bien : donacionOriginal.getBienes()) {
      String subcategoria = generarClaveParaHash(bien);
      bienesporSubcategoria.computeIfAbsent(subcategoria, nombreSubcategoria -> new ArrayList<>()).add(bien);
    }

    List<Donacion> donacionesPorSubcategoria = new ArrayList<>();
    for(List<Bien> bienesDeLaSubcategoria  : bienesporSubcategoria.values()) {
      donacionesPorSubcategoria.add(
          new Donacion(donacionOriginal.getNombreDonante(), bienesDeLaSubcategoria, 1, "", EstadoDonacion.ENDEPOSITO));
    }

    return donacionesPorSubcategoria;
  }
}
