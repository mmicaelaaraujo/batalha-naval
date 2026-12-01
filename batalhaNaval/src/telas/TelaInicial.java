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

public class TelaInicial extends JFrame {

    // Cores gerais (Tema Natalino)
    Color azulFundo = PadraoNatalino.VERMELHO_FUNDO;
    Color azulTexto = PadraoNatalino.DOURADO_TEXTO;
    Color azulBotao = PadraoNatalino.VERDE_BOTAO;


    // Fontes gerais
    Font fonteTitulo = new Font("SansSerif", Font.BOLD, 48);
    Font fonteDescricao = new Font("SansSerif", Font.PLAIN, 24);
    Font fonteBotao = new Font("SansSerif", Font.PLAIN, 16);

    // Componentes
    JLabel lblTitulo = new JLabel("Batalha Naval");
    JLabel lblDescricao = new JLabel("<html><body style='width:650px; text-align:center'>"
            + "Encontre todas as embarcações antes que seus tiros acabem!</body></html>");
    JButton btnIniciar = new JButton("Iniciar");
    JButton btnSair = new JButton("Sair");

    public TelaInicial() {

        JPanel painel = new JPanel(new GridBagLayout());
        painel.setBackground(azulFundo);

        GridBagConstraints regras = new GridBagConstraints();
        regras.fill = GridBagConstraints.NONE;
        regras.insets = new Insets(10, 10, 10, 10);
        regras.gridx = 0;

        // Personalização dos componentes
        lblTitulo.setFont(fonteTitulo);
        lblTitulo.setForeground(azulTexto);

        lblDescricao.setFont(fonteDescricao);
        lblDescricao.setForeground(azulTexto);

        btnIniciar.setPreferredSize(new Dimension(150, 50));
        btnIniciar.setBackground(azulBotao);
        btnIniciar.setFont(fonteBotao);
        btnIniciar.setForeground(Color.WHITE);
        btnIniciar.setFocusPainted(false);
        btnIniciar.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));

        btnSair.setPreferredSize(new Dimension(150, 50));
        btnSair.setBackground(azulBotao);
        btnSair.setFont(fonteBotao);
        btnSair.setForeground(Color.WHITE);
        btnSair.setFocusPainted(false);
        btnSair.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));

        // Adição dos componentes
        regras.gridy = 0; painel.add(lblTitulo, regras);
        regras.gridy = 1; painel.add(lblDescricao, regras);
        regras.gridy = 2; painel.add(btnIniciar, regras);
        regras.gridy = 3; painel.add(btnSair, regras);

        // Ações dos botões
        btnIniciar.addActionListener(e -> {
            new TelaRegras();
            dispose();
        });

        btnSair.addActionListener(e -> System.exit(0));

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
}
