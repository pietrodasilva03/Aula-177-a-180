package biblioteca;

public class Livro {
	private String autor;
	private String titulo;
	private int anoLancamento;
	private Editora editora;

	public String getAutor() {
		return autor;

	}

	public void setAutor(String autor) {
		if (autor == null) {
			System.out.println("Erro o autor não pode ser nulo.");
		} else {
			System.out.println("livro" + titulo + "foi escrito por" + autor.getNome());
		}
	}

	public String setTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		if (titulo == null) {
			System.out.println("Erro o titulo não pode ser nulo.");
		} else {
			System.out.println("Livro" + titulo);
		}
	}

	public int getAnoLancamento() {
		return anoLancamento;
	}

	public void setAnoLancamento(int anoLancamento) {
		if (anoLancamento >= 0) {
			this.anoLancamento = anoLancamento;
		} else {
			System.out.println("Ano do lançamento invalido.");
		}
	}
	
	public Editora getEditora() {
		return editora;
	}
	
	public void setEditora(Editora editora) {
		if(editora != null && !editora.isBlanck()){
			this.editora = editora;
		}else {
			System.out.println("O nome da editora não pode ser vazio.");
		}
	}
	}
	
	

