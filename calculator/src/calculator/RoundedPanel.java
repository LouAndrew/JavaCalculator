/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calculator;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

/**
 *
 * @author louis
 */
public class RoundedPanel extends JPanel {
    private Color backgroundColor;
    private Color borderColor;
    private int   cornerRadius;
    private final int   borderThickness;

    // ── Presets matching your theme ────────────────────

    /** Dark card — for stat cards
     * @return  */
    public static RoundedPanel card() {
        return new RoundedPanel(
            new Color(0x1A2420),
            new Color(0x2A3A32),
            12, 1
        );
    }

    /** Sidebar background
     * @return  */
    public static RoundedPanel sidebar() {
        return new RoundedPanel(
            new Color(0x0A1410),
            new Color(0x1E2B24),
            0, 0
        );
    }

    /** Alert — danger (red)
     * @return  */
    public static RoundedPanel alertDanger() {
        return new RoundedPanel(
            new Color(0x2D1818),
            new Color(0x5C2A2A),
            8, 1
        );
    }

    /** Alert — warning (amber)
     * @return  */
    public static RoundedPanel alertWarning() {
        return new RoundedPanel(
            new Color(0x2D2000),
            new Color(0x5C4000),
            8, 1
        );
    }

    /** Alert — success (green)
     * @return  */
    public static RoundedPanel alertSuccess() {
        return new RoundedPanel(
            new Color(0x142A1E),
            new Color(0x224D33),
            8, 1
        );
    }

    /** Active nav item highlight
     * @return  */
    public static RoundedPanel navActive() {
        return new RoundedPanel(
            new Color(0x1F3D2A),
            new Color(0x2A7A4F),
            8, 0
        );
    }

    // ── Constructor ────────────────────────────────────
    public RoundedPanel(Color bg, Color border, int radius, int thickness) {
        this.backgroundColor  = bg;
        this.borderColor      = border;
        this.cornerRadius     = radius;
        this.borderThickness  = thickness;
        setOpaque(false);  // critical — lets us paint our own background
        setLayout(new BorderLayout());
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        int w = getWidth();
        int h = getHeight();

        // fill background
        g2.setColor(backgroundColor);
        g2.fillRoundRect(0, 0, w, h, cornerRadius, cornerRadius);

        // draw border
        if (borderThickness > 0 && borderColor != null) {
            g2.setColor(borderColor);
            g2.setStroke(new BasicStroke(borderThickness));
            g2.drawRoundRect(
                borderThickness / 2,
                borderThickness / 2,
                w - borderThickness,
                h - borderThickness,
                cornerRadius, cornerRadius
            );
        }

        g2.dispose();
    }

    // ── Setters for dynamic updates ────────────────────
    public void setBackgroundColor(Color c) {
        this.backgroundColor = c; repaint();
    }

    public void setBorderColor(Color c) {
        this.borderColor = c; repaint();
    }

    public void setCornerRadius(int r) {
        this.cornerRadius = r; repaint();
    }
}
