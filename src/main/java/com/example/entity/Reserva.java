package com.example.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Reserva {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column
    @NotBlank
    @Size(min = 3, max = 100)
    private String nomeHospede;
    @Column
    @NotBlank
    @Email
    private String emailHospede;
    @Column
    @Size(max = 20)
    private String foneHospede;
    @Column
    @NotNull
    private LocalDate dataEntrada;
    @Column
    @NotNull
    private LocalDate dataSaida;
    @Column
    private LocalDateTime dataCheckin;
    @Column
    private LocalDateTime dataCheckout;
    @Column
    private LocalDateTime dataCriacao;
    @Column
    @Size(max = 500)
    private String observacoes;
    @Column
    @NotNull
    private TipoQuarto quarto;
    @Column
    @NotNull
    private Status status;

    public Reserva() {
    }

    public Reserva(Long id, String nomeHospede, String emailHospede, String foneHospede, LocalDate dataEntrada, LocalDate dataSaida, LocalDateTime dataCheckin, LocalDateTime dataCheckout, LocalDateTime dataCriacao, String observacoes) {
        this.id = id;
        this.nomeHospede = nomeHospede;
        this.emailHospede = emailHospede;
        this.foneHospede = foneHospede;
        this.dataEntrada = dataEntrada;
        this.dataSaida = dataSaida;
        this.dataCheckin = dataCheckin;
        this.dataCheckout = dataCheckout;
        this.dataCriacao = dataCriacao;
        this.observacoes = observacoes;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomeHospede() {
        return nomeHospede;
    }

    public void setNomeHospede(String nomeHospede) {
        this.nomeHospede = nomeHospede;
    }

    public String getEmailHospede() {
        return emailHospede;
    }

    public void setEmailHospede(String emailHospede) {
        this.emailHospede = emailHospede;
    }

    public String getFoneHospede() {
        return foneHospede;
    }

    public void setFoneHospede(String foneHospede) {
        this.foneHospede = foneHospede;
    }

    public LocalDate getDataEntrada() {
        return dataEntrada;
    }

    public void setDataEntrada(LocalDate dataEntrada) {
        this.dataEntrada = dataEntrada;
    }

    public LocalDate getDataSaida() {
        return dataSaida;
    }

    public void setDataSaida(LocalDate dataSaida) {
        this.dataSaida = dataSaida;
    }

    public LocalDateTime getDataCheckin() {return dataCheckin;}

    public void setDataCheckin(LocalDateTime dataCheckin) {
        this.dataCheckin = dataCheckin;
    }

    public LocalDateTime getDataCheckout() {
        return dataCheckout;
    }

    public void setDataCheckout(LocalDateTime dataCheckout) {
        this.dataCheckout = dataCheckout;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public TipoQuarto getQuarto() {
        return quarto;
    }

    public void setQuarto(TipoQuarto quarto) {
        this.quarto = quarto;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}