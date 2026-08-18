package logica;

public class EstacionMeteorologica {
    private String nombre;
    private String ciudad;
    private double temperatura;

    public EstacionMeteorologica(String nombre, String ciudad, double temperatura) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.temperatura = temperatura;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }
}