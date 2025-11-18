import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JPanel panel;
    private JTabbedPane tabbedPane1;
    private JList lstTaller;
    private JButton btnOdernarId;
    private JButton btnOrdenarPrecio;
    private JButton btnOrdenarCilida;
    private Taller miTaller = new Taller();
    public void llenarJlist(){
        DefaultListModel dlm = new DefaultListModel<>();
        for (Motocicleta m:miTaller.getTaller()){
            dlm.addElement(m);
        }
        lstTaller.setModel(dlm);
    }
    public Ventana() {
        llenarJlist();
        btnOdernarId.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               miTaller.ordenarId();
               llenarJlist();
            }
        });
        btnOrdenarCilida.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                miTaller.ordenarCilindraje();
                llenarJlist();
            }
        });
        btnOrdenarPrecio.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                miTaller.ordenarPrecio();
                llenarJlist();
            }
        });
    }


    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
