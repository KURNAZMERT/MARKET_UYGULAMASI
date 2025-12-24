package view.components;

import javax.swing.JLabel;
import javax.swing.Icon;

public class AnimatedLabel extends JLabel {
    private static final long serialVersionUID = 1L;

    public AnimatedLabel(Icon icon){
        super(icon);
        setSize(getPreferredSize());
        setOpaque(false);
    }
}
