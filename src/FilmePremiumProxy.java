public class FilmePremiumProxy  implements Conteudo{

    private FilmePremium filmePremium = new FilmePremium();

    @Override
    public void assistir(Usuario usuario) {
        if(usuario == null){
            throw new IllegalArgumentException("Usuário inválido!");
        }
        if(usuario.getPlano().equals("PREMIUM")){
            System.out.println("Acesso liberado para " + usuario.getNome());
            filmePremium.assistir(usuario);
        }
        else{
            System.out.println("Acesso negado para " + usuario.getNome() +
                    ".Conteúdo reservado apenas para usuários PREMIUM");
        }
    }
}
