package acervoBiblioteca;

public class Livro {
	//atributos privados (private serve para proteger os dados)
	private int codigo;
	private String titulo;
	private String autor;
	private String categoria;
	
	//contrutor (serve como um molde para criar livro)
	public Livro(int codigo, String titulo, String autor, String categoria) {
		this.codigo = codigo;
		this.titulo = titulo;
		this.autor = autor;
		this.categoria = categoria;
	}
	
	//metodos getters e setters (São portas de acesso para os atributos privados para ler e modificar as informações)
	public int getCodigo() {
		return codigo;
	}
	
	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}
	
	public String getTitulo() {
		return titulo;
	}
	
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	
	public String getAutor() {
		return autor;
	}
	
	public void setAutor(String autor) {
		this.autor = autor;
	}
	
	public String getCategoria() {
		return categoria;
	}
	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}
}
