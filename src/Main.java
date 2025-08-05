import java.util.Scanner;

import dispositivos.IPhone;

public class Main {
    public static void main(String[] args) {
        IPhone meuIPhone = new IPhone();
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do{
            System.out.println("\n--- MENU iPHONE ---");
            System.out.println("1. Tocar música");
            System.out.println("2. Pausar música");
            System.out.println("3. Selecionar música");
            System.out.println("4. Ligar");
            System.out.println("5. Atender");
            System.out.println("6. Iniciar correio de voz");
            System.out.println("7. Exibir página");
            System.out.println("8. Adicionar nova aba");
            System.out.println("9. Atualizar página");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine(); // Consumir quebra de linha

            switch (opcao) {
                case 1:
                    meuIPhone.tocar();   
                    break;
                case 2:
                    meuIPhone.pausar();
                    break;
                case 3:
                    System.out.print("Digite o nome da música: ");
                    String musica = scanner.nextLine();
                    meuIPhone.selecionarMusica(musica);
                    break;
                case 4:
                    System.out.print("Digite o número para ligar: ");
                    String numero = scanner.nextLine();
                    meuIPhone.ligar(numero);
                    break;
                case 5:
                    meuIPhone.atender();
                    break;
                case 6:
                    meuIPhone.iniciarCorreioVoz();
                    break;
                case 7:
                    System.out.print("Digite a URL: ");
                    String url = scanner.nextLine();
                    meuIPhone.exibirPagina(url);
                    break;
                case 8:
                    meuIPhone.adicionarNovaAba();
                    break;
                case 9:
                    meuIPhone.atualizarPagina();
                    break;
                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;
            
                 default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
        scanner.close();
    }
}
