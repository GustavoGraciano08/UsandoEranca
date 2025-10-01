package atividades;

public class Pessoa {
	
	private String nome;
	private String telefone;
	
	//construtor
	public Pessoa(String nome, String telefone) {
		this.nome = nome;
		this.telefone = telefone;
	}
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getTelefone() {
		return telefone;
	}
	public void setTelefona(String telefone) {
		this.telefone = telefone;
	}
	
	

}
