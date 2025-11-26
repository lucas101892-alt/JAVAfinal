package com.eduardo.transporte.controller;

import com.eduardo.transporte.dao.PagamentoDAO;
import com.eduardo.transporte.model.Pagamento;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.sql.SQLException;

@RestController
@RequestMapping("/api/pagamentos")
public class PagamentoApiController {

    private final PagamentoDAO pagamentoDAO = new PagamentoDAO();

    @PostMapping
    public ResponseEntity<?> criarPagamento(@RequestBody PagamentoDTO dto) {
        try {
            Pagamento p = new Pagamento();
            p.setIdAluno(dto.getIdAluno());
            p.setMesReferente(dto.getMesReferente());
            p.setValor(new BigDecimal(dto.getValor())); // "200.00"
            p.setStatus(dto.getStatus());

            pagamentoDAO.inserir(p);

            return ResponseEntity.status(HttpStatus.CREATED).build();
        } catch (SQLException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro ao salvar pagamento: " + e.getMessage());
        }
    }

    public static class PagamentoDTO {
        private Integer idAluno;
        private String mesReferente;
        private String valor; // como texto para BigDecimal
        private String status;

        public Integer getIdAluno() { return idAluno; }
        public void setIdAluno(Integer idAluno) { this.idAluno = idAluno; }

        public String getMesReferente() { return mesReferente; }
        public void setMesReferente(String mesReferente) { this.mesReferente = mesReferente; }

        public String getValor() { return valor; }
        public void setValor(String valor) { this.valor = valor; }

        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
    }
}
