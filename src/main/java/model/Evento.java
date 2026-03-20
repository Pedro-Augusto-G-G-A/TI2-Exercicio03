package model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class Evento {
	private int id;
	private String nome;
	private float preco;
	private String descricao;
	private LocalDateTime dataInicio;	
	private LocalDate dataFim;
	
	public Evento() {
		id = -1;
		nome = "";
		preco = 0.00F;
		descricao = "";
		dataInicio = LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS);
		dataFim = LocalDate.now().plusMonths(6);
	}

	public Evento(int id, String nome, float preco, String descricao, LocalDateTime dataInicio, LocalDate dataFim) {
		setId(id);
		setNome(nome);
		setPreco(preco);
		setDescricao(descricao);
		setDataInicio(dataInicio);
		setDataFim(dataFim);
	}		
	
	public int getID() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
	
	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public float getPreco() {
		return preco;
	}

	public void setPreco(float preco) {
		this.preco = preco;
	}

	public String getDescricao() {
		return descricao;
	}
	
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
	
	public LocalDateTime getDataInicio() {
		return dataInicio;
	}

	public void setDataInicio(LocalDateTime dataInicio) {
		LocalDateTime agora = LocalDateTime.now();
		if (agora.compareTo(dataInicio) >= 0)
			this.dataInicio = dataInicio;
	}
	
	public LocalDate getDataFim() {
		return dataFim;
	}

	public void setDataFim(LocalDate dataFim) {
		if (getDataInicio().isBefore(dataFim.atStartOfDay()))
			this.dataFim = dataFim;
	}

	public boolean ehAtivo() {
		return LocalDateTime.now().isBefore(this.getDataFim().atTime(23, 59));
	}

	@Override
	public String toString() {
		return "Evento: " + nome + "   Preço: R$" + preco + "   Descricao.: " + descricao + "   Fabricação: "
				+ dataInicio  + "   Data de Validade: " + dataFim;
	}
	
	@Override
	public boolean equals(Object obj) {
		return (this.getID() == ((Evento) obj).getID());
	}	
}