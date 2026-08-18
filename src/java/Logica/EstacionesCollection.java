package logica;

import java.util.ArrayList;

public class EstacionesCollection {
    private static EstacionesCollection instance;
    private ArrayList<EstacionMeteorologica> estaciones;

    private EstacionesCollection() {
        estaciones = new ArrayList<>();
    }

    public static EstacionesCollection getInstance() {
        if (instance == null) {
            instance = new EstacionesCollection();
        }
        return instance;
    }

    public int cantidadEstaciones() {
        return estaciones.size();
    }

    public boolean pertenece(EstacionMeteorologica e) {
        return estaciones.contains(e);
    }

    public void agregarEstacion(EstacionMeteorologica e) {
        if (!pertenece(e)) {
            estaciones.add(e);
        }
    }

    public ArrayList<EstacionMeteorologica> getEstaciones() {
        return estaciones;
    }

    public EstacionMeteorologica getMinima() {
        EstacionMeteorologica min = estaciones.get(0);
        for(int i=1; i<estaciones.size(); i++){
            if(estaciones.get(i).getTemperatura() < min.getTemperatura()){
                min = estaciones.get(i);
            }
        }
        return min;
    }

    public EstacionMeteorologica getMaxima() {
        EstacionMeteorologica max = estaciones.get(0);
        for(int i=1; i<estaciones.size(); i++){
            if(estaciones.get(i).getTemperatura() > max.getTemperatura()){
                max = estaciones.get(i);
            }
        }
        return max;
    }

    public double getPromedio() {
        double suma = 0;
        for(int i=0; i<estaciones.size(); i++){
            suma = suma + estaciones.get(i).getTemperatura();
        }
        return suma / estaciones.size();
    }
}