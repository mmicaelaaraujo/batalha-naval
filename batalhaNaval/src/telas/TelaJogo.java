package telas;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;
import javax.swing.*;
import logica.Partida;
import logica.ResultadoTiro;

public class TelaJogo extends JFrame {

    // Cores gerais (Tema Natalino)
    Color azulFundo = PadraoNatalino.VERMELHO_FUNDO;
    Color azulTexto = PadraoNatalino.DOURADO_TEXTO;
    Color azulBotao = PadraoNatalino.VERDE_BOTAO;
    Color azulAgua = PadraoNatalino.AGUA_GELADA;

    // Fontes
    Font fonteTitulo = PadraoNatalino.titulo(32);
    Font fonteTexto = PadraoNatalino.texto(18);
    Font fonteBotao = PadraoNatalino.texto(16);

    // Componentes
    JLabel lblTitulo = new JLabel("Batalha Naval");
    JLabel lblTiros = new JLabel();
    JLabel lblMensagem = new JLabel(" ");
    JButton[][] botoes;

    Partida partida;
    int tamanho;
    int nivel;
    ImageIcon iconeTiro;
    Map<String, ImageIcon[]> iconesNavios = new HashMap<>();

    // Construtor

    public TelaJogo() {
        this(1);
    }

    public TelaJogo(int nivel) {

        this.nivel = nivel;
        partida = new Partida(nivel);
        tamanho = partida.getTabuleiro().getTamanho();

        // Mede a área útil da tela (já descontando a barra de tarefas)
        java.awt.Rectangle area = java.awt.GraphicsEnvironment
                .getLocalGraphicsEnvironment().getMaximumWindowBounds();

        int alturaDisponivel = area.height - 250;
        int larguraDisponivel = area.width - 100;

        // Tamanho de cada casa, entre 30 e 80 px
        int lado = Math.min(alturaDisponivel, larguraDisponivel) / tamanho - 4;
        lado = Math.max(30, Math.min(lado, 80));

        int ladoIcone = lado - 10;

        // Carrega as imagens já no tamanho certo
        iconeTiro = carregarIcone("/imagens/tiro.png", ladoIcone);

        String[] nomes = { "Submarino", "Destroier", "Cruzador", "Encouraçado", "Porta-aviões" };
        String[] arquivos = { "submarino", "destroier", "cruzador", "encouracado", "porta-avioes" };

        for (int i = 0; i < nomes.length; i++) {
            iconesNavios.put(nomes[i], cortarImagem("/imagens/" + arquivos[i] + ".png", i + 1, ladoIcone));
        }

        // Criação da matriz de botões
        botoes = new JButton[tamanho][tamanho];

        // Painel principal

        JPanel painel = new JPanel(new GridBagLayout());
        painel.setBackground(azulFundo);

        GridBagConstraints regras = new GridBagConstraints();

        regras.insets = new Insets(8, 8, 8, 8);
        regras.gridx = 0;
        regras.fill = GridBagConstraints.NONE;

        // Título

        lblTitulo.setFont(fonteTitulo);
        lblTitulo.setForeground(azulTexto);

        regras.gridy = 0;
        painel.add(lblTitulo, regras);

        // Quantidade de tiros

        lblTiros.setFont(fonteTexto);
        lblTiros.setForeground(azulTexto);

        atualizarTiros();

        regras.gridy = 1;
        painel.add(lblTiros, regras);

        // Mensagem do jogo

        lblMensagem.setFont(PadraoNatalino.texto(16));
        lblMensagem.setForeground(azulTexto);

        regras.gridy = 2;
        painel.add(lblMensagem, regras);

        // Criando o tabuleiro

        JPanel tabuleiro = new JPanel(
                new GridLayout(tamanho, tamanho, 4, 4));

        tabuleiro.setBackground(azulFundo);
        tabuleiro.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(PadraoNatalino.DOURADO_BORDA, 4),
                BorderFactory.createEmptyBorder(6, 6, 6, 6)));

        for (int linha = 0; linha < tamanho; linha++) {

            for (int coluna = 0; coluna < tamanho; coluna++) {

                final int l = linha;
                final int c = coluna;

                JButton botao = new JButton();

                botao.setPreferredSize(new Dimension(lado, lado));
                botao.setMinimumSize(new Dimension(lado, lado));
                botao.setBackground(azulAgua);
                botao.setForeground(Color.WHITE);
                botao.setFont(fonteBotao);
                botao.setFocusPainted(false);

                botao.setBorder(
                        BorderFactory.createLineBorder(Color.WHITE, 2));

                // Ação de cada casa do tabuleiro

                botao.addActionListener(new ActionListener() {

                    @Override
                    public void actionPerformed(ActionEvent e) {

                        realizarJogada(l, c);

                    }

                });

                botoes[linha][coluna] = botao;
                tabuleiro.add(botao);

            }
        }

        regras.gridy = 3;
        painel.add(tabuleiro, regras);

        // Botão para sair

        JButton btnSair = new JButton("Sair");

        btnSair.setPreferredSize(new Dimension(130, 45));
        btnSair.setBackground(azulBotao);
        btnSair.setForeground(Color.WHITE);
        btnSair.setFont(fonteBotao);
        btnSair.setFocusPainted(false);

        regras.gridy = 4;
        painel.add(btnSair, regras);

        btnSair.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                new TelaInicial();
                dispose();

            }

        });

        // Configurações da janela

        setTitle("Batalha Naval");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().add(painel);

        pack(); // auxilia na adaptação da janela de acordo com a tela do computador
        setLocationRelativeTo(null);

        setVisible(true);

    }

    // Método para realizar os tiros

    public void realizarJogada(int linha, int coluna) {

        ResultadoTiro resultado = partida.atirar(linha, coluna);

        if (resultado == ResultadoTiro.REPETIDA) {
            return;
        }

        JButton botao = botoes[linha][coluna];
        botao.setEnabled(false);

        if (resultado == ResultadoTiro.AGUA) {

            // Tiro na água: mostra o tiro.png sobre o fundo azul
            botao.setIcon(iconeTiro);
            botao.setDisabledIcon(iconeTiro);
            botao.setBackground(azulAgua);
            lblMensagem.setText("Tiro na água!");
        } else {
            // Acertou um navio: descobre o nome e qual pedaço é
            String nome = partida.getTabuleiro().getEmbarcacaoEm(linha, coluna).getNome();
            int parte = partida.getTabuleiro().getParteEm(linha, coluna);

            // Busca a lista de pedaços desse navio
            ImageIcon[] pedacos = iconesNavios.get(nome);

            if (pedacos != null && parte < pedacos.length && pedacos[parte] != null) {
                botao.setIcon(pedacos[parte]);
                botao.setDisabledIcon(pedacos[parte]);
            } else {
                botao.setText("X");
                System.out.println("Sem imagem para: " + nome + ", parte " + parte);
            }

            if (resultado == ResultadoTiro.AFUNDOU) {
                lblMensagem.setText("Você afundou o " + nome + "!");
            } else {
                lblMensagem.setText("Acertou um " + nome + "!");
            }
        }

        atualizarTiros();

        if (partida.getEstado() == Partida.Estado.VITORIA) {

            mostrarFimDeJogo("Parabéns! Você encontrou todas as embarcações!", "Vitória");

        } else if (partida.getEstado() == Partida.Estado.DERROTA) {

            mostrarFimDeJogo("Seus tiros acabaram! Você perdeu!", "Fim de jogo");
        }
    }

    // Mostra a mensagem de fim de jogo com os botões de nova partida
    private void mostrarFimDeJogo(String mensagem, String titulo) {

        bloquearTabuleiro();

        Object[] opcoes = { "Jogar novamente", "Escolher nível", "Sair" };

        int escolha = JOptionPane.showOptionDialog(
                this,
                mensagem,
                titulo,
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                opcoes,
                opcoes[0]);

        if (escolha == 0) {
            new TelaJogo(nivel); // mesmo nível, tabuleiro novo
            dispose();
        } else if (escolha == 1) {
            new TelaEscolhaNivel();
            dispose();
        } else if (escolha == 2) {
            System.exit(0);
        }
        // se fechar pelo X, escolha vale -1 e nada acontece: o tabuleiro fica bloqueado
    }

    // Atualiza a quantidade de tiros

    public void atualizarTiros() {

        lblTiros.setText(
                "Tiros restantes: " + partida.getTirosRestantes());

    }

    // Desativa os botões quando o jogo termina

    public void bloquearTabuleiro() {

        for (int linha = 0; linha < tamanho; linha++) {

            for (int coluna = 0; coluna < tamanho; coluna++) {

                botoes[linha][coluna].setEnabled(false);

            }

        }

    }

    // Carrega uma imagem da pasta imagens e ajusta para o tamanho do botão
    private ImageIcon carregarIcone(String caminho, int lado) {

        java.net.URL url = getClass().getResource(caminho);

        if (url == null) {
            System.out.println("Imagem não encontrada: " + caminho);
            return null;
        }

        try {
            return redimensionar(ImageIO.read(url), lado, lado);
        } catch (IOException e) {
            System.out.println("Erro ao ler: " + caminho);
            return null;
        }
    }

    // Redimensiona de forma rápida e síncrona
    private ImageIcon redimensionar(BufferedImage origem, int largura, int altura) {

        BufferedImage destino = new BufferedImage(largura, altura, BufferedImage.TYPE_INT_ARGB);
        java.awt.Graphics2D g = destino.createGraphics();

        g.setRenderingHint(java.awt.RenderingHints.KEY_INTERPOLATION,
                java.awt.RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g.drawImage(origem, 0, 0, largura, altura, null);
        g.dispose();

        return new ImageIcon(destino);
    }

    // Corta uma imagem horizontal em 'partes' pedaços iguais
    private ImageIcon[] cortarImagem(String caminho, int partes, int lado) {

        ImageIcon[] pedacos = new ImageIcon[partes];
        java.net.URL url = getClass().getResource(caminho);

        if (url == null) {
            System.out.println("Imagem não encontrada: " + caminho);
            return pedacos;
        }

        try {
            BufferedImage imagem = ImageIO.read(url);
            int largura = imagem.getWidth() / partes;

            for (int i = 0; i < partes; i++) {
                BufferedImage pedaco = imagem.getSubimage(i * largura, 0, largura, imagem.getHeight());
                pedacos[i] = redimensionar(pedaco, lado, lado);
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler: " + caminho);
        }

        return pedacos;
    }

}
