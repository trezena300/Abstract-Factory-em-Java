package factory;
import products.Botao;
import products.BotaoLinux;
import products.Janela;
import products.JanelaLinux;

public class LinuxFactory implements GUIFactory {

    @Override
    public Botao criarBotao() {
        return new BotaoLinux();
    }

    @Override
    public Janela criarJanela() {
        return new JanelaLinux();
    }
}
