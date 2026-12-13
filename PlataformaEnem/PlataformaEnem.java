import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.prefs.Preferences;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class PlataformaEnem extends JFrame {

    private final CardLayout cardLayout;
    private final JPanel mainPanel;
    private final BancoDados bancoDados;
    private final List<Runnable> acoesSalvarTodos = new ArrayList<>();

    public PlataformaEnem() {
        setTitle("Engenium Estudante - Plataforma ENEM");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setMinimumSize(new Dimension(900, 600));
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        bancoDados = new BancoDados();

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(criarTelaLogin(), "LOGIN");
        mainPanel.add(criarTelaMenu(), "MENU");

        mainPanel.add(criarTelaModulo(
                "LINGUAGENS",
                "Linguagens - Módulo 01",
                "Língua portuguesa e estrangeira",
                new Color(255, 99, 71),
                Arrays.asList(new Aula("Assistir Vídeo-Aula", "https://youtu.be/ekZi8MYe06g?si=iu8mckIwFOazUK0X"))
        ), "LINGUAGENS");

        mainPanel.add(criarTelaModulo(
                "EXATAS",
                "Exatas - Módulo 01",
                "Matemática, Física, Química",
                new Color(154, 205, 50),
                Arrays.asList(
                        new Aula("Assistir Vídeo-Aula 1", "https://youtu.be/_EmywnyCOM0?si=F3GrJpPJQwKGKAj8"),
                        new Aula("Assistir Vídeo-Aula 2", "https://www.youtube.com/live/mkWojaxTouI?si=ipWpqMqcMiZkllJ8")
                )
        ), "EXATAS");

        mainPanel.add(criarTelaModulo(
                "HUMANAS",
                "Humanas - Módulo 01",
                "História, Geografia, Sociedade",
                new Color(255, 193, 7),
                Arrays.asList(new Aula("Assistir Vídeo-Aula", "https://www.youtube.com/live/_wbtaX3VDt8?si=pa8puv3wQ6GRO5aO"))
        ), "HUMANAS");

        mainPanel.add(criarTelaModulo(
                "NATURAIS",
                "Naturais - Módulo 01",
                "Biologia e Ciências",
                new Color(65, 105, 225),
                Arrays.asList(new Aula("Assistir Vídeo-Aula", "https://www.youtube.com/live/rfvBCtd2VNE?si=uTwTfNmGe0-Somgc"))
        ), "NATURAIS");

        mainPanel.add(criarTelaModulo(
                "OUTROS",
                "Geral / Outros",
                "Dicas e Atualidades",
                new Color(105, 105, 105),
                Arrays.asList(new Aula("Assistir Vídeo-Aula", "https://youtu.be/_EmywnyCOM0?si=F3GrJpPJQwKGKAj8"))
        ), "OUTROS");

        mainPanel.add(criarTelaModulo(
                "REDACAO",
                "Redação - Módulo 01",
                "Estrutura do Texto Dissertativo",
                new Color(72, 209, 204),
                Arrays.asList(new Aula("Assistir Vídeo-Aula", "https://youtu.be/cVlfWDcIAfo?si=CdoRp9hwOqlZvqxk"))
        ), "REDACAO");

        add(mainPanel);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                salvarTodosModulos();
                dispose();
                System.exit(0);
            }
        });

        cardLayout.show(mainPanel, "LOGIN");
    }

    private static class Aula {
        final String rotuloBotao;
        final String link;

        Aula(String rotuloBotao, String link) {
            this.rotuloBotao = rotuloBotao;
            this.link = link;
        }
    }

    private void salvarTodosModulos() {
        for (Runnable acao : acoesSalvarTodos) {
            acao.run();
        }
    }

    private JPanel criarTelaLogin() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(65, 105, 225));
        panel.setBorder(new EmptyBorder(30, 40, 30, 40));

        JPanel centro = new JPanel(new GridBagLayout());
        centro.setOpaque(false);

        JPanel boxLogin = new JPanel();
        boxLogin.setLayout(new BoxLayout(boxLogin, BoxLayout.Y_AXIS));
        boxLogin.setBackground(Color.WHITE);
        boxLogin.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 2),
                new EmptyBorder(25, 30, 25, 30)
        ));
        boxLogin.setPreferredSize(new Dimension(420, 250));

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setFont(new Font("Arial", Font.BOLD, 13));
        lblEmail.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField txtEmail = new JTextField();
        txtEmail.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        txtEmail.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblSenha = new JLabel("Senha:");
        lblSenha.setFont(new Font("Arial", Font.BOLD, 13));
        lblSenha.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPasswordField txtSenha = new JPasswordField();
        txtSenha.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        txtSenha.setAlignmentX(Component.LEFT_ALIGNMENT);

        boxLogin.add(lblEmail);
        boxLogin.add(Box.createVerticalStrut(6));
        boxLogin.add(txtEmail);
        boxLogin.add(Box.createVerticalStrut(16));
        boxLogin.add(lblSenha);
        boxLogin.add(Box.createVerticalStrut(6));
        boxLogin.add(txtSenha);

        JButton btnEntrar = new JButton("Entrar");
        btnEntrar.setFont(new Font("Arial", Font.BOLD, 14));
        btnEntrar.setPreferredSize(new Dimension(140, 44));
        btnEntrar.setFocusPainted(false);
        btnEntrar.addActionListener(e -> cardLayout.show(mainPanel, "MENU"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 20, 0);
        centro.add(boxLogin, gbc);

        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 0, 0);
        centro.add(btnEntrar, gbc);

        panel.add(centro, BorderLayout.CENTER);

        JLabel lblTitulo = new JLabel("Engenium estudante");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(lblTitulo, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel criarTelaMenu() {
        JPanel panel = new JPanel(new GridLayout(3, 2, 20, 20));
        panel.setBorder(new EmptyBorder(35, 35, 35, 35));
        panel.setBackground(Color.WHITE);

        JButton btnLinguagens = criarBotaoMateria("LÍNGUAGENS", new Color(255, 99, 71));
        JButton btnExatas = criarBotaoMateria("EXATAS", new Color(154, 205, 50));
        JButton btnHumanas = criarBotaoMateria("CIÊNCIAS HUMANAS", new Color(255, 193, 7));
        JButton btnNaturais = criarBotaoMateria("CIÊNCIAS NATURAIS", new Color(65, 105, 225));
        JButton btnOutros = criarBotaoMateria("GERAL / OUTROS", new Color(105, 105, 105));
        JButton btnRedacao = criarBotaoMateria("REDAÇÃO", new Color(72, 209, 204));

        btnLinguagens.addActionListener(e -> cardLayout.show(mainPanel, "LINGUAGENS"));
        btnExatas.addActionListener(e -> cardLayout.show(mainPanel, "EXATAS"));
        btnHumanas.addActionListener(e -> cardLayout.show(mainPanel, "HUMANAS"));
        btnNaturais.addActionListener(e -> cardLayout.show(mainPanel, "NATURAIS"));
        btnOutros.addActionListener(e -> cardLayout.show(mainPanel, "OUTROS"));
        btnRedacao.addActionListener(e -> cardLayout.show(mainPanel, "REDACAO"));

        panel.add(btnLinguagens);
        panel.add(btnNaturais);
        panel.add(btnExatas);
        panel.add(btnOutros);
        panel.add(btnHumanas);
        panel.add(btnRedacao);

        return panel;
    }

    private JButton criarBotaoMateria(String texto, Color cor) {
        JButton btn = new JButton(texto);
        btn.setBackground(cor);
        btn.setForeground(Color.BLACK);
        btn.setFont(new Font("Arial", Font.BOLD, 16));
        btn.setFocusPainted(false);
        return btn;
    }

    private void atualizarVisualStatus(JToggleButton toggle, boolean concluido) {
        toggle.setSelected(concluido);
        if (concluido) {
            toggle.setText("status: CONCLUÍDO");
            toggle.setBackground(Color.GREEN);
        } else {
            toggle.setText("status: FALTANDO");
            toggle.setBackground(null);
        }
    }

    private JLabel criarBlocoImagemAula(int largura, int altura) {
        JLabel lblImagemVideo = new JLabel();
        lblImagemVideo.setPreferredSize(new Dimension(largura, altura));
        lblImagemVideo.setMaximumSize(new Dimension(largura, altura));
        lblImagemVideo.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblImagemVideo.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));

        URL imgUrl = getClass().getResource("estudando.png");
        if (imgUrl != null) {
            ImageIcon iconeOriginal = new ImageIcon(imgUrl);
            Image imagemRedimensionada = iconeOriginal.getImage().getScaledInstance(largura, altura, Image.SCALE_SMOOTH);
            lblImagemVideo.setIcon(new ImageIcon(imagemRedimensionada));
        } else {
            lblImagemVideo.setText("<html><center>Vídeo-Aula<br>(Colocar estudando.png)</center></html>");
            lblImagemVideo.setHorizontalAlignment(JLabel.CENTER);
            lblImagemVideo.setForeground(Color.DARK_GRAY);
        }
        return lblImagemVideo;
    }

    private JPanel criarTelaModulo(
            String chaveModulo,
            String tituloModulo,
            String subtituloMateria,
            Color corCabecalho,
            List<Aula> aulas
    ) {
        JPanel panel = new JPanel(new BorderLayout(0, 20));
        panel.setBackground(Color.WHITE);

        JPanel header = new JPanel(new GridLayout(2, 1, 0, 4));
        header.setBackground(corCabecalho);
        header.setBorder(new EmptyBorder(18, 20, 18, 20));

        JLabel lblMod = new JLabel(tituloModulo, JLabel.CENTER);
        lblMod.setForeground(Color.WHITE);
        lblMod.setFont(new Font("Arial", Font.BOLD, 22));

        JLabel lblMat = new JLabel(subtituloMateria, JLabel.CENTER);
        lblMat.setForeground(Color.WHITE);
        lblMat.setFont(new Font("Arial", Font.BOLD, 16));

        header.add(lblMod);
        header.add(lblMat);
        panel.add(header, BorderLayout.NORTH);

        JPanel conteudo = new JPanel(new GridLayout(1, 2, 30, 0));
        conteudo.setBackground(Color.WHITE);
        conteudo.setBorder(new EmptyBorder(10, 30, 30, 30));

        JPanel colunaEsquerda = new JPanel(new BorderLayout(0, 15));
        colunaEsquerda.setOpaque(false);

        BancoDados.ProgressoModulo salvo = bancoDados.buscarProgresso(chaveModulo);

        JToggleButton tglStatus = new JToggleButton();
        tglStatus.setFont(new Font("Arial", Font.BOLD, 12));
        tglStatus.setPreferredSize(new Dimension(220, 36));
        tglStatus.setFocusPainted(false);
        atualizarVisualStatus(tglStatus, "CONCLUIDO".equalsIgnoreCase(salvo.status));

        JTextArea txtAnotacoes = new JTextArea(salvo.anotacoes);
        txtAnotacoes.setBackground(new Color(53, 79, 82));
        txtAnotacoes.setForeground(Color.WHITE);
        txtAnotacoes.setCaretColor(Color.WHITE);
        txtAnotacoes.setFont(new Font("Arial", Font.PLAIN, 15));
        txtAnotacoes.setLineWrap(true);
        txtAnotacoes.setWrapStyleWord(true);
        txtAnotacoes.setBorder(new EmptyBorder(10, 10, 10, 10));

        Runnable salvarEsteModulo = () -> {
            String statusAtual = tglStatus.isSelected() ? "CONCLUIDO" : "FALTANDO";
            bancoDados.salvarProgresso(chaveModulo, statusAtual, txtAnotacoes.getText());
        };
        acoesSalvarTodos.add(salvarEsteModulo);

        tglStatus.addItemListener(e -> {
            atualizarVisualStatus(tglStatus, tglStatus.isSelected());
            salvarEsteModulo.run();
        });

        JButton btnSalvar = new JButton("Salvar Anotações");
        btnSalvar.setFont(new Font("Arial", Font.BOLD, 12));
        btnSalvar.setPreferredSize(new Dimension(160, 36));
        btnSalvar.setFocusPainted(false);
        btnSalvar.addActionListener(e -> {
            salvarEsteModulo.run();
            JOptionPane.showMessageDialog(panel, "Progresso e anotações salvos com sucesso!");
        });

        JPanel topoEsquerda = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        topoEsquerda.setOpaque(false);
        topoEsquerda.add(tglStatus);
        topoEsquerda.add(btnSalvar);
        colunaEsquerda.add(topoEsquerda, BorderLayout.NORTH);

        JPanel quadro = new JPanel(new BorderLayout());
        quadro.setBackground(new Color(53, 79, 82));
        quadro.setBorder(BorderFactory.createLineBorder(new Color(210, 180, 140), 8));

        JScrollPane scrollAnotacoes = new JScrollPane(txtAnotacoes);
        scrollAnotacoes.setBorder(null);
        quadro.add(scrollAnotacoes, BorderLayout.CENTER);

        colunaEsquerda.add(quadro, BorderLayout.CENTER);
        conteudo.add(colunaEsquerda);

        JPanel colunaDireita = new JPanel(new GridBagLayout());
        colunaDireita.setOpaque(false);

        JPanel painelDireitoInterno = new JPanel();
        painelDireitoInterno.setLayout(new BoxLayout(painelDireitoInterno, BoxLayout.Y_AXIS));
        painelDireitoInterno.setOpaque(false);

        int imgWidth = 400;
        int imgHeight = aulas.size() > 1 ? 155 : 230;

        for (int i = 0; i < aulas.size(); i++) {
            Aula aula = aulas.get(i);

            painelDireitoInterno.add(criarBlocoImagemAula(imgWidth, imgHeight));
            painelDireitoInterno.add(Box.createVerticalStrut(10));

            JButton btnAssistir = new JButton("▶ " + aula.rotuloBotao);
            btnAssistir.setMaximumSize(new Dimension(imgWidth, 36));
            btnAssistir.setAlignmentX(Component.CENTER_ALIGNMENT);
            btnAssistir.setBackground(new Color(220, 20, 60));
            btnAssistir.setForeground(Color.WHITE);
            btnAssistir.setFont(new Font("Arial", Font.BOLD, 13));
            btnAssistir.setFocusPainted(false);
            btnAssistir.addActionListener(e -> {
                try {
                    Desktop.getDesktop().browse(new URI(aula.link));
                } catch (URISyntaxException | IOException ex) {
                    JOptionPane.showMessageDialog(panel, "Erro ao abrir o link: " + ex.getMessage());
                }
            });

            painelDireitoInterno.add(btnAssistir);

            if (i < aulas.size() - 1) {
                painelDireitoInterno.add(Box.createVerticalStrut(16));
            }
        }

        painelDireitoInterno.add(Box.createVerticalStrut(14));

        JButton btnVoltar = new JButton("<- Voltar ao Menu");
        btnVoltar.setMaximumSize(new Dimension(imgWidth, 36));
        btnVoltar.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnVoltar.setFont(new Font("Arial", Font.PLAIN, 13));
        btnVoltar.addActionListener(e -> {
            salvarEsteModulo.run();
            cardLayout.show(mainPanel, "MENU");
        });

        painelDireitoInterno.add(btnVoltar);

        JScrollPane scrollDireita = new JScrollPane(painelDireitoInterno);
        scrollDireita.setBorder(null);
        scrollDireita.setOpaque(false);
        scrollDireita.getViewport().setOpaque(false);

        colunaDireita.add(scrollDireita);
        conteudo.add(colunaDireita);

        panel.add(conteudo, BorderLayout.CENTER);

        return panel;
    }

    private static class BancoDados {

        private static final String CHAVE_STATUS = "status";
        private static final String CHAVE_ANOTACOES = "anotacoes";

        private final Preferences raizPreferencias;

        public static class ProgressoModulo {
            public final String status;
            public final String anotacoes;

            public ProgressoModulo(String status, String anotacoes) {
                this.status = status;
                this.anotacoes = anotacoes;
            }
        }

        public BancoDados() {
            this.raizPreferencias = Preferences.userNodeForPackage(BancoDados.class);
        }

        private Preferences noDoModulo(String chaveModulo) {
            return raizPreferencias.node("modulos/" + chaveModulo);
        }

        public ProgressoModulo buscarProgresso(String chaveModulo) {
            Preferences no = noDoModulo(chaveModulo);
            String status = no.get(CHAVE_STATUS, "FALTANDO");
            String anotacoes = no.get(CHAVE_ANOTACOES, "");
            return new ProgressoModulo(status, anotacoes);
        }

        public void salvarProgresso(String chaveModulo, String status, String anotacoes) {
            Preferences no = noDoModulo(chaveModulo);
            no.put(CHAVE_STATUS, status != null ? status : "FALTANDO");
            no.put(CHAVE_ANOTACOES, anotacoes != null ? anotacoes : "");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PlataformaEnem().setVisible(true));
    }
}