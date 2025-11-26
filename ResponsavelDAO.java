package com.eduardo.transporte.dao;

import com.eduardo.transporte.model.Responsavel;
import com.eduardo.transporte.config.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ResponsavelDAO {

    public void inserir(Responsavel r) throws SQLException {
        String sql = "INSERT INTO responsavel (nome, telefone, endereco) VALUES (?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, r.getNome());
            ps.setString(2, r.getTelefone());
            ps.setString(3, r.getEndereco());
            ps.executeUpdate();
        }
    }

    public void atualizar(Responsavel r) throws SQLException {
        String sql = "UPDATE responsavel SET nome = ?, telefone = ?, endereco = ? WHERE id_responsavel = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, r.getNome());
            ps.setString(2, r.getTelefone());
            ps.setString(3, r.getEndereco());
            ps.setInt(4, r.getIdResponsavel());
            ps.executeUpdate();
        }
    }

    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM responsavel WHERE id_responsavel = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public Responsavel buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM responsavel WHERE id_responsavel = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Responsavel r = new Responsavel();
                r.setIdResponsavel(rs.getInt("id_responsavel"));
                r.setNome(rs.getString("nome"));
                r.setTelefone(rs.getString("telefone"));
                r.setEndereco(rs.getString("endereco"));
                return r;
            }
        }
        return null;
    }

    public List<Responsavel> listarTodos() throws SQLException {
        List<Responsavel> lista = new ArrayList<>();

        String sql = "SELECT * FROM responsavel";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Responsavel r = new Responsavel();
                r.setIdResponsavel(rs.getInt("id_responsavel"));
                r.setNome(rs.getString("nome"));
                r.setTelefone(rs.getString("telefone"));
                r.setEndereco(rs.getString("endereco"));
                lista.add(r);
            }
        }

        return lista;
    }
}
