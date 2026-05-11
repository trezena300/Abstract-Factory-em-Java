import products.Botao;
import products.Janela;
import factory.GUIFactory;
import factory.LinuxFactory;
import factory.WindowsFactory;
public class Main {

    public static void main(String[] args) {

        // Escolha do sistema
        GUIFactory factory;

        String sistema = "Windows";

        if (sistema.equalsIgnoreCase("Windows")) {
            factory = new WindowsFactory();
        } else {
            factory = new LinuxFactory();
        }

        // Criando componentes
        Botao botao = factory.criarBotao();
        Janela janela = factory.criarJanela();

        // Usando componentes
        botao.desenhar();
        janela.abrir();
    }
}
