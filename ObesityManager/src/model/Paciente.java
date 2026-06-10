package model;

// HERANÇA: Paciente herda de Pessoa
public class Paciente extends Pessoa {
    // ENCAPSULAMENTO: atributos privados específicos
    private double peso;       // kg
    private double altura;     // metros
    private double circunferenciaAbdominal; // cm
    private String nivelAtividade; // Sedentário, Leve, Moderado, Intenso

    public Paciente(String nome, int idade, String sexo,
                    double peso, double altura,
                    double circunferenciaAbdominal, String nivelAtividade) {
        super(nome, idade, sexo);
        this.peso = peso;
        this.altura = altura;
        this.circunferenciaAbdominal = circunferenciaAbdominal;
        this.nivelAtividade = nivelAtividade;
    }

    // ENCAPSULAMENTO: acesso controlado via getters/setters
    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }
    public double getAltura() { return altura; }
    public void setAltura(double altura) { this.altura = altura; }
    public double getCircunferenciaAbdominal() { return circunferenciaAbdominal; }
    public void setCircunferenciaAbdominal(double c) { this.circunferenciaAbdominal = c; }
    public String getNivelAtividade() { return nivelAtividade; }
    public void setNivelAtividade(String nivel) { this.nivelAtividade = nivel; }

    // Cálculo do IMC encapsulado
    public double calcularIMC() {
        if (altura <= 0) return 0;
        return peso / (altura * altura);
    }

    // POLIMORFISMO: sobrescrita do método abstrato
    @Override
    public String getRecomendacao() {
        double imc = calcularIMC();
        StringBuilder sb = new StringBuilder();
        sb.append("=== RECOMENDAÇÕES PERSONALIZADAS ===\n\n");

        if (imc < 18.5) {
            sb.append("⚠ IMC abaixo do normal (").append(String.format("%.1f", imc)).append(")\n");
            sb.append("• Aumentar ingestão calórica com alimentos nutritivos\n");
            sb.append("• Consultar nutricionista para plano de ganho de peso saudável\n");
            sb.append("• Praticar musculação para ganho de massa muscular\n");
        } else if (imc < 25.0) {
            sb.append("✓ IMC normal (").append(String.format("%.1f", imc)).append(")\n");
            sb.append("• Manter dieta balanceada e variada\n");
            sb.append("• Praticar ao menos 150 min/semana de atividade moderada\n");
            sb.append("• Continuar hábitos saudáveis atuais\n");
        } else if (imc < 30.0) {
            sb.append("⚠ Sobrepeso (IMC: ").append(String.format("%.1f", imc)).append(")\n");
            sb.append("• Reduzir 300-500 kcal/dia da dieta atual\n");
            sb.append("• Aumentar atividade aeróbica para 200 min/semana\n");
            sb.append("• Evitar ultraprocessados e bebidas açucaradas\n");
            sb.append("• Buscar acompanhamento nutricional\n");
        } else {
            sb.append("✗ Obesidade (IMC: ").append(String.format("%.1f", imc)).append(")\n");
            sb.append("• Consultar médico e nutricionista URGENTE\n");
            sb.append("• Plano alimentar com déficit calórico supervisionado\n");
            sb.append("• Exercícios de baixo impacto (natação, caminhada)\n");
            sb.append("• Acompanhamento psicológico pode ser indicado\n");
            sb.append("• Verificar risco cardiovascular com exames\n");
        }

        sb.append("\n-- Circunferência Abdominal --\n");
        if (getSexo().equalsIgnoreCase("Masculino") && circunferenciaAbdominal > 94) {
            sb.append("⚠ Risco metabólico aumentado (> 94 cm em homens)\n");
        } else if (getSexo().equalsIgnoreCase("Feminino") && circunferenciaAbdominal > 80) {
            sb.append("⚠ Risco metabólico aumentado (> 80 cm em mulheres)\n");
        } else {
            sb.append("✓ Circunferência abdominal dentro do recomendado\n");
        }

        return sb.toString();
    }

    // POLIMORFISMO: sobrescrita de getCategoria
    @Override
    public String getCategoria() {
        double imc = calcularIMC();
        if (imc < 18.5) return "Abaixo do Peso";
        if (imc < 25.0) return "Peso Normal";
        if (imc < 30.0) return "Sobrepeso";
        if (imc < 35.0) return "Obesidade Grau I";
        if (imc < 40.0) return "Obesidade Grau II";
        return "Obesidade Grau III (Mórbida)";
    }
}
