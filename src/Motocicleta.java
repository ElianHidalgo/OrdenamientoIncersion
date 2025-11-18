public class Motocicleta {
    private int codigo;
    private String marva;
    private int cilindraje;
    private int anio;
    private float precio;

    public Motocicleta(int codigo, String marva, int cilindraje, int anio, float precio) {
        this.codigo = codigo;
        this.marva = marva;
        this.cilindraje = cilindraje;
        this.anio = anio;
        this.precio = precio;
    }


    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getMarva() {
        return marva;
    }

    public void setMarva(String marva) {
        this.marva = marva;
    }

    public int getCilindraje() {
        return cilindraje;
    }

    public void setCilindraje(int cilindraje) {
        this.cilindraje = cilindraje;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public float getPrecio() {
        return precio;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Motocicleta" +
                "\ncodigo=" + codigo +
                "\nmarva='" + marva + '\'' +
                "\ncilindraje=" + cilindraje +
                "\nanio=" + anio +
                "\nprecio=" + precio;
    }
}
