package com.eduardo.transporte.dao;

import com.eduardo.transporte.model.Motorista;
import com.eduardo.transporte.config.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MotoristaDAO {

    public void inserir(Motorista m) throws SQLException {
        String sql = "INSERT INTO motorista (nome, cpf, telefone, cnh) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, m.getNome());
            ps.setString(2, m.getCpf());
            ps.setString(3, m.getTelefone());
            ps.setString(4, m.getCnh());
            ps.executeUpdate();
        }
    }

    public List<Motorista> listarTodos() throws SQLException {
        String sql = "SELECT * FROM motorista";
        List<Motorista> lista = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Motorista m = new Motorista();
                m.setIdMotorista(rs.getInt("id_motorista"));
                m.setNome(rs.getString("nome"));
                m.setCpf(rs.getString("cpf"));
                m.setTelefone(rs.getString("telefone"));
                m.setCnh(rs.getString("cnh"));
                lista.add(m);
            }
        }
        return lista;
    }
}
