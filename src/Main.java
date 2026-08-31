import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
        ArrayList<Livro> livros = new ArrayList<>();
        ArrayList<Usuario> usuarios = new ArrayList<>();

    // Livros que já começam cadastrados
        livros.add(new Livro("Dom Casmurro", "Machado de Assis", 1899));
        livros.add(new Livro("O Pequeno Principe", "Antoine de Saint-Exupery", 1943));

    // Usuarios que ja começam cadastrados
        usuarios.add(new Aluno(
            "Manu",
            "11111111111",
            "manu@gmail.com",
            "Informatica",
            "1A"
        ));

        usuarios.add(new Funcionario(
            "Vitor",
            "22222222222",
            "Vitor@gmail.com",
            "Bibliotecario"
        ));

        int opcao = 0;

    while (opcao != 7) {
        System.out.println("===== SISTEMA DA BIBLIOTECA =====");
        System.out.println("1 - Cadastrar Livro");
        System.out.println("2 - Listar Livros");
        System.out.println("3 - Cadastrar Usuario");
        System.out.println("4 - Listar Usuarios");
        System.out.println("5 - Realizar Emprestimo");
        System.out.println("6 - Devolver Livro");
        System.out.println("7 - Sair");
        System.out.print("Escolha: ");

        try {
            opcao = sc.nextInt();
            sc.nextLine();

        switch (opcao) {

        case 1:
            System.out.println("\n=== CADASTRO DE LIVRO ===");

            System.out.print("Titulo: ");
            String titulo = sc.nextLine();

            System.out.print("Autor: ");
            String autor = sc.nextLine();

            System.out.print("Ano de publicacao: ");
            int ano = sc.nextInt();
            sc.nextLine();

        livros.add(new Livro(titulo, autor, ano));
            System.out.println("Livro cadastrado com sucesso!");

                 break;

         case 2:
            System.out.println("\n=== LIVROS ===");
                if (livros.isEmpty()) {
                System.out.println("Nenhum livro cadastrado.");
                        } 
                else {
                 for (Livro livro : livros) {
                                livro.mostrarLivro();
                            }
                        }
        break;

        case 3:
             System.out.println("\n=== CADASTRO DE USUARIO ===");
             System.out.println("1 - Aluno");
             System.out.println("2 - Funcionario");
             System.out.print("Escolha: ");

             int tipo = sc.nextInt();
             sc.nextLine();

            System.out.print("Nome: ");
            String nome = sc.nextLine();

            System.out.print("CPF: ");
            String cpf = sc.nextLine();

            System.out.print("Email: ");
            String email = sc.nextLine();

        if (tipo == 1) {

            System.out.print("Curso: ");
            String curso = sc.nextLine();

            System.out.print("Turma: ");
            String turma = sc.nextLine();

        usuarios.add(
          new Aluno(nome, cpf, email, curso, turma));
          System.out.println("Aluno cadastrado!");}
           else if (tipo == 2) {
             System.out.print("Cargo: ");
             String cargo = sc.nextLine();

        usuarios.add(
          new Funcionario(nome, cpf, email, cargo));

          System.out.println("Funcionario cadastrado!"); }
           else {
               System.out.println("Opcao invalida.");
                        }
        break;
            case 4:
                System.out.println("\n=== USUARIOS ===");
                if (usuarios.isEmpty()) {
                System.out.println("Nenhum usuario cadastrado.");}
            else {
                for (Usuario usuario : usuarios) {
                    usuario.listarInformacoes(); }
        }

        break;
             case 5:
                System.out.println("\n=== EMPRESTIMO ===");
                if (livros.isEmpty()) {
                System.out.println("Nao existem livros cadastrados.");
        break;
                        
        }

            for (int i = 0; i < livros.size(); i++) {
            System.out.println(
            (i + 1) + " - " +
            livros.get(i).getTitulo());
        }

            System.out.print("Escolha o livro: ");
            int escolha = sc.nextInt();
            sc.nextLine();

            if (escolha < 1 || escolha > livros.size()) {

            System.out.println("Livro invalido.");} 
             else {
                Livro livro = livros.get(escolha - 1);
                if (livro.isDisponivel()) {

            livro.emprestar();
                System.out.println(
                "Emprestimo realizado!" );}
                
                else {
                    System.out.println(
                    "Esse livro ja esta emprestado.");
                            }
    }

        break;

            case 6:
                System.out.println("\n=== DEVOLUCAO ===");
                if (livros.isEmpty()) {
                System.out.println("Nao existem livros cadastrados.");
                            
        break;
    }

        for (int i = 0; i < livros.size(); i++) {
            System.out.println(
            (i + 1) + " - " +
            livros.get(i).getTitulo());
    }

                        
    System.out.print("Escolha o livro: ");
    int numero = sc.nextInt();
    sc.nextLine();

        if (numero < 1 || numero > livros.size()) {
            System.out.println("Livro invalido.");}
            
    else {
        Livro livro = livros.get(numero - 1);
        if (!livro.isDisponivel()) {

    livro.devolver();
        System.out.println(
        "Livro devolvido!" );} 
        
    else {
        System.out.println(
       "Esse livro ja esta disponivel." );
                }
    }

    break;

        case 7:
            System.out.println("Programa encerrado.");
    break;

        default:
            System.out.println("Opcao invalida."); }
    } catch (Exception e) {

        System.out.println(
        "Erro! Digite uma informacao valida." );

    sc.nextLine();
            }
        }

    sc.close();
    }
}