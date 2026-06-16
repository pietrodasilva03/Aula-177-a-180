package biblioteca;

public class Editora {
	private String editora;
	
	public String getNome() {
		return editora;
		
	}public void setNome(String editora) {
		if(editora != null && !editora.isBlank()) {
			this.editora = editora;
		}else {
			System.out.println("O nome da editora não pode ser vazio.");
		}
	}
	
}
