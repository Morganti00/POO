package poo;

public class ObjetosPessoa {

	public static void main(String[] args) {
		// Criando objetos da classe Pessoa
		Pessoa pessoa1 = new Pessoa();
		Pessoa pessoa2 = new Pessoa();
		// OBJETO1
		pessoa1.setNome("Tom cruise");
		pessoa1.setIdade(60);
		pessoa1.setEndereco("California, USA");
		pessoa1.setProfissao("Ator");
		// OBJETO2
		pessoa2.setNome("Messi");
		pessoa2.setIdade("35");
		pessoa2.setEndereco("Miami, USA");
		pessoa2.setProfissao("Jogador de Futebol");

		// Chamando o método get() para apresentar os objetos
		System.out.println("--------- OBJETO1 ----------");
		System.out.println(pessoa1.getnome());
		System.out.println(pessoa1.getIdade());
		System.out.println(pessoa1.getEndereco());
		System.out.println(pessoa1.getProfissao());
		System.out.println(pessoa1.getCPF());
		System.out.println(pessoa1.getRG());

		System.out.println("--------- OBJETO2 ----------");
		System.out.println(pessoa2.getnome());
		System.out.println(pessoa2.getIdade());
		System.out.println(pessoa2.getEndereco());
		System.out.println(pessoa2.getProfissao());
		System.out.println(pessoa2.getCPF());
		System.out.println(pessoa2.getRG());
	}

}
