package es.studium.PracticaT12025;

import java.awt.Desktop;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class MisFicheros extends JFrame {
	// ATRIBUTOS
    private static final long serialVersionUID = 1L;
    private JTextField textField; 
    private JTextArea textArea; 
    private JScrollPane scrollTextArea; 

    public static void main(String[] args) {
        
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    MisFicheros frame = new MisFicheros(); 
                    frame.setTitle("Mis ficheros"); 
                    frame.setVisible(true); 
                } catch (Exception e) {
                    e.printStackTrace(); 
                }
            }
        });
    }
    
    //VENTANA

    public MisFicheros() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        setBounds(100, 100, 500, 400); 
        getContentPane().setLayout(null); 

        textField = new JTextField(); 
        textField.setBounds(10, 10, 300, 25); 
        getContentPane().add(textField); 
        textField.setColumns(10); 

        JButton btnBuscar = new JButton("Buscar"); 
        btnBuscar.setBounds(320, 10, 150, 25); 
        btnBuscar.addActionListener(new ActionListener() { // Añade un escuchador de acción al botón "Buscar"
            public void actionPerformed(ActionEvent e) {
            	//Uso .trim() para eliminar espacios a la hora de buscar arhivos
                if (textField.getText().trim().isEmpty()) {
                    textArea.setText("Por favor, introduzca una extensión de archivo para buscar."); // Mostrar mensaje de advertencia en el textArea
                } else {
                    textArea.setText(""); // Limpiar el área de texto si hay una extensión proporcionada
                    buscarArchivos(textField.getText().trim()); // Llamar al método buscarArchivos con la extensión ingresada
                }
            }
        });

        getContentPane().add(btnBuscar); // Añade el botón a la ventana

        textArea = new JTextArea(); // Crea el área de texto
        scrollTextArea = new JScrollPane(textArea); 
        scrollTextArea.setBounds(10, 50, 460, 300); // Dimensiones del contenedor
        getContentPane().add(scrollTextArea); 
        
        textArea.addMouseListener(new MouseAdapter() { // Añadir un escuchador de ratón al área de texto
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) { // Comprobar si se hizo doble clic
                    try {
                        int start = textArea.getLineStartOffset(textArea.getLineOfOffset(textArea.getCaretPosition())); // Obtener el inicio de la línea seleccionada
                        int end = textArea.getLineEndOffset(textArea.getLineOfOffset(textArea.getCaretPosition())); // Obtener el final de la línea seleccionada
                        textArea.setSelectionStart(start); // Seleccionar desde el inicio de la línea
                        textArea.setSelectionEnd(end); // Seleccionar hasta el final de la línea
                        ejecutarArchivo(textArea.getSelectedText().trim()); // Ejecutar el archivo seleccionado
                    } catch (Exception ex) {
                        ex.printStackTrace(); 
                    }
                }
            }
        });
    }
    
    //METODOS

    private void buscarArchivos(String extension) {
        File[] roots = File.listRoots(); // Obtiene todas las unidades de disco disponibles
        textArea.setText(""); // Limpia el área de texto
        for (File root : roots) {
            buscarEnDirectorio(root, extension); // Busca archivos en cada unidad de disco
        }
    }

    private void buscarEnDirectorio(File directory, String extension) {
        File[] files = directory.listFiles(); // Obtiene los archivos en el directorio actual
        if (files != null) {
            for (File file : files) {
                if (file.isDirectory()) {
                    buscarEnDirectorio(file, extension); // Buscar archivos en subdirectorios recursivamente
                } else {
                    if (file.getName().endsWith(extension)) {
                        textArea.append(file.getAbsolutePath() + "\n"); // Añadir la ruta del archivo al área de texto
                  
                        
                    }
                }
            }
        }
    }

    private void ejecutarArchivo(String ruta) {
        try {
            if (ruta != null && ruta.endsWith(".exe")) { // Verificar si el archivo tiene extensión .exe
                File archivo = new File(ruta); // Crear un objeto File con la ruta
                if (archivo.exists()) {
                    Desktop.getDesktop().open(archivo); // Abrir el archivo
                } else {
                    JOptionPane.showMessageDialog(this, "Archivo no encontrado.", "Error", JOptionPane.ERROR_MESSAGE); // Mostrar mensaje de error si el archivo no existe
                }
            } else {
                JOptionPane.showMessageDialog(this, "Solo se pueden ejecutar archivos .exe.", "Información", JOptionPane.INFORMATION_MESSAGE); // Mostrar mensaje informativo si no es un archivo .exe
            }
        } catch (Exception e) {
            e.printStackTrace(); // Manejar cualquier excepción que ocurra
        }
    }
}
