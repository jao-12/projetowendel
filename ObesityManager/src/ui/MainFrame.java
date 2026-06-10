package ui;

import model.*;
import service.GestorPacientes;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class MainFrame extends JFrame {

    // ── Cores do sistema ──────────────────────────────────────────
    private static final Color COR_FUNDO        = new Color(0xF0F7F4);
    private static final Color COR_PRIMARIA      = new Color(0x2E7D5C);
    private static final Color COR_PRIMARIA_DARK = new Color(0x1A5C41);
    private static final Color COR_ACENTO        = new Color(0xFF6B35);
    private static final Color COR_CARD          = Color.WHITE;
    private static final Color COR_TEXTO         = new Color(0x1E2D2A);
    private static final Color COR_TEXTO_SUAVE   = new Color(0x6B8F7E);
    private static final Color COR_BORDA         = new Color(0xD4E8DF);
    private static final Color IMC_BAIXO         = new Color(0x5B9BD5);
    private static final Color IMC_NORMAL        = new Color(0x70B86E);
    private static final Color IMC_SOBREPESO     = new Color(0xF0C060);
    private static final Color IMC_OBESO         = new Color(0xE05757);

    // ── Componentes principais ────────────────────────────────────
    private final GestorPacientes gestor = new GestorPacientes();
    private JTable tabelaPacientes;
    private DefaultTableModel tableModel;
    private JTextArea areaRecomendacao;
    private JLabel lblImcValor, lblImcCategoria;
    private JPanel painelIMCBarra;

    // ── Campos do formulário ──────────────────────────────────────
    private JTextField tfNome, tfIdade, tfPeso, tfAltura, tfCirc;
    private JComboBox<String> cbSexo, cbAtividade, cbTipo;
    // campos extras (criança / idoso)
    private JTextField tfHorasTelas;
    private JCheckBox  chkEsporte, chkDiabetes, chkHipertensao, chkArticulacao;
    private JPanel     painelExtras;

    public MainFrame() {
        super("🌿 Saúde em Forma — Sistema de Combate à Obesidade");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 760);
        setMinimumSize(new Dimension(1000, 650));
        setLocationRelativeTo(null);
        getContentPane().setBackground(COR_FUNDO);

        initUI();
        setVisible(true);
    }

    // ════════════════════════════════════════════════════════════════
    //  INIT UI
    // ════════════════════════════════════════════════════════════════
    private void initUI() {
        setLayout(new BorderLayout(0, 0));
        add(criarHeader(),  BorderLayout.NORTH);
        add(criarConteudo(), BorderLayout.CENTER);
    }

    // ── Header ────────────────────────────────────────────────────
    private JPanel criarHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(COR_PRIMARIA);
        header.setBorder(new EmptyBorder(18, 28, 18, 28));

        JLabel titulo = new JLabel("🌿 Saúde em Forma");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setForeground(Color.WHITE);

        JLabel subtitulo = new JLabel("Sistema de Gestão e Combate à Obesidade");
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitulo.setForeground(new Color(0xB8DFD0));

        JPanel textos = new JPanel();
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        textos.setOpaque(false);
        textos.add(titulo);
        textos.add(subtitulo);

        JLabel badge = new JLabel("OOP Demo: Herança · Encapsulamento · Polimorfismo");
        badge.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        badge.setForeground(new Color(0x9ECFBE));

        header.add(textos, BorderLayout.WEST);
        header.add(badge,  BorderLayout.EAST);
        return header;
    }

    // ── Conteúdo principal ────────────────────────────────────────
    private JSplitPane criarConteudo() {
        JSplitPane split = new JSplitPane(
                JSplitPane.HORIZONTAL_SPLIT,
                criarPainelEsquerdo(),
                criarPainelDireito());
        split.setDividerLocation(430);
        split.setDividerSize(4);
        split.setBorder(null);
        split.setBackground(COR_FUNDO);
        return split;
    }

    // ════════════════════════════════════════════════════════════════
    //  PAINEL ESQUERDO — Formulário
    // ════════════════════════════════════════════════════════════════
    private JPanel criarPainelEsquerdo() {
        JPanel p = new JPanel(new BorderLayout(0, 12));
        p.setBackground(COR_FUNDO);
        p.setBorder(new EmptyBorder(16, 16, 16, 8));

        p.add(criarCardTitulo("➕ Cadastrar Paciente"), BorderLayout.NORTH);
        p.add(criarFormulario(),                        BorderLayout.CENTER);
        p.add(criarBotoesFormulario(),                  BorderLayout.SOUTH);
        return p;
    }

    private JLabel criarCardTitulo(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lbl.setForeground(COR_PRIMARIA);
        lbl.setBorder(new EmptyBorder(0, 0, 4, 0));
        return lbl;
    }

    private JScrollPane criarFormulario() {
        JPanel form = new JPanel();
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBackground(COR_CARD);
        form.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(COR_BORDA, 1, true),
                new EmptyBorder(16, 16, 16, 16)));

        // Tipo de paciente
        cbTipo = new JComboBox<>(new String[]{"Adulto", "Criança/Adolescente", "Idoso (60+)"});
        cbTipo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cbTipo.addActionListener(e -> atualizarCamposExtras());

        tfNome   = criarTextField("ex.: Maria Silva");
        tfIdade  = criarTextField("ex.: 35");
        cbSexo   = new JComboBox<>(new String[]{"Feminino", "Masculino"});
        cbSexo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tfPeso   = criarTextField("ex.: 72.5");
        tfAltura = criarTextField("ex.: 1.68");
        tfCirc   = criarTextField("ex.: 85");
        cbAtividade = new JComboBox<>(new String[]{"Sedentário","Leve","Moderado","Intenso"});
        cbAtividade.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        form.add(rotulo("Tipo de Paciente")); form.add(cbTipo); form.add(Box.createVerticalStrut(8));
        form.add(rotulo("Nome Completo"));    form.add(tfNome); form.add(Box.createVerticalStrut(8));
        form.add(rotulo("Idade"));            form.add(tfIdade);form.add(Box.createVerticalStrut(8));
        form.add(rotulo("Sexo"));             form.add(cbSexo); form.add(Box.createVerticalStrut(8));
        form.add(rotulo("Peso (kg)"));        form.add(tfPeso); form.add(Box.createVerticalStrut(8));
        form.add(rotulo("Altura (m)"));       form.add(tfAltura);form.add(Box.createVerticalStrut(8));
        form.add(rotulo("Circunferência Abdominal (cm)")); form.add(tfCirc); form.add(Box.createVerticalStrut(8));
        form.add(rotulo("Nível de Atividade")); form.add(cbAtividade); form.add(Box.createVerticalStrut(12));

        // Campos extras dinâmicos
        painelExtras = new JPanel();
        painelExtras.setLayout(new BoxLayout(painelExtras, BoxLayout.Y_AXIS));
        painelExtras.setBackground(COR_CARD);
        painelExtras.setOpaque(false);

        // Criança
        tfHorasTelas = criarTextField("ex.: 3");
        chkEsporte   = new JCheckBox("Pratica esporte?");
        estilizarCheckBox(chkEsporte);

        // Idoso
        chkDiabetes    = new JCheckBox("Tem Diabetes?");
        chkHipertensao = new JCheckBox("Tem Hipertensão?");
        chkArticulacao = new JCheckBox("Problemas Articulares?");
        estilizarCheckBox(chkDiabetes);
        estilizarCheckBox(chkHipertensao);
        estilizarCheckBox(chkArticulacao);

        form.add(painelExtras);
        atualizarCamposExtras();

        JScrollPane scroll = new JScrollPane(form);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(COR_CARD);
        return scroll;
    }

    private void atualizarCamposExtras() {
        painelExtras.removeAll();
        String tipo = (String) cbTipo.getSelectedItem();

        if ("Criança/Adolescente".equals(tipo)) {
            painelExtras.add(rotulo("Horas de Telas por Dia"));
            painelExtras.add(tfHorasTelas);
            painelExtras.add(Box.createVerticalStrut(6));
            painelExtras.add(chkEsporte);
        } else if ("Idoso (60+)".equals(tipo)) {
            painelExtras.add(chkDiabetes);
            painelExtras.add(Box.createVerticalStrut(4));
            painelExtras.add(chkHipertensao);
            painelExtras.add(Box.createVerticalStrut(4));
            painelExtras.add(chkArticulacao);
        }

        painelExtras.revalidate();
        painelExtras.repaint();
    }

    private JPanel criarBotoesFormulario() {
        JPanel p = new JPanel(new GridLayout(1, 2, 8, 0));
        p.setOpaque(false);
        p.setBorder(new EmptyBorder(8, 0, 0, 0));

        JButton btnAdicionar = criarBotao("✔ Adicionar Paciente", COR_PRIMARIA);
        JButton btnLimpar    = criarBotao("✖ Limpar", new Color(0x9E9E9E));

        btnAdicionar.addActionListener(e -> adicionarPaciente());
        btnLimpar.addActionListener(e -> limparFormulario());

        p.add(btnAdicionar);
        p.add(btnLimpar);
        return p;
    }

    // ════════════════════════════════════════════════════════════════
    //  PAINEL DIREITO — Lista + Detalhes
    // ════════════════════════════════════════════════════════════════
    private JPanel criarPainelDireito() {
        JPanel p = new JPanel(new BorderLayout(0, 12));
        p.setBackground(COR_FUNDO);
        p.setBorder(new EmptyBorder(16, 8, 16, 16));

        // Norte: card de IMC
        p.add(criarCardIMC(), BorderLayout.NORTH);

        // Centro: split vertical lista + recomendações
        JSplitPane vertical = new JSplitPane(JSplitPane.VERTICAL_SPLIT,
                criarPainelLista(),
                criarPainelRecomendacao());
        vertical.setDividerLocation(260);
        vertical.setDividerSize(4);
        vertical.setBorder(null);
        p.add(vertical, BorderLayout.CENTER);

        return p;
    }

    private JPanel criarCardIMC() {
        JPanel card = new JPanel(new BorderLayout(12, 0));
        card.setBackground(COR_CARD);
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(COR_BORDA, 1, true),
                new EmptyBorder(12, 16, 12, 16)));

        // IMC valor + categoria
        lblImcValor    = new JLabel("--.-");
        lblImcValor.setFont(new Font("Segoe UI", Font.BOLD, 36));
        lblImcValor.setForeground(COR_PRIMARIA);

        lblImcCategoria = new JLabel("Selecione um paciente");
        lblImcCategoria.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblImcCategoria.setForeground(COR_TEXTO_SUAVE);

        JPanel info = new JPanel();
        info.setOpaque(false);
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        JLabel lblTituloIMC = new JLabel("IMC");
        lblTituloIMC.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblTituloIMC.setForeground(COR_TEXTO_SUAVE);
        info.add(lblTituloIMC);
        info.add(lblImcValor);
        info.add(lblImcCategoria);

        // Barra IMC visual
        painelIMCBarra = criarBarraIMC();

        card.add(info,         BorderLayout.WEST);
        card.add(painelIMCBarra, BorderLayout.CENTER);
        return card;
    }

    private JPanel criarBarraIMC() {
        JPanel barra = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int w = getWidth(), h = getHeight();
                int segH = 18, y = (h - segH) / 2;
                int segW = w / 4;
                // Segmentos
                g2.setColor(IMC_BAIXO);      g2.fillRoundRect(0,           y, segW-2, segH, 6, 6);
                g2.setColor(IMC_NORMAL);     g2.fillRect(segW,              y, segW-2, segH);
                g2.setColor(IMC_SOBREPESO);  g2.fillRect(segW*2,            y, segW-2, segH);
                g2.setColor(IMC_OBESO);      g2.fillRoundRect(segW*3,       y, segW-2, segH, 6, 6);
                // Labels
                g2.setColor(COR_TEXTO_SUAVE);
                g2.setFont(new Font("Segoe UI", Font.PLAIN, 10));
                String[] labels = {"< 18.5", "18.5–25", "25–30", "> 30"};
                String[] nomes  = {"Abaixo", "Normal", "Sobrepeso", "Obeso"};
                for (int i = 0; i < 4; i++) {
                    int cx = segW * i + segW / 2;
                    g2.drawString(nomes[i],  cx - g2.getFontMetrics().stringWidth(nomes[i])/2, y - 4);
                    g2.drawString(labels[i], cx - g2.getFontMetrics().stringWidth(labels[i])/2, y + segH + 14);
                }
                g2.dispose();
            }
        };
        barra.setOpaque(false);
        barra.setPreferredSize(new Dimension(300, 70));
        return barra;
    }

    private JPanel criarPainelLista() {
        JPanel p = new JPanel(new BorderLayout(0, 8));
        p.setBackground(COR_FUNDO);

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.add(criarCardTitulo("👥 Pacientes Cadastrados"), BorderLayout.WEST);
        JButton btnRemover = criarBotao("🗑 Remover", new Color(0xE05757));
        btnRemover.setPreferredSize(new Dimension(110, 28));
        btnRemover.addActionListener(e -> removerPaciente());
        header.add(btnRemover, BorderLayout.EAST);
        p.add(header, BorderLayout.NORTH);

        // Tabela
        String[] colunas = {"Nome", "Tipo", "IMC", "Categoria"};
        tableModel = new DefaultTableModel(colunas, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabelaPacientes = new JTable(tableModel);
        estilizarTabela();
        tabelaPacientes.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) exibirDetalhes();
        });

        JScrollPane scroll = new JScrollPane(tabelaPacientes);
        scroll.setBorder(new LineBorder(COR_BORDA, 1, true));
        p.add(scroll, BorderLayout.CENTER);

        JButton btnEstat = criarBotao("📊 Ver Estatísticas", COR_PRIMARIA);
        btnEstat.addActionListener(e -> verEstatisticas());
        p.add(btnEstat, BorderLayout.SOUTH);
        return p;
    }

    private JPanel criarPainelRecomendacao() {
        JPanel p = new JPanel(new BorderLayout(0, 6));
        p.setBackground(COR_FUNDO);
        p.add(criarCardTitulo("💡 Recomendações Personalizadas"), BorderLayout.NORTH);

        areaRecomendacao = new JTextArea("← Selecione um paciente na lista para ver as recomendações.");
        areaRecomendacao.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        areaRecomendacao.setEditable(false);
        areaRecomendacao.setLineWrap(true);
        areaRecomendacao.setWrapStyleWord(true);
        areaRecomendacao.setBackground(COR_CARD);
        areaRecomendacao.setForeground(COR_TEXTO);
        areaRecomendacao.setBorder(new EmptyBorder(12, 14, 12, 14));

        JScrollPane scroll = new JScrollPane(areaRecomendacao);
        scroll.setBorder(new LineBorder(COR_BORDA, 1, true));
        p.add(scroll, BorderLayout.CENTER);
        return p;
    }

    // ════════════════════════════════════════════════════════════════
    //  LÓGICA DE NEGÓCIO
    // ════════════════════════════════════════════════════════════════
    private void adicionarPaciente() {
        try {
            String nome   = tfNome.getText().trim();
            int    idade  = Integer.parseInt(tfIdade.getText().trim());
            String sexo   = (String) cbSexo.getSelectedItem();
            double peso   = Double.parseDouble(tfPeso.getText().trim());
            double altura = Double.parseDouble(tfAltura.getText().trim());
            double circ   = Double.parseDouble(tfCirc.getText().trim());
            String ativ   = (String) cbAtividade.getSelectedItem();
            String tipo   = (String) cbTipo.getSelectedItem();

            if (nome.isEmpty()) { mostrarErro("Informe o nome do paciente."); return; }

            // POLIMORFISMO em ação: criamos subtipos diferentes
            Paciente p;
            if ("Criança/Adolescente".equals(tipo)) {
                double horas = Double.parseDouble(tfHorasTelas.getText().trim());
                p = new Crianca(nome, idade, sexo, peso, altura, circ, ativ, horas, chkEsporte.isSelected());
            } else if ("Idoso (60+)".equals(tipo)) {
                p = new Idoso(nome, idade, sexo, peso, altura, circ, ativ,
                        chkDiabetes.isSelected(), chkHipertensao.isSelected(), chkArticulacao.isSelected());
            } else {
                p = new Paciente(nome, idade, sexo, peso, altura, circ, ativ);
            }

            gestor.adicionarPaciente(p);
            adicionarLinhaTabela(p);
            limparFormulario();
            JOptionPane.showMessageDialog(this,
                    "✔ " + nome + " cadastrado com sucesso!",
                    "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            mostrarErro("Verifique os campos numéricos (Idade, Peso, Altura, Circunferência).");
        }
    }

    private void adicionarLinhaTabela(Paciente p) {
        tableModel.addRow(new Object[]{
                p.getNome(),
                p.getClass().getSimpleName(),
                String.format("%.1f", p.calcularIMC()),
                p.getCategoria()   // POLIMORFISMO: cada subclasse retorna categoria diferente
        });
    }

    private void removerPaciente() {
        int row = tabelaPacientes.getSelectedRow();
        if (row == -1) { mostrarErro("Selecione um paciente para remover."); return; }
        int confirm = JOptionPane.showConfirmDialog(this,
                "Remover o paciente selecionado?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            gestor.removerPaciente(row);
            tableModel.removeRow(row);
            areaRecomendacao.setText("← Selecione um paciente para ver as recomendações.");
            lblImcValor.setText("--.-");
            lblImcCategoria.setText("Selecione um paciente");
        }
    }

    private void exibirDetalhes() {
        int row = tabelaPacientes.getSelectedRow();
        if (row == -1) return;
        Paciente p = gestor.getPaciente(row);

        // POLIMORFISMO: getRecomendacao() chama versão da subclasse correta
        areaRecomendacao.setText(p.getRecomendacao());
        areaRecomendacao.setCaretPosition(0);

        double imc = p.calcularIMC();
        lblImcValor.setText(String.format("%.1f", imc));
        lblImcCategoria.setText(p.getCategoria());

        // Cor dinâmica conforme IMC
        if (imc < 18.5)      lblImcValor.setForeground(IMC_BAIXO);
        else if (imc < 25.0) lblImcValor.setForeground(IMC_NORMAL);
        else if (imc < 30.0) lblImcValor.setForeground(IMC_SOBREPESO);
        else                 lblImcValor.setForeground(IMC_OBESO);
    }

    private void verEstatisticas() {
        JOptionPane.showMessageDialog(this,
                gestor.getResumoEstatisticas(),
                "📊 Estatísticas Gerais",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void limparFormulario() {
        tfNome.setText(""); tfIdade.setText(""); tfPeso.setText("");
        tfAltura.setText(""); tfCirc.setText(""); tfHorasTelas.setText("");
        cbSexo.setSelectedIndex(0); cbAtividade.setSelectedIndex(0); cbTipo.setSelectedIndex(0);
        chkEsporte.setSelected(false); chkDiabetes.setSelected(false);
        chkHipertensao.setSelected(false); chkArticulacao.setSelected(false);
    }

    // ════════════════════════════════════════════════════════════════
    //  HELPERS DE UI
    // ════════════════════════════════════════════════════════════════
    private JLabel rotulo(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lbl.setForeground(COR_TEXTO_SUAVE);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        lbl.setBorder(new EmptyBorder(0, 0, 2, 0));
        return lbl;
    }

    private JTextField criarTextField(String placeholder) {
        JTextField tf = new JTextField();
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tf.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        tf.setAlignmentX(Component.LEFT_ALIGNMENT);
        tf.setToolTipText(placeholder);
        tf.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(COR_BORDA, 1, true),
                new EmptyBorder(4, 8, 4, 8)));
        return tf;
    }

    private JButton criarBotao(String texto, Color cor) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBackground(cor);
        btn.setForeground(Color.WHITE);
        btn.setBorder(new EmptyBorder(8, 14, 8, 14));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setOpaque(true);
        btn.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) {
                btn.setBackground(cor.darker());
            }
            @Override public void mouseExited(MouseEvent e) {
                btn.setBackground(cor);
            }
        });
        return btn;
    }

    private void estilizarCheckBox(JCheckBox chk) {
        chk.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        chk.setForeground(COR_TEXTO);
        chk.setBackground(COR_CARD);
        chk.setOpaque(false);
        chk.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void estilizarTabela() {
        tabelaPacientes.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabelaPacientes.setRowHeight(28);
        tabelaPacientes.setShowGrid(false);
        tabelaPacientes.setIntercellSpacing(new Dimension(0, 0));
        tabelaPacientes.setSelectionBackground(new Color(0xD4EFE3));
        tabelaPacientes.setSelectionForeground(COR_TEXTO);
        tabelaPacientes.setBackground(COR_CARD);
        tabelaPacientes.setForeground(COR_TEXTO);
        tabelaPacientes.setFillsViewportHeight(true);
        // Header
        JTableHeader th = tabelaPacientes.getTableHeader();
        th.setFont(new Font("Segoe UI", Font.BOLD, 12));
        th.setBackground(COR_PRIMARIA);
        th.setForeground(Color.WHITE);
        th.setBorder(null);
    }

    private void mostrarErro(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Atenção", JOptionPane.WARNING_MESSAGE);
    }

    // ════════════════════════════════════════════════════════════════
    //  MAIN
    // ════════════════════════════════════════════════════════════════
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}
        SwingUtilities.invokeLater(MainFrame::new);
    }
}
