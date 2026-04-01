public class Main {
    public static void main(String[] args){

        System.out.println("------CENÁRIO 1------");
        Usuario usuario1 = new Usuario("Carlos","PREMIUM");
        Conteudo conteudo = new FilmePremiumProxy();
        conteudo.assistir(usuario1);

        System.out.println("\n------CENÁRIO 2------");
        Usuario usuario2 = new Usuario("Ana","BASICO");
        conteudo.assistir(usuario2);

        System.out.println("\n------CENÁRIO 3------");
        Usuario usuario3 = new Usuario("Marina","PREMIUM");
        conteudo.assistir(usuario3);

        System.out.println("\n------CENÁRIO 4------");
        Usuario usuario4 = new Usuario("Pedro","BASICO");
        conteudo.assistir(usuario4);

        System.out.println("\n------CENÁRIO 5------");
        try{
            Usuario usuario5 = null;
            conteudo.assistir(usuario5);
        }
        catch (IllegalArgumentException e){
            System.out.println("Erro esperado: " + e.getMessage());
        }

    }
}
