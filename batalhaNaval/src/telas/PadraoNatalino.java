package telas;

import java.awt.Color;
import java.awt.Font;

public class PadraoNatalino {
    // Paleta Natalina
    public static final Color VERMELHO_FUNDO = new Color(165, 28, 48);
    public static final Color VERDE_BOTAO    = new Color(22, 91, 51);
    public static final Color DOURADO_TEXTO  = new Color(255, 223, 128);
    public static final Color BRANCO_NEVE    = new Color(248, 249, 250);
    public static final Color AGUA_GELADA    = new Color(65, 135, 175);

    /** Fonte decorativa para titulos. */
    public static Font titulo(float tamanho) {
        return new Font(Font.SERIF, Font.BOLD | Font.ITALIC, Math.round(tamanho));
    }

    /** Fonte para textos e botoes. */
    public static Font texto(float tamanho) {
        return new Font(Font.SANS_SERIF, Font.BOLD, Math.round(tamanho));
    }

    // Novas cores de destaque
    public static final Color DOURADO_BORDA = new Color(218, 165, 32);
    public static final Color VERDE_HOVER   = new Color(34, 130, 74);

    // Estiliza qualquer botão no tema natalino com borda dourada e hover.
    public static void estilizarBotao(javax.swing.JButton botao, int largura, int altura) {
        botao.setPreferredSize(new java.awt.Dimension(largura, altura));
        botao.setBackground(VERDE_BOTAO);
        botao.setForeground(BRANCO_NEVE);
        botao.setFont(texto(16));
        botao.setFocusPainted(false);
        botao.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        botao.setBorder(javax.swing.BorderFactory.createCompoundBorder(
            javax.swing.BorderFactory.createLineBorder(DOURADO_BORDA, 3),
            javax.swing.BorderFactory.createLineBorder(BRANCO_NEVE, 1)
        ));

        botao.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                if (botao.isEnabled()) botao.setBackground(VERDE_HOVER);
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                if (botao.isEnabled()) botao.setBackground(VERDE_BOTAO);
            }
        });
    }

}

