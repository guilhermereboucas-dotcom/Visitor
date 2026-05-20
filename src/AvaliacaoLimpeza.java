public class AvaliacaoLimpeza implements VisitanteSetor {

    @Override
    public void visitar(Armazem armazem) {
        System.out.println("Avaliação de limpeza no Armazém:");
        System.out.println("Área de armazenamento analisada.");
        System.out.println("--------------------------------");
    }

    @Override
    public void visitar(Administrativo administrativo) {
        System.out.println("Avaliação de limpeza no Administrativo:");

        if (administrativo.isOrganizado()) {
            System.out.println("Setor organizado e limpo.");
        } else {
            System.out.println("Setor necessita de organização.");
        }

        System.out.println("--------------------------------");
    }

    @Override
    public void visitar(Frota frota) {
        System.out.println("Avaliação de limpeza na Frota:");
        System.out.println("Veículos avaliados para limpeza.");
        System.out.println("--------------------------------");
    }

    @Override
    public void visitar(Producao producao) {
        System.out.println("Avaliação de limpeza na Produção:");

        if (producao.isAmbienteLimpo()) {
            System.out.println("Ambiente de produção limpo.");
        } else {
            System.out.println("Ambiente precisa de limpeza.");
        }

        System.out.println("--------------------------------");
    }
}