import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Setor> setores = new ArrayList<>();

        setores.add(new Armazem(500, true));
        setores.add(new Administrativo(20, true));
        setores.add(new Frota(15, false));
        setores.add(new Producao(30, false));

        InspecaoSeguranca inspecaoSeguranca = new InspecaoSeguranca();
        AvaliacaoLimpeza avaliacaoLimpeza = new AvaliacaoLimpeza();

        System.out.println("===== INSPEÇÃO DE SEGURANÇA =====\n");

        for (Setor setor : setores) {
            setor.aceitar(inspecaoSeguranca);
        }

        System.out.println("\n===== AVALIAÇÃO DE LIMPEZA =====\n");

        for (Setor setor : setores) {
            setor.aceitar(avaliacaoLimpeza);
        }
    }
}