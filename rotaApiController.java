package com.eduardo.transporte.controller;

import com.eduardo.transporte.dao.RotaDAO;
import com.eduardo.transporte.model.Rota;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.time.LocalTime;

@RestController
@RequestMapping("/api/rotas")
public class RotaApiController {

    private final RotaDAO rotaDAO = new RotaDAO();

    @PostMapping
    public ResponseEntity<?> criarRota(@RequestBody RotaDTO dto) {
        try {
            Rota r = new Rota();
            r.setNomeRota(dto.getNomeRota());

            // campos vindo do <input type="time"> → formato HH:mm
            if (dto.getHorarioSaida() != null && !dto.getHorarioSaida().isEmpty()) {
                r.setHorarioSaida(LocalTime.parse(dto.getHorarioSaida()));
            }
            if (dto.getHorarioChegada() != null && !dto.getHorarioChegada().isEmpty()) {
                r.setHorarioChegada(LocalTime.parse(dto.getHorarioChegada()));
            }

            r.setIdMotorista(dto.getIdMotorista());

            rotaDAO.inserir(r);

            return ResponseEntity.status(HttpStatus.CREATED).build();
        } catch (SQLException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro ao salvar rota: " + e.getMessage());
        }
    }

    public static class RotaDTO {
        private String nomeRota;
        private String horarioSaida;   // "HH:mm"
        private String horarioChegada; // "HH:mm"
        private Integer idMotorista;

        public String getNomeRota() { return nomeRota; }
        public void setNomeRota(String nomeRota) { this.nomeRota = nomeRota; }

        public String getHorarioSaida() { return horarioSaida; }
        public void setHorarioSaida(String horarioSaida) { this.horarioSaida = horarioSaida; }

        public String getHorarioChegada() { return horarioChegada; }
        public void setHorarioChegada(String horarioChegada) { this.horarioChegada = horarioChegada; }

        public Integer getIdMotorista() { return idMotorista; }
        public void setIdMotorista(Integer idMotorista) { this.idMotorista = idMotorista; }
    }
}
