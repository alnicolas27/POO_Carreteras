package cl.duoc.carreteras.dao;

import cl.duoc.carreteras.conexion.ConexionBD;
import cl.duoc.carreteras.model.Carretera;
import cl.duoc.carreteras.model.CarreteraConcesionada;
import cl.duoc.carreteras.model.CarreteraEstatal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CarreteraDaoOracle implements CarreteraDAO {

    private static final String SELECT_ALL = "SELECT * FROM carretera";
    private static final String INSERT_CONCESIONADA = "INSERT INTO carretera (id_tipo, codigo,numero_pistas,longitud_km, tarifa_peaje,iluminada,tag_habilitado) VALUES (1,?,?,?,?,?,?)";
    private static final String INSERT_ESTATAL = "INSERT INTO carretera (id_tipo, codigo,numero_pistas, longitud_km,altitud_maxima) VALUES (2,?,?,?,?)";
    private static final String UPDATE_CONCESIONADA = "UPDATE carretera SET numero_pistas=?,longitud_km=?, tarifa_peaje=?,iluminada=? WHERE id=?";
    private static final String UPDATE_ESTATAL = "UPDATE carretera SET numero_pistas=?, longitud_km=?,altitud_maxima=? WHERE id=?";
    private static final String DELETE = "DELETE FROM carretera WHERE id = ?";

    public CarreteraDaoOracle() {
    }


    @Override
    public List<Carretera> obtenerTodos() throws PersistenciaException {
        ArrayList<Carretera> carreteras = new ArrayList<>();
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_ALL);
            ResultSet rs = ps.executeQuery()){
            while (rs.next()) {
                carreteras.add(CarreteraMapper.mapear(rs));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al obtener las carreteras.");
        }
        return carreteras;
    }


    @Override
    public void insertar(Carretera carretera) throws PersistenciaException {
        if (carretera instanceof CarreteraConcesionada carreteraConcesionada) {
            try (Connection con = ConexionBD.getConnection();
                 PreparedStatement ps = con.prepareStatement(INSERT_CONCESIONADA);
            ) {
                //el id_tipo no se pone por el VALUES (1) al inicio de la insercion
                ps.setString(1, carreteraConcesionada.getCodigo());
                ps.setInt(2, carreteraConcesionada.getNumeroPistas());
                ps.setDouble(3, carreteraConcesionada.getLongitudKm());
                ps.setDouble(4, carreteraConcesionada.getTarifaPeaje());
                ps.setInt(5, carreteraConcesionada.isIluminada() ? 1 : 0);
                ps.setInt(6, carreteraConcesionada.isTagHabilitado() ? 1 : 0);
                ps.executeUpdate();
            } catch (SQLException e) {
                throw new PersistenciaException("Error al insertar, el error es: " + e.getMessage() + ' ' + e.getLocalizedMessage());
            }
        } else if (carretera instanceof CarreteraEstatal carreteraEstatal) {
            try (Connection con = ConexionBD.getConnection();
                 PreparedStatement ps = con.prepareStatement(INSERT_ESTATAL);) {
                //el id_tipo no se pone por el VALUES (1) al inicio de la insercion
                ps.setString(1, carreteraEstatal.getCodigo());
                ps.setInt(2, carreteraEstatal.getNumeroPistas());
                ps.setDouble(3, carreteraEstatal.getLongitudKm());
                ps.setDouble(4, carreteraEstatal.getAltitudMaxima());
                ps.executeUpdate();

            } catch (SQLException e) {
                throw new PersistenciaException("Error al insertar la carretera." + e.getMessage() + ' ');
            }
        } else {
            throw new PersistenciaException("Error");
        }
    }

    @Override
        public void actualizar (Carretera carretera) throws PersistenciaException {
            if (carretera instanceof CarreteraConcesionada carreteraConcesionada) {
                try (Connection con = ConexionBD.getConnection();
                     PreparedStatement ps = con.prepareStatement(UPDATE_CONCESIONADA)) {
                    ps.setInt(1, 0);
                    ps.setString(2, carreteraConcesionada.getCodigo());
                    ps.setInt(3, carreteraConcesionada.getNumeroPistas());
                    ps.setDouble(4, carreteraConcesionada.getLongitudKm());
                    ps.setDouble(5, carreteraConcesionada.getTarifaPeaje());
                    ps.setInt(6, carreteraConcesionada.isIluminada() ? 1 : 0);
                    ps.setInt(7, carreteraConcesionada.isTagHabilitado() ? 1 : 0);
                    ps.executeUpdate();
                    if (ps.executeUpdate()==0){
                    throw new PersistenciaException("No se encontro la carretera que se desea actualizar");
                    }
                } catch (SQLException e) {
                    throw new PersistenciaException("Error al actualizar la carretera." + e.getMessage() + ' ');
                }

            } else if (carretera instanceof CarreteraEstatal carreteraEstatal) {
                try (Connection con = ConexionBD.getConnection();
                     PreparedStatement ps = con.prepareStatement(UPDATE_ESTATAL)) {
                    ps.setInt(1, 0);
                    ps.setString(2, carreteraEstatal.getCodigo());
                    ps.setInt(3, carreteraEstatal.getNumeroPistas());
                    ps.setDouble(4, carreteraEstatal.getLongitudKm());
                    ps.setDouble(5, carreteraEstatal.getAltitudMaxima());
                    ps.executeUpdate();
                    if (ps.executeUpdate()==0){
                        throw new PersistenciaException("No se encontro la carretera que se desea actualizar");
                    }
                } catch (SQLException e) {
                    throw new PersistenciaException("Error al actualizar la carretera." + e.getMessage() + ' ');
                }
            } else {
                throw new PersistenciaException("Error");

            }
        }


        @Override
        public void eliminar ( int id) throws PersistenciaException {
            try (Connection con = ConexionBD.getConnection();
                 PreparedStatement ps = con.prepareStatement(DELETE)) {
                ps.setInt(1, id);
                if (ps.executeUpdate()==0){
                    throw new PersistenciaException("No se encontro la carretera que se desea eliminar");
                }
            }catch (SQLException e){
                throw new PersistenciaException("Error al eliminar la carretera." + e.getMessage());
            }
        }
    }