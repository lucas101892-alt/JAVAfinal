package com.eduardo.transporte.dao;

import com.eduardo.transporte.model.Rota;
import com.eduardo.transporte.config.ConnectionFactory;

import java.sql.*;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class RotaDAO {

    public void inserir(Rota r) throws SQLException {
        String sql = "INSERT INTO rota (nome_rota, horario_saida, horario_chegada, id_motorista) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, r.getNomeRota());
            if (r.getHorarioSaida() != null) {
                ps.setTime(2, Time.valueOf(r.getHorarioSaida()));
            } else {
                ps.setNull(2, Types.TIME);
            }
            if (r.getHorarioChegada() != null) {
                ps.setTime(3, Time.valueOf(r.getHorarioChegada()));
            } else {
                ps.setNull(3, Types.TIME);
            }
            ps.setInt(4, r.getIdMotorista());
            ps.executeUpdate();
        }
    }

    public List<Rota> listarTodos() throws SQLException {
        String sql = "SELECT * FROM rota";
        List<Rota> lista = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Rota r = new Rota();
                r.setIdRota(rs.getInt("id_rota"));
                r.setNomeRota(rs.getString("nome_rota"));
                Time ts = rs.getTime("horario_saida");
                if (ts != null) {
                    r.setHorarioSaida(ts.toLocalTime());
                }
                Time tc = rs.getTime("horario_chegada");
                if (tc != null) {
                    r.setHorarioChegada(tc.toLocalTime());
                }
                r.setIdMotorista(rs.getInt("id_motorista"));
                lista.add(r);
            }
        }
        return lista;
    }
}
