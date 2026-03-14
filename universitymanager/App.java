import model.Model.*;
import service.Service;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        if (args.length > 0 && args[0].equalsIgnoreCase("console")) {
            runConsole();
        } else {
            SwingUtilities.invokeLater(UI::new);
        }
    }

    /* ==============================
       MODO CONSOLA
       ============================== */

    private static void runConsole() {

        Scanner scanner = new Scanner(System.in);
        Service service = new Service();

        Student student = new Student(
                "Miguel Angel",
                null,
                "Valles",
                "Olivares",
                37,
                "Masculino",
                "Mexicano",
                "MTY",
                "528140473087",
                "528131112746"
        );

        service.registerStudent(student);

        System.out.print("Ingrese el número de tetramestre (1-9): ");
        int semesterNumber = scanner.nextInt();

        Semester semester = new Semester(semesterNumber);

        service.addSemester(semester);
        service.enrollStudentInSemester(semester, student);

        List<Subject> subjects = service.getSubjectsBySemester(semesterNumber);

        System.out.println("\nMaterias disponibles:");

        for (int i = 0; i < subjects.size(); i++) {
            System.out.println((i + 1) + ". " + subjects.get(i).getName());
        }

        System.out.print("Seleccione una materia: ");
        int subjectChoice = scanner.nextInt();

        Subject selectedSubject = subjects.get(subjectChoice - 1);

        double projects = readGrade(scanner, "Proyectos: ");
        double homework = readGrade(scanner, "Tareas: ");
        double activities = readGrade(scanner, "Actividades: ");
        double partial1 = readGrade(scanner, "Examen Parcial 1: ");
        double partial2 = readGrade(scanner, "Examen Parcial 2: ");
        double finalExam = readGrade(scanner, "Examen Final: ");

        Evaluation evaluation = new Evaluation(
                projects,
                homework,
                activities,
                partial1,
                partial2,
                finalExam
        );

        service.registerEvaluation(student, selectedSubject, semester, evaluation);

        service.addAcademicRecord(
                new AcademicRecord(student, selectedSubject, semester, evaluation)
        );

        double average = service.calculateStudentAverage(student);

        System.out.println("\n===== RESULTADO =====");
        System.out.println("Alumno: " + student.getFullName());
        System.out.println("Materia: " + selectedSubject.getName());
        System.out.printf("Promedio general: %.2f%n", average);

        scanner.close();
    }

    private static double readGrade(Scanner scanner, String message) {

        while (true) {

            System.out.print(message);

            if (scanner.hasNextDouble()) {

                double value = scanner.nextDouble();

                if (value >= 0 && value <= 100) {
                    return value;
                }

                System.out.println("La calificación debe estar entre 0 y 100.");

            } else {

                System.out.println("Entrada inválida.");
                scanner.next();
            }
        }
    }

    /* ==============================
       INTERFAZ GRAFICA
       ============================== */

    static class UI extends JFrame {

        private Service service;
        private Student student;

        private JComboBox<Integer> semesterBox;
        private JComboBox<String> subjectBox;

        private JTextField projectsField;
        private JTextField homeworkField;
        private JTextField activitiesField;
        private JTextField partial1Field;
        private JTextField partial2Field;
        private JTextField finalField;

        private JLabel resultLabel;

        public UI() {

            service = new Service();

            student = new Student(
                    "Miguel Angel",
                    null,
                    "Valles",
                    "Olivares",
                    37,
                    "Masculino",
                    "Mexicano",
                    "MTY",
                    "528140473087",
                    "528131112746"
            );

            service.registerStudent(student);

            configureWindow();
            buildInterface();

            setVisible(true);
        }

        private void configureWindow() {

            setTitle("Sistema de Gestión Universitaria");
            setSize(900, 550);
            setLocationRelativeTo(null);
            setDefaultCloseOperation(EXIT_ON_CLOSE);
        }

        private void buildInterface() {

            setLayout(new BorderLayout(15,15));

            JPanel leftPanel = new JPanel(new GridBagLayout());
            leftPanel.setBorder(new EmptyBorder(20,20,20,20));

            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(6,6,6,6);
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.weightx = 1;

            semesterBox = new JComboBox<>();

            for(int i=1;i<=9;i++){
                semesterBox.addItem(i);
            }

            semesterBox.addActionListener(this::loadSubjects);

            subjectBox = new JComboBox<>();

            projectsField = new JTextField();
            homeworkField = new JTextField();
            activitiesField = new JTextField();
            partial1Field = new JTextField();
            partial2Field = new JTextField();
            finalField = new JTextField();

            int y=0;

            addRow(leftPanel,gbc,y++,"Tetramestre:",semesterBox);
            addRow(leftPanel,gbc,y++,"Materia:",subjectBox);

            addRow(leftPanel,gbc,y++,"Proyectos:",projectsField);
            addRow(leftPanel,gbc,y++,"Tareas:",homeworkField);
            addRow(leftPanel,gbc,y++,"Actividades:",activitiesField);
            addRow(leftPanel,gbc,y++,"Parcial 1:",partial1Field);
            addRow(leftPanel,gbc,y++,"Parcial 2:",partial2Field);
            addRow(leftPanel,gbc,y++,"Final:",finalField);

            JButton calculate = new JButton("Calcular Promedio");
            calculate.addActionListener(this::calculateGrade);

            gbc.gridx=0;
            gbc.gridy=y;
            gbc.gridwidth=2;

            leftPanel.add(calculate,gbc);

            y++;

            resultLabel = new JLabel("Promedio:");
            resultLabel.setFont(new Font("Segoe UI",Font.BOLD,16));

            gbc.gridy=y;

            leftPanel.add(resultLabel,gbc);

            add(leftPanel,BorderLayout.CENTER);

            JPanel rightPanel = new JPanel();
            rightPanel.setLayout(new BoxLayout(rightPanel,BoxLayout.Y_AXIS));
            rightPanel.setBorder(new CompoundBorder(
                    new TitledBorder("Datos del Alumno"),
                    new EmptyBorder(15,15,15,15)
            ));

            rightPanel.add(createStudentLabel("Nombre: " + student.getFullName()));
            rightPanel.add(createStudentLabel("Edad: " + student.getAge()));
            rightPanel.add(createStudentLabel("Género: " + student.getGender()));
            rightPanel.add(createStudentLabel("Nacionalidad: " + student.getNationality()));
            rightPanel.add(createStudentLabel("Dirección: " + student.getAddress()));
            rightPanel.add(createStudentLabel("Teléfono Casa: " + student.getHomePhone()));
            rightPanel.add(createStudentLabel("Celular: " + student.getMobilePhone()));

            add(rightPanel,BorderLayout.EAST);

            loadSubjects(null);
        }

        private void addRow(JPanel panel,GridBagConstraints gbc,int y,String label,JComponent field){

            gbc.gridx=0;
            gbc.gridy=y;
            gbc.gridwidth=1;

            panel.add(new JLabel(label),gbc);

            gbc.gridx=1;

            panel.add(field,gbc);
        }

        private JLabel createStudentLabel(String text){

            JLabel label = new JLabel(text);
            label.setFont(new Font("Segoe UI",Font.PLAIN,13));
            label.setBorder(new EmptyBorder(5,0,5,0));

            return label;
        }

        private void loadSubjects(ActionEvent e){

            subjectBox.removeAllItems();

            int semesterNumber = (int) semesterBox.getSelectedItem();

            List<Subject> subjects = service.getSubjectsBySemester(semesterNumber);

            for(Subject s:subjects){
                subjectBox.addItem(s.getName());
            }
        }

        private void calculateGrade(ActionEvent e){

            try{

                int semesterNumber = (int) semesterBox.getSelectedItem();

                Semester semester = new Semester(semesterNumber);

                service.addSemester(semester);
                service.enrollStudentInSemester(semester,student);

                String subjectName = (String) subjectBox.getSelectedItem();

                Subject selectedSubject=null;

                for(Subject s:service.getSubjectsBySemester(semesterNumber)){

                    if(s.getName().equals(subjectName)){
                        selectedSubject=s;
                        break;
                    }
                }

                double projects = Double.parseDouble(projectsField.getText());
                double homework = Double.parseDouble(homeworkField.getText());
                double activities = Double.parseDouble(activitiesField.getText());
                double partial1 = Double.parseDouble(partial1Field.getText());
                double partial2 = Double.parseDouble(partial2Field.getText());
                double finalExam = Double.parseDouble(finalField.getText());

                Evaluation evaluation = new Evaluation(
                        projects,homework,activities,partial1,partial2,finalExam
                );

                service.registerEvaluation(student,selectedSubject,semester,evaluation);

                service.addAcademicRecord(
                        new AcademicRecord(student,selectedSubject,semester,evaluation)
                );

                double avg = service.calculateStudentAverage(student);

                resultLabel.setText(String.format("Promedio: %.2f",avg));

            }catch(Exception ex){

                JOptionPane.showMessageDialog(this,
                        "Datos inválidos",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
