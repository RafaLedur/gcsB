import java.util.ArrayList;

public class CatalogoAutorizacoes{
    private ArrayList<AutorizacaoExame> autorizacoes;

    public CatalogoAutorizacoes() {
        this.autorizacoes = new ArrayList<AutorizacaoExame>();
    }

    public void adicionar(AutorizacaoExame nova) {
        autorizacoes.add(nova);
    }

    public AutorizacaoExame buscarPorCodigo(int codigo) {
        for (int i = 0; i < autorizacoes.size(); i++) {
            if (autorizacoes.get(i).getCodigo() == codigo) {
                return autorizacoes.get(i);
            }
        }
        return null;
    }
}