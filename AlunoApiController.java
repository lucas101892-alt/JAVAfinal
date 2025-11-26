package com.eduardo.transporte.controller;

import com.eduardo.transporte.dao.AlunoDAO;
import com.eduardo.transporte.model.Aluno;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.time.LocalDate;

@RestController
@RequestMapping("/api/alunos")
public class AlunoApiController {

    private final AlunoDAO alunoDAO = new AlunoDAO(); // usando seu DAO já pronto

    @PostMapping
    public ResponseEntity<?> criarAluno(@RequestBody AlunoDTO dto) {
        try {
            Aluno aluno = new Aluno();
            aluno.setNome(dto.getNome());
            aluno.setDataNascimento(LocalDate.parse(dto.getDataNascimento())); // yyyy-MM-dd
            aluno.setIdResponsavel(dto.getIdResponsavel());
            aluno.setIdRota(dto.getIdRota());

            alunoDAO.inserir(aluno);

            return ResponseEntity.status(HttpStatus.CREATED).build();
        } catch (SQLException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro ao salvar aluno: " + e.getMessage());
        }
    }

    // DTO simples só para receber os dados do JSON
    public static class AlunoDTO {
        private String nome;
        private String dataNascimento; // formato yyyy-MM-dd
        private Integer idResponsavel;
        private Integer idRota;

        public String getNome() { return nome; }
        public void setNome(String nome) { this.nome = nome; }

        public String getDataNascimento() { return dataNascimento; }
        public void setDataNascimento(String dataNascimento) { this.dataNascimento = dataNascimento; }

        public Integer getIdResponsavel() { return idResponsavel; }
        public void setIdResponsavel(Integer idResponsavel) { this.idResponsavel = idResponsavel; }

        public Integer getIdRota() { return idRota; }
        public void setIdRota(Integer idRota) { this.idRota = idRota; }
    }
}
