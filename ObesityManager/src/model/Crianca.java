package model;

// HERANÇA: Criança herda de Paciente (cadeia de herança)
public class Crianca extends Paciente {
    // ENCAPSULAMENTO: dado específico de criança
    private double horasTelasDia;
    private boolean praticaEsporte;

    public Crianca(String nome, int idade, String sexo,
                   double peso, double altura,
                   double circAbdominal, String nivelAtividade,
                   double horasTelasDia, boolean praticaEsporte) {
        super(nome, idade, sexo, peso, altura, circAbdominal, nivelAtividade);
        this.horasTelasDia = horasTelasDia;
        this.praticaEsporte = praticaEsporte;
    }

    public double getHorasTelasDia() { return horasTelasDia; }
    public boolean isPraticaEsporte() { return praticaEsporte; }

    // POLIMORFISMO: recomendação completamente diferente para crianças
    @Override
    public String getRecomendacao() {
        double imc = calcularIMC();
        StringBuilder sb = new StringBuilder();
        sb.append("=== RECOMENDAÇÕES PARA CRIANÇA/ADOLESCENTE ===\n\n");
        sb.append("IMC: ").append(String.format("%.1f", imc)).append(" | ").append(getCategoria()).append("\n\n");

        sb.append("🍎 Alimentação:\n");
        sb.append("• Oferecer 5 refeições por dia em horários fixos\n");
        sb.append("• Incluir frutas e vegetais coloridos em todas as refeições\n");
        sb.append("• Reduzir doces, salgadinhos e refrigerantes\n");
        sb.append("• Envolver a criança no preparo dos alimentos\n\n");

        sb.append("🏃 Atividade Física:\n");
        if (!praticaEsporte) {
            sb.append("⚠ Não pratica esporte — incentivar atividade imediatamente!\n");
        }
        sb.append("• Recomendado: 60 min/dia de atividade moderada a intensa\n");
        sb.append("• Brincar ao ar livre, andar de bicicleta, nadar\n\n");

        sb.append("📱 Tempo de Telas: ").append(horasTelasDia).append("h/dia\n");
        if (horasTelasDia > 2) {
            sb.append("⚠ Acima do recomendado! Limite máximo: 2h/dia\n");
            sb.append("• Substituir tempo de tela por atividades físicas\n");
        } else {
            sb.append("✓ Dentro do limite recomendado\n");
        }

        sb.append("\n👨‍👩‍👧 Para os pais:\n");
        sb.append("• Consultar pediatra e nutricionista infantil\n");
        sb.append("• Ser exemplo — hábitos saudáveis começam em casa\n");
        sb.append("• Nunca usar comida como recompensa ou punição\n");

        return sb.toString();
    }

    @Override
    public String getCategoria() {
        return "Infantil/Adolescente - " + super.getCategoria();
    }
}
