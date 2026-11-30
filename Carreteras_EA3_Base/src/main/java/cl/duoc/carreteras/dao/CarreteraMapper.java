package cl.duoc.carreteras.dao;

import cl.duoc.carreteras.model.Carretera;
import cl.duoc.carreteras.model.CarreteraConcesionada;
import cl.duoc.carreteras.model.CarreteraEstatal;

import java.sql.ResultSet;
import java.sql.SQLException;

public final class CarreteraMapper {

    private static final int ID_CONCESIONADA = 1;
    private static final int ID_ESTATAL = 2;
    private CarreteraMapper() {}

    public static Carretera mapear (ResultSet rs) throws SQLException {
        int id_tipo = rs.getInt("id_tipo");
        String codigo = rs.getString("codigo");
        int numeroPistas = rs.getInt("numero_pistas");
        double longitudKm = rs.getDouble("longitud_km");
        Carretera carretera;

        if (id_tipo == ID_CONCESIONADA) {
            double tarifaPeaje = rs.getDouble("tarifa_peaje");
            boolean iluminada= rs.getInt("iluminada") ==1;
            boolean tagHabilitado = rs.getInt("tag_habilitado") == 1;
            CarreteraConcesionada concesionada = new CarreteraConcesionada(codigo, numeroPistas, longitudKm,
            tarifaPeaje, iluminada);
            concesionada.setTagHabilitado(tagHabilitado);
            carretera= concesionada;
        }else if (id_tipo == ID_ESTATAL) {
            double altitudMaxima = rs.getDouble("altitud_maxima");
            carretera = new CarreteraEstatal(codigo,numeroPistas, longitudKm,altitudMaxima);
        } else{
            throw new SQLException("Tipo de carretera no reconocida.");
        }
        carretera.setId(rs.getInt("id"));
        return carretera;
    }
}
