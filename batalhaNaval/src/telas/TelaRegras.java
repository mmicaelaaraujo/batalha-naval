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

public class TelaRegras extends JFrame {

    Color azulFundo = PadraoNatalino.VERMELHO_FUNDO;
    Color azulTexto = PadraoNatalino.DOURADO_TEXTO;
    Color azulBotao = PadraoNatalino.VERDE_BOTAO;

    Font fonteTitulo = new Font("SansSerif", Font.BOLD, 38);
    Font fonteDescricao = new Font("SansSerif", Font.PLAIN, 16);
    Font fonteBotao = new Font("SansSerif", Font.PLAIN, 16);

    JLabel lblRegras = new JLabel("Regras do Jogo:");
    JLabel lblTopico1 = criarTopico("O objetivo do jogo é encontrar todas as embarcações antes que seus tiros acabem.");
    JLabel lblTopico2 = criarTopico("As embarcações estarão espalhadas pelo tabuleiro de forma aleatória, na horizontal.");
    JLabel lblTopico3 = criarTopico("Para atirar, clique no quadrado do tabuleiro que desejar.");
    JLabel lblTopico4 = criarTopico("Mas atenção: cada nível possui um limite de tiros, então, se você utilizar todos eles antes de encontrar todas as embarcações, você perderá.");
    JButton btnContinuar = new JButton("Continuar");

    public TelaRegras() {

        JPanel painel = new JPanel(new GridBagLayout());
        painel.setBackground(azulFundo);

        GridBagConstraints regras = new GridBagConstraints();
        regras.fill = GridBagConstraints.NONE;
        regras.insets = new Insets(10, 10, 10, 10);
        regras.gridx = 0;

        lblRegras.setFont(fonteTitulo);
        lblRegras.setForeground(azulTexto);

        btnContinuar.setPreferredSize(new Dimension(150, 50));
        btnContinuar.setBackground(azulBotao);
        btnContinuar.setFont(fonteBotao);
        btnContinuar.setForeground(Color.WHITE);
        btnContinuar.setFocusPainted(false);
        btnContinuar.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));

        regras.gridy = 0; painel.add(lblRegras, regras);
        regras.gridy = 1; painel.add(lblTopico1, regras);
        regras.gridy = 2; painel.add(lblTopico2, regras);
        regras.gridy = 3; painel.add(lblTopico3, regras);
        regras.gridy = 4; painel.add(lblTopico4, regras);
        regras.gridy = 5; painel.add(btnContinuar, regras);

        btnContinuar.addActionListener(e -> {
            new TelaEscolhaNivel();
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

    // HTML dentro da label para quebrar linha e organizar o texto
    private JLabel criarTopico(String texto) {
        JLabel lbl = new JLabel("<html><body style='width:650px; text-align:center'>"
                + texto + "</body></html>");
        lbl.setFont(fonteDescricao);
        lbl.setForeground(azulTexto);
        return lbl;
    }
}



 
 


