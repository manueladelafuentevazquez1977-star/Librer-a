package es.studium;

public class TestBiblioteca
{
	public static void main(String[] args)
	{
		// Todo Auto-generated method stub
		Autor autor1 = new Autor("Yedra", "de la Fuente Salvador", "España");
		Autor autor2 = new Autor("Isabel", "Romero Ruíz", "Peruana");
		Autor autor3 = new Autor("Rosa", "Melano Fuerte", "Argentina");

		//LIBRO
		Libro libro1 = new Libro("Cien años de soledad", autor1, 1967, "Sudamericana", 432);
		Libro libro2 = new Libro("La casa de los espíritus", autor2, 1982, "Seix Barral", 456);
		Libro libro3 = new Libro("La ciudad y los perros", autor3, 1963, "Seix Barral", 320);

		System.out.println(libro1.getTitulo() + " tiene " + libro1.getNumeroPaginas()
				+ " páginas y el nombre y apellidos del autor es " + libro1.getAutor().getNombre() + " "
				+ libro1.getAutor().getApellidos() + ".");

		System.out.println(libro2.getTitulo() + " tiene " + libro2.getNumeroPaginas()
				+ " páginas y el nombre y apellidos del autor es " + libro2.getAutor().getNombre() + " "
				+ libro2.getAutor().getApellidos() + ".");

		System.out.println(libro3.getTitulo() + " tiene " + libro3.getNumeroPaginas()
		+ " páginas y el nombre y apellidos del autor es " + libro3.getAutor().getNombre() + " "
		+ libro3.getAutor().getApellidos() + ".");
		
	}
}