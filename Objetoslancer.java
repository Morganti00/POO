package poo;

public class Objetoslancer {

	public static void main(String[] args) {
		
		Carro carro1 = new Carro();

		carro1.setmodelo("lancer");
		carro1.setmarca("Mitsubishi");
		carro1.setcor("Amarelo");
		carro1.setplaca("AOB1-800");
		carro1.setano("2014");
		carro1.setdébitos("IPVA");
		
		System.out.println("-------- carro1 ---------");
		System.out.println(carro1.getmodelo());
		System.out.println(carro1.getmarca());
		System.out.println(carro1.getcor());
		System.out.println(carro1.getplaca());
		System.out.println(carro1.getano());
		System.out.println(carro1.getdébitos());
		
		

	}

}
