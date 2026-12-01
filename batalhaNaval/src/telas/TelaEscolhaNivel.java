package telas;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Rectangle;
import javax.swing.*;

public class TelaEscolhaNivel extends JFrame {

    // Cores gerais (Tema Natalino)
    Color azulFundo = PadraoNatalino.VERMELHO_FUNDO;
    Color azulTexto = PadraoNatalino.DOURADO_TEXTO;
    Color azulBotao = PadraoNatalino.VERDE_BOTAO;

    // Fontes gerais
    Font fonteTitulo = new Font("SansSerif", Font.BOLD, 48);
    Font fonteBotao = new Font("SansSerif", Font.PLAIN, 16);
    Font fonteTexto = new Font("SansSerif", Font.PLAIN, 32);

    // Componentes
    JLabel lblTitulo = new JLabel("Batalha Naval");
    JLabel lblEscolha = new JLabel("Escolha um nível: ");
    JButton btnFacil = new JButton("Fácil");
    JButton btnIntermediario = new JButton("Intermediário");
    JButton btnDificil = new JButton("Difícil");
    JButton btnVoltar = new JButton("Voltar");

    public TelaEscolhaNivel() {

        JPanel painel = new JPanel(new GridBagLayout());
        painel.setBackground(azulFundo);

        GridBagConstraints regras = new GridBagConstraints();
        regras.fill = GridBagConstraints.NONE;
        regras.insets = new Insets(10, 10, 10, 10);
        regras.gridx = 0;

        // Personalização dos componentes
        lblTitulo.setFont(fonteTitulo);
        lblTitulo.setForeground(azulTexto);
        lblEscolha.setFont(fonteTexto);
        lblEscolha.setForeground(azulTexto);

        estilizarBotao(btnFacil);
        estilizarBotao(btnIntermediario);
        estilizarBotao(btnDificil);
        estilizarBotao(btnVoltar);

        // Adição dos componentes
        regras.gridy = 0; painel.add(lblTitulo, regras);
        regras.gridy = 1; painel.add(lblEscolha, regras);
        regras.gridy = 2; painel.add(btnFacil, regras);
        regras.gridy = 3; painel.add(btnIntermediario, regras);
        regras.gridy = 4; painel.add(btnDificil, regras);
        regras.gridy = 5; painel.add(btnVoltar, regras);

        // Ações dos botões
        btnFacil.addActionListener(e -> {
            new TelaJogo(1);
            dispose();
        });
        btnIntermediario.addActionListener(e -> {
            new TelaJogo(2);
            dispose();
        });
        btnDificil.addActionListener(e -> {
            new TelaJogo(3);
            dispose();
        });
        btnVoltar.addActionListener(e -> {
            new TelaRegras();
            dispose();
        });

        // Configurações da janela (limitadas ao tamanho da tela)
        Rectangle area = GraphicsEnvironment
            .getLocalGraphicsEnvironment().getMaximumWindowBounds();

        setTitle("Batalha Naval");
        setSize(Math.min(900, area.width), Math.min(1000, area.height));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().add(painel);
        setVisible(true);
    }

    // Aplica o mesmo estilo a todos os botões da tela
    private void estilizarBotao(JButton botao) {
        botao.setPreferredSize(new Dimension(150, 50));
        botao.setBackground(azulBotao);
        botao.setFont(fonteBotao);
        botao.setForeground(Color.WHITE);
        botao.setFocusPainted(false);
        botao.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));
    }
}
