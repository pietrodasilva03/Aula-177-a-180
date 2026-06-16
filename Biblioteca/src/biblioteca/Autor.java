package biblioteca;

public class Autor {

	private String autor;
	private String nacionalidade;
	
	
	public String getAuto() {
		return autor;
		
	
	}public void setAutor(String autor) {
		if(autor !=null && !autor.isBlank()){
			this.autor = autor;
		}else {
			System.out.println("Erro o nome não pode ser vazio.");
		}	
		
	}
	public String getNacionalidade() {
		return nacionalidade;


	}public void setNacionalidade(String nacionalidade) {
	if(nacionalidade !=null && !nacionalidade.isBlank()){
		this.nacionalidade = nacionalidade;
	}else {
		System.out.println("Erro a nacionalidade não pode ser vazio.");
	}	
	
}
	

}
