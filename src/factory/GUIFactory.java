package factory;
import products.Botao;
import products.Janela;


public interface GUIFactory {

    Botao criarBotao();

    Janela criarJanela();
}
