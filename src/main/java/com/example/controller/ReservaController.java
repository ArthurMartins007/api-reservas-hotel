package com.example.controller;

import com.example.entity.Reserva;
import com.example.service.ReservaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservas")
public class ReservaController {

    private final ReservaService reservaService;

    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    @PostMapping
    public ResponseEntity<Reserva> criarReserva(@RequestBody Reserva reserva) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reservaService.salvar(reserva));
    }

    @GetMapping
    public ResponseEntity<List<Reserva>> listarTodas() {
        return ResponseEntity.ok(reservaService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reserva> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(reservaService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Reserva> atualizarReserva(@PathVariable Long id, @RequestBody Reserva reserva) {
        return ResponseEntity.ok(reservaService.atualizar(id, reserva));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removerReserva(@PathVariable Long id) {
        reservaService.remover(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Reserva>> filtrarPorStatus(@PathVariable String status) {
        return ResponseEntity.ok(reservaService.buscarPorStatus(status));
    }

    @GetMapping("/tipo/{tipoQuarto}")
    public ResponseEntity<List<Reserva>> filtrarPorTipoQuarto(@PathVariable String tipoQuarto) {
        return ResponseEntity.ok(reservaService.buscarPorTipoQuarto(tipoQuarto));
    }

    @GetMapping("/hoje")
    public ResponseEntity<List<Reserva>> reservasHoje() {
        return ResponseEntity.ok(reservaService.buscarReservasDeHoje());
    }

    @GetMapping("/proximas")
    public ResponseEntity<List<Reserva>> reservasProximas(@RequestParam(defaultValue = "7") Integer dias) {
        return ResponseEntity.ok(reservaService.buscarReservasProximas(dias));
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Reserva>> buscarPorTermo(@RequestParam String termo) {
        return ResponseEntity.ok(reservaService.buscarPorTermo(termo));
    }

    @GetMapping("/em-hospedagem")
    public ResponseEntity<List<Reserva>> emHospedagem() {
        return ResponseEntity.ok(reservaService.buscarEmHospedagem());
    }

    @PatchMapping("/{id}/confirmar")
    public ResponseEntity<Reserva> confirmarReserva(@PathVariable Long id) {
        return ResponseEntity.ok(reservaService.confirmarReserva(id));
    }

    @PatchMapping("/{id}/checkin")
    public ResponseEntity<Reserva> realizarCheckin(@PathVariable Long id) {
        return ResponseEntity.ok(reservaService.realizarCheckin(id));
    }

    @PatchMapping("/{id}/checkout")
    public ResponseEntity<Reserva> realizarCheckout(@PathVariable Long id) {
        return ResponseEntity.ok(reservaService.realizarCheckout(id));
    }

    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<Reserva> cancelarReserva(@PathVariable Long id) {
        return ResponseEntity.ok(reservaService.cancelarReserva(id));
    }

    @PatchMapping("/{id}/tipo/{tipoQuarto}")
    public ResponseEntity<Reserva> alterarTipoQuarto(@PathVariable Long id, @PathVariable String tipoQuarto) {
        return ResponseEntity.ok(reservaService.alterarTipoQuarto(id, tipoQuarto));
    }
}