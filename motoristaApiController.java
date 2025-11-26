package com.eduardo.transporte.controller;

import com.eduardo.transporte.dao.MotoristaDAO;
import com.eduardo.transporte.model.Motorista;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;

@RestController
@RequestMapping("/api/motoristas")
public class MotoristaApiController {

    private final MotoristaDAO motoristaDAO = new MotoristaDAO();

    @PostMapping
    public ResponseEntity<?> criarMotorista(@RequestBody MotoristaDTO dto) {
        try {
            Motorista m = new Motorista();
            m.setNome(dto.getNome());
            m.setCpf(dto.getCpf());
            m.setTelefone(dto.getTelefone());
            m.setCnh(dto.getCnh());

            motoristaDAO.inserir(m);

            return ResponseEntity.status(HttpStatus.CREATED).build();
        } catch (SQLException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro ao salvar motorista: " + e.getMessage());
        }
    }

    // DTO
    public static class MotoristaDTO {
        private String nome;
        private String cpf;
        private String telefone;
        private String cnh;

        public String getNome() { return nome; }
        public void setNome(String nome) { this.nome = nome; }

        public String getCpf() { return cpf; }
        public void setCpf(String cpf) { this.cpf = cpf; }

        public String getTelefone() { return telefone; }
        public void setTelefone(String telefone) { this.telefone = telefone; }

        public String getCnh() { return cnh; }
        public void setCnh(String cnh) { this.cnh = cnh; }
    }
}
