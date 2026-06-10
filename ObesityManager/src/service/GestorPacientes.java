package service;

import model.Paciente;
import java.util.ArrayList;
import java.util.List;

// ENCAPSULAMENTO: lógica de negócio isolada no serviço
public class GestorPacientes {
    // ENCAPSULAMENTO: lista interna controlada
    private final List<Paciente> pacientes = new ArrayList<>();

    public void adicionarPaciente(Paciente p) {
        pacientes.add(p);
    }

    public void removerPaciente(int index) {
        if (index >= 0 && index < pacientes.size()) {
            pacientes.remove(index);
        }
    }

    public Paciente getPaciente(int index) {
        return pacientes.get(index);
    }

    public List<Paciente> getTodos() {
        return new ArrayList<>(pacientes); // retorna cópia defensiva
    }

    public int getTotalPacientes() {
        return pacientes.size();
    }

    // Estatísticas encapsuladas
    public double getIMCMedio() {
        if (pacientes.isEmpty()) return 0;
        return pacientes.stream()
                .mapToDouble(Paciente::calcularIMC)
                .average()
                .orElse(0);
    }

    public long getCountPorCategoria(String prefixo) {
        return pacientes.stream()
                .filter(p -> p.getCategoria().contains(prefixo))
                .count();
    }

    public String getResumoEstatisticas() {
        if (pacientes.isEmpty()) return "Nenhum paciente cadastrado.";
        StringBuilder sb = new StringBuilder();
        sb.append("Total de pacientes: ").append(pacientes.size()).append("\n");
        sb.append(String.format("IMC médio: %.1f\n", getIMCMedio()));
        sb.append("Abaixo do peso: ").append(getCountPorCategoria("Abaixo")).append("\n");
        sb.append("Peso normal: ").append(getCountPorCategoria("Normal")).append("\n");
        sb.append("Sobrepeso: ").append(getCountPorCategoria("Sobrepeso")).append("\n");
        sb.append("Obesidade Grau I: ").append(getCountPorCategoria("Grau I")).append("\n");
        sb.append("Obesidade Grau II: ").append(getCountPorCategoria("Grau II")).append("\n");
        sb.append("Obesidade Grau III: ").append(getCountPorCategoria("Grau III")).append("\n");
        return sb.toString();
    }
}
