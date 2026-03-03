package com.aprendendoValidation.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "medicamento")
public class Medicamento {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotNull
	@NotBlank
	private String nome;

	@NotNull
	@NotBlank
	private String dataValidade;

	@NotNull
	@NotBlank
	@Size(message = "Informe a bula do medicamento")
	private String bula;
	
	
	public Medicamento() {
	}


	public Medicamento(Long id, @NotNull @NotBlank String nome,
			@NotNull @NotBlank @Size(min = 6, message = "Minimo de 6 caracteres") String dataValidade,
			@NotNull @NotBlank @Email(message = "Informe a bula do medicamento") String bula) {
		super();
		this.id = id;
		this.nome = nome;
		this.dataValidade = dataValidade;
		this.bula = bula;
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getNome() {
		return nome;
	}


	public void setNome(String nome) {
		this.nome = nome;
	}


	public String getDataValidade() {
		return dataValidade;
	}


	public void setDataValidade(String dataValidade) {
		this.dataValidade = dataValidade;
	}


	public String getBula() {
		return bula;
	}


	public void setBula(String bula) {
		this.bula = bula;
	}
	
	
}
