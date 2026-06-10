# 🌿 Saúde em Forma — Sistema de Combate à Obesidade

Projeto Java com interface gráfica (Swing) demonstrando os pilares da Programação Orientada a Objetos.

## 🎯 Conceitos de OOP utilizados

| Conceito | Onde é aplicado |
|---|---|
| **Herança** | `Paciente` → `Crianca` e `Idoso` herdam de `Pessoa` |
| **Encapsulamento** | Atributos privados com getters/setters em todas as classes |
| **Polimorfismo** | `getRecomendacao()` e `getCategoria()` se comportam diferente em cada subclasse |

## 📁 Estrutura do Projeto

```
ObesityManager/
└── src/
    ├── model/
    │   ├── Pessoa.java          # Classe base abstrata
    │   ├── Paciente.java        # Herda de Pessoa (adulto)
    │   ├── Crianca.java         # Herda de Paciente
    │   └── Idoso.java           # Herda de Paciente
    ├── service/
    │   └── GestorPacientes.java # Lógica de negócio encapsulada
    └── ui/
        └── MainFrame.java       # Interface gráfica Swing (contém o main)
```

## ▶️ Como compilar e executar

### Pré-requisito
- Java JDK 11 ou superior instalado

### Compilar
```bash
# Na raiz do projeto (pasta ObesityManager)
mkdir -p out
javac -d out -sourcepath src $(find src -name "*.java")
```

### Executar
```bash
java -cp out ui.MainFrame
```

### Via IDE (IntelliJ IDEA / Eclipse / VS Code)
1. Importe o projeto como projeto Java simples
2. Marque a pasta `src` como **Sources Root**
3. Execute a classe `ui.MainFrame`

## 🖥️ Funcionalidades

- ✅ Cadastro de 3 tipos de pacientes: Adulto, Criança/Adolescente e Idoso
- ✅ Cálculo automático de IMC
- ✅ Recomendações personalizadas por tipo de paciente (polimorfismo)
- ✅ Análise de circunferência abdominal
- ✅ Estatísticas gerais da base de pacientes
- ✅ Interface gráfica moderna com Swing
