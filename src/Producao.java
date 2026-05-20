public class Producao implements Setor {

    private int quantidadeMaquinas;
    private boolean ambienteLimpo;

    public Producao(int quantidadeMaquinas, boolean ambienteLimpo) {
        this.quantidadeMaquinas = quantidadeMaquinas;
        this.ambienteLimpo = ambienteLimpo;
    }

    public int getQuantidadeMaquinas() {
        return quantidadeMaquinas;
    }

    public boolean isAmbienteLimpo() {
        return ambienteLimpo;
    }

    @Override
    public void aceitar(VisitanteSetor visitante) {
        visitante.visitar(this);
    }
}