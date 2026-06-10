package model;

// HERANÇA: Idoso herda de Paciente
public class Idoso extends Paciente {
    // ENCAPSULAMENTO: dados específicos do idoso
    private boolean temDiabetes;
    private boolean temHipertensao;
    private boolean temProblemasArticulares;

    public Idoso(String nome, int idade, String sexo,
                 double peso, double altura,
                 double circAbdominal, String nivelAtividade,
                 boolean temDiabetes, boolean temHipertensao,
                 boolean temProblemasArticulares) {
        super(nome, idade, sexo, peso, altura, circAbdominal, nivelAtividade);
        this.temDiabetes = temDiabetes;
        this.temHipertensao = temHipertensao;
        this.temProblemasArticulares = temProblemasArticulares;
    }

    public boolean isTemDiabetes() { return temDiabetes; }
    public boolean isTemHipertensao() { return temHipertensao; }
    public boolean isTemProblemasArticulares() { return temProblemasArticulares; }

    // POLIMORFISMO: recomendação adaptada para idosos
    @Override
    public String getRecomendacao() {
        double imc = calcularIMC();
        StringBuilder sb = new StringBuilder();
        sb.append("=== RECOMENDAÇÕES PARA IDOSO (60+) ===\n\n");
        sb.append("IMC: ").append(String.format("%.1f", imc)).append(" | ").append(getCategoria()).append("\n\n");

        sb.append("🏥 Condições de Saúde:\n");
        sb.append(temDiabetes ? "• Diabetes: SIM ⚠\n" : "• Diabetes: Não\n");
        sb.append(temHipertensao ? "• Hipertensão: SIM ⚠\n" : "• Hipertensão: Não\n");
        sb.append(temProblemasArticulares ? "• Articulações: SIM ⚠\n" : "• Articulações: Não\n\n");

        sb.append("🥗 Alimentação:\n");
        sb.append("• Aumentar consumo de proteínas para preservar massa muscular\n");
        if (temDiabetes) {
            sb.append("• Controlar carboidratos — índice glicêmico baixo\n");
            sb.append("• Monitorar glicemia regularmente\n");
        }
        if (temHipertensao) {
            sb.append("• Reduzir sódio: máximo 2g/dia (evitar sal e processados)\n");
        }
        sb.append("• Ingestão adequada de cálcio e vitamina D\n");
        sb.append("• Hidratação frequente — idosos sentem menos sede\n\n");

        sb.append("🚶 Exercícios Seguros:\n");
        if (temProblemasArticulares) {
            sb.append("• Natação e hidroginástica são ideais (baixo impacto)\n");
            sb.append("• Evitar exercícios de impacto alto\n");
        } else {
            sb.append("• Caminhada de 30 min/dia, 5x/semana\n");
            sb.append("• Musculação leve para força e equilíbrio\n");
        }
        sb.append("• Exercícios de equilíbrio para prevenção de quedas\n");
        sb.append("• Sempre com acompanhamento médico antes de iniciar\n");

        return sb.toString();
    }

    @Override
    public String getCategoria() {
        return "Idoso - " + super.getCategoria();
    }
}
