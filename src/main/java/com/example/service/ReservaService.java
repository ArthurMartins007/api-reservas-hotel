package com.example.service;

import com.example.entity.Reserva;
import com.example.entity.Status;
import com.example.entity.TipoQuarto;
import com.example.repository.ReservaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReservaService {

    private final ReservaRepository repository;

    public ReservaService(ReservaRepository repository) {
        this.repository = repository;
    }

    // --- REGRAS PARA CRIAR A RESERVA ---
    public Reserva salvar(Reserva reserva) {
        if (reserva.getDataEntrada().isBefore(LocalDate.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Data de entrada deve ser futura ou hoje.");
        }
        if (!reserva.getDataSaida().isAfter(reserva.getDataEntrada())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Data de saída deve ser estritamente posterior a data de entrada."); // [cite: 46]
        }

        reserva.setDataCriacao(LocalDateTime.now());
        reserva.setStatus(Status.PENDENTE);
        reserva.setDataCheckin(null);
        reserva.setDataCheckout(null);

        return repository.save(reserva);
    }

    // --- REGRAS DE ATUALIZAÇÃO E EXCLUSÃO ---
    public Reserva atualizar(Long id, Reserva dadosAtualizados) {
        Reserva reservaExistente = buscarPorId(id);

        // Atualiza apenas os campos editáveis permitidos [cite: 52]
        reservaExistente.setNomeHospede(dadosAtualizados.getNomeHospede());
        reservaExistente.setEmailHospede(dadosAtualizados.getEmailHospede());
        reservaExistente.setFoneHospede(dadosAtualizados.getFoneHospede());
        reservaExistente.setDataEntrada(dadosAtualizados.getDataEntrada());
        reservaExistente.setDataSaida(dadosAtualizados.getDataSaida());
        reservaExistente.setQuarto(dadosAtualizados.getQuarto());
        reservaExistente.setObservacoes(dadosAtualizados.getObservacoes());

        return repository.save(reservaExistente);
    }

    public void remover(Long id) {
        Reserva reserva = buscarPorId(id);
        if (reserva.getStatus() == Status.EM_HOSPEDAGEM) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Não é permitido excluir uma reserva em hospedagem."); // [cite: 54, 55, 71]
        }
        repository.delete(reserva);
    }

    // --- TRANSIÇÕES DOS STATUS ---
    public Reserva confirmarReserva(Long id) {
        Reserva reserva = buscarPorId(id);
        if (reserva.getStatus() != Status.PENDENTE) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Apenas reservas PENDENTES podem ser confirmadas.");
        }
        reserva.setStatus(Status.CONFIRMADA);
        return repository.save(reserva);
    }

    public Reserva realizarCheckin(Long id) {
        Reserva reserva = buscarPorId(id);
        if (reserva.getStatus() != Status.CONFIRMADA) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Apenas reservas CONFIRMADAS podem fazer check-in."); // [cite: 39]
        }
        if (LocalDate.now().isBefore(reserva.getDataEntrada())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Check-in não permitido antes da data de entrada prevista."); // [cite: 58, 59]
        }

        reserva.setStatus(Status.EM_HOSPEDAGEM);
        reserva.setDataCheckin(LocalDateTime.now());
        return repository.save(reserva);
    }

    public Reserva realizarCheckout(Long id) {
        Reserva reserva = buscarPorId(id);
        if (reserva.getStatus() != Status.EM_HOSPEDAGEM) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Apenas reservas EM_HOSPEDAGEM podem fazer check-out."); // [cite: 39]
        }
        reserva.setStatus(Status.CONCLUIDA);
        reserva.setDataCheckout(LocalDateTime.now());
        return repository.save(reserva);
    }

    public Reserva cancelarReserva(Long id) {
        Reserva reserva = buscarPorId(id);
        if (reserva.getStatus() != Status.PENDENTE && reserva.getStatus() != Status.CONFIRMADA) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Apenas reservas PENDENTES ou CONFIRMADAS podem ser canceladas."); // [cite: 37]
        }
        reserva.setStatus(Status.CANCELADA);
        return repository.save(reserva);
    }

    public Reserva alterarTipoQuarto(Long id, String tipoQuartoStr) {
        Reserva reserva = buscarPorId(id);
        reserva.setQuarto(TipoQuarto.valueOf(tipoQuartoStr.toUpperCase()));
        return repository.save(reserva);
    }

    // --- MÉTODOS DE BUSCA (GET) ---
    public Reserva buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Reserva não encontrada.")); // [cite: 67, 68]
    }

    public List<Reserva> listarTodas() {
        return repository.findAll();
    }

    public List<Reserva> buscarPorStatus(String statusStr) {
        return repository.findByStatus(Status.valueOf(statusStr.toUpperCase()));
    }

    public List<Reserva> buscarPorTipoQuarto(String tipoStr) {
        return repository.findByQuarto(TipoQuarto.valueOf(tipoStr.toUpperCase()));
    }

    public List<Reserva> buscarReservasDeHoje() {
        return repository.findReservasHoje();
    }

    public List<Reserva> buscarReservasProximas(Integer dias) {
        LocalDate dataFim = LocalDate.now().plusDays(dias);
        return repository.findReservasProximas(dataFim);
    }

    public List<Reserva> buscarPorTermo(String termo) {
        return repository.findByNomeHospedeContainingIgnoreCaseOrEmailHospedeContainingIgnoreCase(termo, termo);
    }

    public List<Reserva> buscarEmHospedagem() {
        return repository.findByStatus(Status.EM_HOSPEDAGEM);
    }
}