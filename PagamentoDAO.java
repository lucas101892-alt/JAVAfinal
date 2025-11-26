package com.eduardo.transporte.dao;

import com.eduardo.transporte.model.Pagamento;
import com.eduardo.transporte.config.ConnectionFactory;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PagamentoDAO {

    public void inserir(Pagamento p) throws SQLException {
        String sql = "INSERT INTO pagamento (id_aluno, mes_referente, valor, status) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, p.getIdAluno());
            ps.setString(2, p.getMesReferente());
            ps.setBigDecimal(3, p.getValor() != null ? p.getValor() : BigDecimal.ZERO);
            ps.setString(4, p.getStatus());
            ps.executeUpdate();
        }
    }

    public List<Pagamento> listarTodos() throws SQLException {
        String sql = "SELECT * FROM pagamento";
        List<Pagamento> lista = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
PreparedStatement ps = conn.prepareStatement(sql);
ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Pagamento p = new Pagamento();
                p.setIdPagamento(rs.getInt("id_pagamento"));
                p.setIdAluno(rs.getInt("id_aluno"));
                p.setMesReferente(rs.getString("mes_referente"));
                p.setValor(rs.getBigDecimal("valor"));
                p.setStatus(rs.getString("status"));
                lista.add(p);
            }
        }
        return lista;
    }
}
