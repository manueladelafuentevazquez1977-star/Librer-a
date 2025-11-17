package es.studium;

public class Libro
{
	// ATRIBUTOS
	private String titulo;
	private Autor autor;
	private int anioPublicacion;
	private String editorial;
	private int numeroPaginas;

	// CONSTRUCTORES
	public Libro()
	{
		this.titulo = "";
		this.autor = null;
		this.anioPublicacion = 0;
		this.editorial = "";
		this.numeroPaginas = 0;
	}

	public Libro(String titulo, Autor autor, int anioPublicacion, String editorial, int numeroPaginas)
	{

		this.titulo = titulo;
		this.autor = autor;
		this.anioPublicacion = anioPublicacion;
		this.editorial = editorial;
		this.numeroPaginas = numeroPaginas;
	}

	// GETS
	public String getTitulo()
	{
		return this.titulo;

	}

	public Autor getAutor()
	{
		return this.autor;
	}

	public int getAnioPublicacion()
	{
		return this.anioPublicacion;

	}

	public String getEditorial()
	{
		return this.editorial;
	}

	public int getNumeroPaginas()
	{
		return this.numeroPaginas;
	}

	// SETS
	public void setTitulo(String titulo)
	{
		this.titulo = titulo;
	}

	public void setAutor(Autor autor)
	{
		this.autor = autor;
	}

	public void setAnioPublicacion(int anioPublicacion)
	{
		this.anioPublicacion = anioPublicacion;
	}

	public void setEditorial(String editorial)
	{
		this.editorial = editorial;
	}

	public void setNumeroPaginas(int numeroPaginas)
	{
		this.numeroPaginas = numeroPaginas;
	}
}
