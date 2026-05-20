public class Armazem implements Setor {

    private int quantidadeProdutos;
    private boolean possuiRisco;

    public Armazem(int quantidadeProdutos, boolean possuiRisco) {
        this.quantidadeProdutos = quantidadeProdutos;
        this.possuiRisco = possuiRisco;
    }

    public int getQuantidadeProdutos() {
        return quantidadeProdutos;
    }

    public boolean isPossuiRisco() {
        return possuiRisco;
    }

    @Override
    public void aceitar(VisitanteSetor visitante) {
        visitante.visitar(this);
    }
}