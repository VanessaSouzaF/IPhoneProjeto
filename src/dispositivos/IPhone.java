package dispositivos;

import interfaces.IAparelhoTelefonico;
import interfaces.INavegadorInternet;
import interfaces.IReprodutorMusical;

public class IPhone implements IAparelhoTelefonico, IReprodutorMusical, INavegadorInternet{

    //Reprodutor Musical
    @Override
    public void tocar() {
        System.out.println("Tocando musica ...");
    }

    public void pausar() {
        System.out.println("Musica pausada.");
    }

    public void selecionarMusica(String musica) {
        System.out.println("Musica selecionada: " + musica);
    }

    //Aparelho telefonica
    @Override
    public void ligar(String numero) {
        System.out.println("Ligando para: " + numero);
    }
    public void atender() {
        System.out.println("Atendendo chamada ...");
    }
    public void iniciarCorreioVoz() {
        System.out.println("Correio de voz iniciado.");
    }

    //Navegador de Internet
    @Override
    public void exibirPagina(String url) {
        System.out.println("Exibindo página: " + url);
    }
    public void adicionarNovaAba() {
        System.out.println("Nova aba adicionada.");
    }
    public void atualizarPagina() {
        System.out.println("Página atualizada.");
    }
}
