package poo;

public class Pessoa {
	String nome;
	int idade;
	String endereco;
	String profissao;
	String CPF;
	String RG;

	public String getnome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getIdade() {
		return idade;
	}

	public void setIdade(int idade) {
		this.idade = idade;
	}

	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	public String getProfissao() {
		return profissao;
	}

	public void setProfissao(String profissao) {
		this.profissao = profissao;
	}
	public String getCpf (String cpf) {
		return cpf;
	}
	public void setCpf (String cpf) {
		this.CPF = cpf;
	}
	public String getrg(String rg){
		return rg;
	}
	public void setrg (String rg) {
		this.RG = rg;
	}
}
