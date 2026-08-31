public class Livro implements Disponibilidade {
    private String titulo;
    private String autor;
    private int ano;
    private boolean disponivel;

public Livro(String titulo, String autor, int ano) {
    this.titulo = titulo;
    this.autor = autor;
    this.ano = ano;
    this.disponivel = true;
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

public int getAno() {
    return ano;
    }

public void setAno(int ano) {
    this.ano = ano;
    }

public boolean isDisponivel() {
  return disponivel;
    }

public void emprestar() {
   disponivel = false;
    }

public void devolver() {
   disponivel = true;
    }

public void mostrarLivro() {
    System.out.println("Titulo: " + titulo);
    System.out.println("Autor: " + autor);
    System.out.println("Ano: " + ano);

    if (disponivel) {
        System.out.println("Disponivel"); } 
    else {
        System.out.println("Emprestado"); }

        System.out.println();
    }
}