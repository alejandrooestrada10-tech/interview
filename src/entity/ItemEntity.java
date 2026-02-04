package entity;

@Entity
public class ItemEntity {

  @NotNull
  public double peso;
  @NotNull
  public double volumen;

  public double getPeso() {
    return peso;
  }

  public void setPeso(double peso) {
    this.peso = peso;
  }

  public double getVolumen() {
    return volumen;
  }

  public void setVolumen(double volumen) {
    this.volumen = volumen;
  }
}
