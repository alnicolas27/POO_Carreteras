package cl.duoc.carreteras.dao;

import cl.duoc.carreteras.model.Carretera;
import cl.duoc.carreteras.model.CarreteraConcesionada;
import cl.duoc.carreteras.model.CarreteraEstatal;

import java.sql.ResultSet;
import java.sql.SQLException;

public final class CarreteraMapper {
    public static Carretera mapear (ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String id_tipo = rs.getString("id_tipo");
        String codigo = rs.getString("codigo");
        int numeroPistas = rs.getInt("numero_pistas");
        double longitudKm = rs.getDouble("longitud_km");
        Carretera carretera;

        if (CarreteraConcesionada.TIPO.equals(id_tipo)) {
            double tarifaPeaje = rs.getDouble("tarifa_peaje");
            boolean iluminada= rs.getBoolean("iluminada");
            boolean tagHabilitado = rs.getBoolean("tag_habilitado");
            carretera = new CarreteraConcesionada(codigo, numeroPistas, longitudKm,
            tarifaPeaje, iluminada);
        }else if (CarreteraEstatal.TIPO.equals(id_tipo)) {
            double altitudMaxima = rs.getDouble("altitud_maxima");
            carretera = new CarreteraEstatal(codigo,numeroPistas, longitudKm,altitudMaxima);
        } else{
            throw new SQLException("Tipo de carretera no reconocida.");
        }
        carretera.setId(id);
        return carretera;

    }
}
