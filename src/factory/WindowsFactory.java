package factory;
import products.Botao;
import products.BotaoWindows;
import products.JanelaWindows;
import products.Janela;


public class WindowsFactory implements GUIFactory {

    @Override
    public Botao criarBotao() {
        return new BotaoWindows();
    }

    @Override
    public Janela criarJanela() {
        return new JanelaWindows();
    }
}
