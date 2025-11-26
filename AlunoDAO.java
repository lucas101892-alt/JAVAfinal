package com.eduardo.transporte.dao;

import com.eduardo.transporte.model.Aluno;
import com.eduardo.transporte.config.ConnectionFactory;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AlunoDAO {

    public void inserir(Aluno a) throws SQLException {
        String sql = "INSERT INTO aluno (nome, data_nascimento, id_responsavel, id_rota) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, a.getNome());
            if (a.getDataNascimento() != null) {
                ps.setDate(2, Date.valueOf(a.getDataNascimento()));
            } else {
                ps.setNull(2, Types.DATE);
            }
            ps.setInt(3, a.getIdResponsavel());
            ps.setInt(4, a.getIdRota());
            ps.executeUpdate();
        }
    }

    public List<Aluno> listarTodos() throws SQLException {
        String sql = "SELECT * FROM aluno";
        List<Aluno> lista = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Aluno a = new Aluno();
                a.setIdAluno(rs.getInt("id_aluno"));
                a.setNome(rs.getString("nome"));
                Date dn = rs.getDate("data_nascimento");
                if (dn != null) {
                    a.setDataNascimento(dn.toLocalDate());
                }
                a.setIdResponsavel(rs.getInt("id_responsavel"));
                a.setIdRota(rs.getInt("id_rota"));
                lista.add(a);
            }
        }

        return lista;
    }
}
