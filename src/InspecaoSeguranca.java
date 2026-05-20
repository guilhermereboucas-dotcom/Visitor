public class InspecaoSeguranca implements VisitanteSetor {

    @Override
    public void visitar(Armazem armazem) {
        System.out.println("Inspeção no Armazém:");
        System.out.println("Quantidade de produtos: " + armazem.getQuantidadeProdutos());

        if (armazem.isPossuiRisco()) {
            System.out.println("Risco encontrado no armazenamento.");
        } else {
            System.out.println("Armazém seguro.");
        }

        System.out.println("--------------------------------");
    }

    @Override
    public void visitar(Administrativo administrativo) {
        System.out.println("Inspeção no Administrativo:");
        System.out.println("Funcionários: " + administrativo.getQuantidadeFuncionarios());
        System.out.println("Setor administrativo inspecionado.");
        System.out.println("--------------------------------");
    }

    @Override
    public void visitar(Frota frota) {
        System.out.println("Inspeção na Frota:");
        System.out.println("Veículos: " + frota.getQuantidadeVeiculos());

        if (frota.isManutencaoEmDia()) {
            System.out.println("Veículos com manutenção em dia.");
        } else {
            System.out.println("Veículos precisam de manutenção.");
        }

        System.out.println("--------------------------------");
    }

    @Override
    public void visitar(Producao producao) {
        System.out.println("Inspeção na Produção:");
        System.out.println("Máquinas: " + producao.getQuantidadeMaquinas());
        System.out.println("Produção avaliada para segurança.");
        System.out.println("--------------------------------");
    }
}