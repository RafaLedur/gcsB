import java.util.ArrayList;

public class CatalogoAutorizacoes{
    private ArrayList<AutorizacaoExame> autorizacoes;

    public CatalogoAutorizacoes() {
        this.autorizacoes = new ArrayList<AutorizacaoExame>();
    }

    public void adicionar(AutorizacaoExame autorizacao){
        this.autorizacoes.add(autorizacao);
    }

    public AutorizacaoExame buscarPorCodigo(int codigo){
        for (int i = 0; i < autorizacoes.size(); i++) {
            AutorizacaoExame aut = autorizacoes.get(i);
            if (aut.getCodigo() == codigo) {
                return aut;
            }
        }
        return null;
    }

    public ArrayList<AutorizacaoExame> getAutorizacoes(){
        return this.autorizacoes;
    }
}