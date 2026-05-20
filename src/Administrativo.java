public class Administrativo implements Setor {

    private int quantidadeFuncionarios;
    private boolean organizado;

    public Administrativo(int quantidadeFuncionarios, boolean organizado) {
        this.quantidadeFuncionarios = quantidadeFuncionarios;
        this.organizado = organizado;
    }

    public int getQuantidadeFuncionarios() {
        return quantidadeFuncionarios;
    }

    public boolean isOrganizado() {
        return organizado;
    }

    @Override
    public void aceitar(VisitanteSetor visitante) {
        visitante.visitar(this);
    }
}