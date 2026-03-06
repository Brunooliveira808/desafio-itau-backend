package desafio.itau.springboot.dto;

import java.time.OffsetDateTime;

import jakarta.validation.constraints.NotNull;

public class TransactionRequest {
	
	@NotNull
	private double valor;
	
	@NotNull
	private OffsetDateTime dataHora; //OffsetDateTime é utilizado quando queremos considerar timezone
	
	public double getValor() {
		return valor;
	}
	
	public OffsetDateTime getDataHora() {
		return dataHora;
	}
}
