package com.example.repository;

import com.example.entity.Reserva;
import com.example.entity.Status;
import com.example.entity.TipoQuarto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {
    List<Reserva> findByQuarto(TipoQuarto quarto);
    List<Reserva> findByStatus(Status status);

    @Query("SELECT r FROM Reserva r WHERE r.dataEntrada = CURRENT_DATE")
    List<Reserva> findReservasHoje();

    @Query("SELECT r FROM Reserva r WHERE r.dataEntrada BETWEEN CURRENT_DATE AND :dataFim")
    List<Reserva> findReservasProximas(@Param("dataFim") LocalDate dataFim);

    List<Reserva> findByNomeHospedeContainingIgnoreCaseOrEmailHospedeContainingIgnoreCase(String nome, String email);
}