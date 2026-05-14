package ProjetoFinal;
import java.util.Scanner;

public class TorneioDeGames {

    static final int maximoJogadores = 8;
    static String[] nomes = new String[maximoJogadores];
    static int[] pontuacoes = new int[maximoJogadores];
    static int totalJogadoresCadastrados = 0;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcaoEscolhida = 0;

        while (opcaoEscolhida != 5) {
            exibirMenu();
            System.out.print("Escolha uma opção: ");
            opcaoEscolhida = sc.nextInt();
            sc.nextLine();

            switch (opcaoEscolhida) {
                case 1:
                    cadastrarJogador();
                    break;
                case 2:
                    registrarPontuacao();
                    break;
                case 3:
                    exibirRanking();
                    break;
                case 4:
                    buscarJogador();
                    break;
                case 5:
                    encerrarTorneio();
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }

    public static void exibirMenu() {
        System.out.println("====== TORNEIO DE GAMES ======");
        System.out.println("1. Cadastrar Jogador");
        System.out.println("2. Registrar Pontuação");
        System.out.println("3. Exibir Ranking");
        System.out.println("4. Buscar Jogador");
        System.out.println("5. Encerrar Torneio");
    }

    public static void cadastrarJogador() {
        if (totalJogadoresCadastrados >= maximoJogadores) {
            System.out.println("Torneio cheio! Não é possível cadastrar mais jogadores.");
            return;
        }
        System.out.print("Digite o nome do jogador: ");
        String nomeJogador = sc.nextLine();

        nomes[totalJogadoresCadastrados] = nomeJogador;
        pontuacoes[totalJogadoresCadastrados] = 0;
        totalJogadoresCadastrados++;

        System.out.println("Jogador " + nomeJogador + " cadastrado com sucesso! (" + totalJogadoresCadastrados + "/8)");
    }

    public static int BuscadorLinear(String nomeBuscado) {
        for (int i = 0; i < totalJogadoresCadastrados; i++) {
            if (nomes[i].equalsIgnoreCase(nomeBuscado)) {
                return i;
            }
        }
        return -1;
    }

    public static void registrarPontuacao() {
        System.out.print("Nome do jogador: ");
        String buscarNomeJogador = sc.nextLine();
        int indiceJogador = BuscadorLinear(buscarNomeJogador);

        if (indiceJogador != -1) {
            System.out.print("Pontuacao: ");
            int novaPontuacao = sc.nextInt();

            if (novaPontuacao < 0) {
                System.out.println("Pontuações negativas não são permitidas.");
            } else {
                pontuacoes[indiceJogador] = novaPontuacao;
                System.out.println("Pontuacao de " + nomes[indiceJogador] + " registrada: " + novaPontuacao + " pontos.");
            }
        } else {
            System.out.println("Jogador nao encontrado no torneio.");
        }
    }

    public static void exibirRanking() {
        if (totalJogadoresCadastrados == 0) {
            System.out.println("Nenhum jogador cadastrado para exibir ranking.");
            return;
        }

        for (int i = 0; i < totalJogadoresCadastrados - 1; i++) {
            for (int j = 0; j < totalJogadoresCadastrados - 1 - i; j++) {
                if (pontuacoes[j] < pontuacoes[j + 1]) {

                    int pontuacaoTemp = pontuacoes[j];
                    pontuacoes[j] = pontuacoes[j + 1];
                    pontuacoes[j + 1] = pontuacaoTemp;

                    String nomeTemp = nomes[j];
                    nomes[j] = nomes[j + 1];
                    nomes[j + 1] = nomeTemp;
                }
            }
        }

        System.out.println("====== RANKING =====");
        for (int i = 0; i < totalJogadoresCadastrados; i++) {
            String statusPontuacao = (pontuacoes[i] == 0) ? "sem pontuacao" : pontuacoes[i] + " pts";
            System.out.println((i + 1) + ". " + nomes[i] + " " + statusPontuacao);
        }
    }

    public static void buscarJogador() {
        System.out.print("Nome do jogador: ");
        String buscaNome = sc.nextLine();
        int indiceEncontrado = BuscadorLinear(buscaNome);

        if (indiceEncontrado != -1) {
            System.out.println("Jogador: " + nomes[indiceEncontrado] + " | Pontuacao atual: " + pontuacoes[indiceEncontrado] + " pts");
        } else {
            System.out.println("Jogador nao encontrado no torneio.");
        }
    }

    public static void encerrarTorneio() {
        if (totalJogadoresCadastrados == 0) {
            System.out.println("Nenhum jogador cadastrado. Torneiro encerrado!");
            return;
        }

        int indiceCampeao = 0;
        for (int i = 1; i < totalJogadoresCadastrados; i++) {
            if (pontuacoes[i] > pontuacoes[indiceCampeao]) {
                indiceCampeao = i;
            }
        }

        System.out.println("=== TORNEIO ENCERRADO ===");
        System.out.println("Campeao: " + nomes[indiceCampeao] + " com " + pontuacoes[indiceCampeao] + " pontos!");
    }
}
