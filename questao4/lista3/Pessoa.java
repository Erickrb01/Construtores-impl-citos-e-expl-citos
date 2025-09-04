package lista3;

public class Pessoa {

	String nome;
	String genero;
	String cpf;
	int idade;
	
	
	Pessoa(String nome, String genero){
		
		this.nome = nome;
		this.nome = genero;
	}
	
	Pessoa(String nome, int idade,String cpf){
		
		this.nome = nome;
		this.idade = idade;
		this.cpf= cpf;
	}
	
	Pessoa(){
		
	}
	
	
	public void setnome(String nome) {
		
		this.nome = nome;
	}
	
	public void setgenero(String genero) {
		
		this.genero = genero;
	}
	
	public void setcpf(String cpf) {
		
		this.cpf = cpf;
	}
	
	public void setidade(int idade) {
		
		this.idade= idade;
	}
	
	
	public String getnome() {
		
		return nome;
	}
	
	public String getgenero() {
		
		return genero;
	}
	
	public String getcpf() {
		
		return cpf;
	}
	
	public int getidade() {
		
		return idade;
	}
}
