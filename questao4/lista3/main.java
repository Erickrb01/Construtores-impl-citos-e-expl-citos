package lista3;

public class main {

	public static void main(String[] args) {
		
		Pessoa pessoa = new Pessoa("Erick","Masculino");
			System.out.println(pessoa.getnome());
			System.out.println(pessoa.getgenero()+"\n");
			
		Pessoa pessoa2 = new Pessoa("Joao",10,"0000");
			System.out.println(pessoa2.getnome());
			System.out.println(pessoa2.getidade());
			System.out.println(pessoa2.getcpf()+"\n");
			
			
		Pessoa pessoa3 = new Pessoa();
		
		pessoa3.setnome("Mikaelle");
		pessoa3.setgenero("feminino");
		pessoa3.setidade(30);
		pessoa3.setcpf("1202020");
		
		System.out.println(pessoa3.getnome());
		System.out.println(pessoa3.getgenero());
		System.out.println(pessoa3.getidade());
		System.out.println(pessoa3.getcpf());
		
		
	}

}
