public class Main {
    public static void main(String[] args) {

        Livro livro1 = new Livro(
            "O Senhor dos Aneis",
            "J. R. R. Tolkien",
            "123456"
        );

        Usuario usuario1 = new Usuario("Ana", 1);

        System.out.println("Livro: " + livro1.getTitulo());
        System.out.println("Emprestado: " + livro1.getEmprestado());

        usuario1.emprestarLivro(livro1);

        System.out.println("\nApós o empréstimo:");
        System.out.println("Livro: " + livro1.getTitulo());
        System.out.println("Emprestado: " + livro1.getEmprestado());

        usuario1.devolverLivro(livro1);

        System.out.println("\nApós a devolução:");
        System.out.println("Livro: " + livro1.getTitulo());
        System.out.println("Emprestado: " + livro1.getEmprestado());
    }
}