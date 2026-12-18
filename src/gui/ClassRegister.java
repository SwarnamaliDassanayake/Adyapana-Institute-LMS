/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;

import java.util.HashMap;
import model.MySQL;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import model.Subjects;
import model.Teachers;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author DELL
 */
public class ClassRegister extends javax.swing.JFrame {

    private static HashMap<String, Subjects> subjectMap = new HashMap<>();
    private static HashMap<String, Teachers> teacherMap = new HashMap<>();

    /**
     * Creates new form ClassRegister
     */
    public ClassRegister() {
        initComponents();
        loadSubjectId();
        loadTeachers();
        loadSubjects();
        loadTeacherId();
        loadClasses();
    }

    private void loadSearchSubjects() {
        try {
            ResultSet resultset = MySQL.execute("SELECT * FROM `subject`");

            Vector<String> vectorSearchSubject = new Vector<>();
            vectorSearchSubject.add("Select");

            while (resultset.next()) {
                vectorSearchSubject.add(resultset.getString("sub_name"));

                Subjects searchSubject = new Subjects();
                searchSubject.setId(resultset.getInt("subno"));
                searchSubject.setName(resultset.getString("sub_name"));

                subjectMap.put(resultset.getString("sub_name"), searchSubject);
            }

            DefaultComboBoxModel model = new DefaultComboBoxModel<>(vectorSearchSubject);
            jComboBoxSearchSubject.setModel(model);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadClasses() {
        try {
            //search user table from database
            ResultSet resultSet = MySQL.execute("SELECT * FROM `class`"
                    + "INNER JOIN `subject` ON `class`.`subject_subno`=`subject`.`subno`" //subject 
                    + "INNER JOIN `teacher` ON `class`.`teacher_tno`=`teacher`.`tno` "//teacher 
                    + "ORDER BY `cno` ASC");

            //load data to table
            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
            model.setRowCount(0);

            //get data to table
            while (resultSet.next()) {
                Vector<String> vector1 = new Vector();

                vector1.add(resultSet.getString("cno"));
                vector1.add(resultSet.getString("subno"));
                vector1.add(resultSet.getString("sub_name"));
                vector1.add(resultSet.getString("teacher_tno"));
                vector1.add(resultSet.getString("date"));
                vector1.add(resultSet.getString("time_from"));
                vector1.add(resultSet.getString("time_to"));

                model.addRow(vector1);
                jTable1.setModel(model);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //select subject id in form
    private void loadSubjectId() {
        try {
            ResultSet resultset = MySQL.execute("SELECT * FROM `subject`");

            Vector<String> vectorSubjectId = new Vector<>();
            vectorSubjectId.add("Select");

            while (resultset.next()) {
                vectorSubjectId.add(resultset.getString("subno"));

                Subjects subject = new Subjects();
                subject.setId(resultset.getInt("subno"));
                subject.setName(resultset.getString("sub_name"));
                subjectMap.put(resultset.getString("subno"), subject);
            }

            DefaultComboBoxModel model = new DefaultComboBoxModel<>(vectorSubjectId);
            jComboBoxSubjectId.setModel(model);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //select teacher id in form
    private void loadTeachers() {
        try {
            ResultSet resultset = MySQL.execute("SELECT * FROM `teacher`");

            Vector<String> vectorTeacher = new Vector<>();
            vectorTeacher.add("Select");

            while (resultset.next()) {
                vectorTeacher.add(resultset.getString("tno"));
                Teachers teacher = new Teachers();

                teacher.setId(resultset.getInt("tno"));
                teacher.setName1(resultset.getString("first_name"));
                teacher.setName2(resultset.getString("last_name"));
                teacherMap.put(resultset.getString("tno"), teacher);
            }

            DefaultComboBoxModel model = new DefaultComboBoxModel<>(vectorTeacher);
            jComboBoxTeacherId.setModel(model);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //select subject in form report
    private void loadSubjects() {
        try {
            ResultSet resultset = MySQL.execute("SELECT * FROM `subject`");

            Vector<String> vectorSubject = new Vector<>();
            vectorSubject.add("Select");

            while (resultset.next()) {
                vectorSubject.add(resultset.getString("sub_name"));
                Subjects subject = new Subjects();

                subject.setId(resultset.getInt("subno"));
                subject.setName(resultset.getString("sub_name"));
                subjectMap.put(resultset.getString("sub_name"), subject);
            }

            DefaultComboBoxModel model = new DefaultComboBoxModel<>(vectorSubject);
            jComboBoxSearchSubject.setModel(model);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //select teacherId in form report
    private void loadTeacherId() {
        try {
            ResultSet resultset = MySQL.execute("SELECT * FROM `teacher`");

            Vector<String> vectorSearchTeacher = new Vector<>();
            vectorSearchTeacher.add("Select");

            while (resultset.next()) {
                vectorSearchTeacher.add(resultset.getString("tno"));

                Teachers searchTeacher = new Teachers();
                searchTeacher.setId(resultset.getInt("tno"));
                searchTeacher.setName1(resultset.getString("first_name"));
                searchTeacher.setName2(resultset.getString("last_name"));
                teacherMap.put(resultset.getString("tno"), searchTeacher);
            }

            DefaultComboBoxModel model = new DefaultComboBoxModel<>(vectorSearchTeacher);
            jComboBoxSearchTeacher.setModel(model);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void resetForm() {
        jComboBoxSubjectId.setSelectedItem("Select");
        jComboBoxTeacherId.setSelectedItem("Select");
        jLabelTeacherName1.setText(" ");
        jLabelTeacherName2.setText(" ");
        jDatePickerDate.setDate(null);
        jTextFieldTimeStrat.setText("00:00:00");
        jTextFieldTimeEnd.setText("00:00:00");
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jCalendar1 = new com.toedter.calendar.JCalendar();
        timeStart = new cambodia.raven.Time();
        timeEnd = new cambodia.raven.Time();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jButtonBack = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jComboBoxSubjectId = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jComboBoxTeacherId = new javax.swing.JComboBox<>();
        jLabelTeacherName2 = new javax.swing.JLabel();
        jLabelTeacherName1 = new javax.swing.JLabel();
        jButtonUpdate1 = new javax.swing.JButton();
        jButtonDelete1 = new javax.swing.JButton();
        jButtonInsert = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jDatePickerDate = new com.toedter.calendar.JDateChooser();
        jLabel10 = new javax.swing.JLabel();
        jTextFieldTimeStrat = new javax.swing.JTextField();
        jToggleButtonTimeStart = new javax.swing.JToggleButton();
        jTextFieldTimeEnd = new javax.swing.JTextField();
        jToggleButtonTimeEnd = new javax.swing.JToggleButton();
        jLabelSubject = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButtonClearSearch = new javax.swing.JButton();
        jComboBoxSearchSubject = new javax.swing.JComboBox<>();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jComboBoxSearchTeacher = new javax.swing.JComboBox<>();
        jLabel15 = new javax.swing.JLabel();

        timeStart.setTextRefernce(jTextFieldTimeStrat);

        timeEnd.setTextRefernce(jTextFieldTimeEnd);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Cooper Black", 0, 30)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 153, 153));
        jLabel1.setText("Adyapana Institute");

        jButtonBack.setBackground(javax.swing.UIManager.getDefaults().getColor("window"));
        jButtonBack.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Back.png"))); // NOI18N
        jButtonBack.setToolTipText("Go Back");
        jButtonBack.setBorder(null);
        jButtonBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonBackActionPerformed(evt);
            }
        });

        jPanel2.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 0, 1, new java.awt.Color(153, 0, 0)));

        jLabel6.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel6.setText("Subject:");

        jLabel13.setFont(new java.awt.Font("Bahnschrift", 0, 15)); // NOI18N
        jLabel13.setText("Select Subject Id");

        jComboBoxSubjectId.setFont(new java.awt.Font("Bahnschrift", 0, 13)); // NOI18N
        jComboBoxSubjectId.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBoxSubjectId.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jComboBoxSubjectId.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jComboBoxSubjectIdItemStateChanged(evt);
            }
        });
        jComboBoxSubjectId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBoxSubjectIdActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel7.setText("Name:");

        jLabel14.setFont(new java.awt.Font("Bahnschrift", 0, 15)); // NOI18N
        jLabel14.setText("Select Teacher Id");

        jComboBoxTeacherId.setFont(new java.awt.Font("Bahnschrift", 0, 13)); // NOI18N
        jComboBoxTeacherId.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBoxTeacherId.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jComboBoxTeacherId.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jComboBoxTeacherIdItemStateChanged(evt);
            }
        });

        jLabelTeacherName2.setFont(new java.awt.Font("Book Antiqua", 3, 16)); // NOI18N
        jLabelTeacherName2.setForeground(new java.awt.Color(102, 102, 255));
        jLabelTeacherName2.setText(" ");

        jLabelTeacherName1.setFont(new java.awt.Font("Book Antiqua", 3, 16)); // NOI18N
        jLabelTeacherName1.setForeground(new java.awt.Color(102, 102, 255));
        jLabelTeacherName1.setText(" ");

        jButtonUpdate1.setBackground(new java.awt.Color(51, 255, 51));
        jButtonUpdate1.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jButtonUpdate1.setForeground(new java.awt.Color(0, 0, 51));
        jButtonUpdate1.setText("Update");
        jButtonUpdate1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButtonUpdate1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonUpdate1ActionPerformed(evt);
            }
        });

        jButtonDelete1.setBackground(new java.awt.Color(255, 102, 51));
        jButtonDelete1.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jButtonDelete1.setForeground(new java.awt.Color(0, 0, 51));
        jButtonDelete1.setText("Delete");
        jButtonDelete1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButtonDelete1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonDelete1ActionPerformed(evt);
            }
        });

        jButtonInsert.setBackground(new java.awt.Color(51, 153, 255));
        jButtonInsert.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jButtonInsert.setForeground(new java.awt.Color(0, 0, 51));
        jButtonInsert.setText("ADD Class ");
        jButtonInsert.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButtonInsert.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonInsertActionPerformed(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel8.setText("Date: ");

        jLabel9.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel9.setText("Time From:");

        jDatePickerDate.setBackground(new java.awt.Color(18, 30, 49));

        jLabel10.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel10.setText("Time To:");

        jTextFieldTimeStrat.setText("00:00:00");
        jTextFieldTimeStrat.setFont(new java.awt.Font("Bahnschrift", 0, 13)); // NOI18N
        jTextFieldTimeStrat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldTimeStratActionPerformed(evt);
            }
        });

        jToggleButtonTimeStart.setText("...");
        jToggleButtonTimeStart.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButtonTimeStartActionPerformed(evt);
            }
        });

        jTextFieldTimeEnd.setText("00:00:00");
        jTextFieldTimeEnd.setFont(new java.awt.Font("Bahnschrift", 0, 13)); // NOI18N

        jToggleButtonTimeEnd.setText("...");
        jToggleButtonTimeEnd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButtonTimeEndActionPerformed(evt);
            }
        });

        jLabelSubject.setFont(new java.awt.Font("Book Antiqua", 3, 16)); // NOI18N
        jLabelSubject.setForeground(new java.awt.Color(102, 102, 255));
        jLabelSubject.setText(" ");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                            .addComponent(jLabel7)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(jLabelTeacherName1, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(jLabelTeacherName2, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                            .addComponent(jLabel6)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(jLabelSubject, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGroup(jPanel2Layout.createSequentialGroup()
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel14)
                                .addComponent(jLabel13))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jComboBoxSubjectId, 0, 104, Short.MAX_VALUE)
                                .addComponent(jComboBoxTeacherId, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(jLabel9)
                                        .addGap(120, 120, 120))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(jLabel8)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jDatePickerDate, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(43, 43, 43))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jTextFieldTimeStrat)
                                .addGap(2, 2, 2)
                                .addComponent(jToggleButtonTimeStart, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(30, 30, 30)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(jTextFieldTimeEnd)
                                        .addGap(2, 2, 2))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(jLabel10)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                        .addComponent(jToggleButtonTimeEnd, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12))
                    .addComponent(jButtonUpdate1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButtonInsert, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButtonDelete1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jComboBoxSubjectId, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel13))
                .addGap(11, 11, 11)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addComponent(jLabelSubject))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(jComboBoxTeacherId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabelTeacherName1)
                        .addComponent(jLabelTeacherName2)))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jDatePickerDate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel9)
                            .addComponent(jLabel10))
                        .addGap(1, 1, 1)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jToggleButtonTimeStart, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addComponent(jTextFieldTimeEnd, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jTextFieldTimeStrat)))
                    .addComponent(jToggleButtonTimeEnd))
                .addGap(18, 27, Short.MAX_VALUE)
                .addComponent(jButtonInsert)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButtonUpdate1, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButtonDelete1)
                .addGap(19, 19, 19))
        );

        jLabel5.setFont(new java.awt.Font("Eras Demi ITC", 0, 20)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(102, 255, 204));
        jLabel5.setText("Class Ragistration");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Class No.", "Subjec Id", "Subject", "Teacher Id", "Date", "Time From", "Time To"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.getTableHeader().setReorderingAllowed(false);
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(jTable1);

        jButtonClearSearch.setBackground(javax.swing.UIManager.getDefaults().getColor("window"));
        jButtonClearSearch.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/close (3).png"))); // NOI18N
        jButtonClearSearch.setToolTipText("Clear Search");
        jButtonClearSearch.setBorder(null);
        jButtonClearSearch.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButtonClearSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonClearSearchActionPerformed(evt);
            }
        });

        jComboBoxSearchSubject.setFont(new java.awt.Font("Bahnschrift", 0, 13)); // NOI18N
        jComboBoxSearchSubject.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBoxSearchSubject.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jComboBoxSearchSubject.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jComboBoxSearchSubjectItemStateChanged(evt);
            }
        });
        jComboBoxSearchSubject.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBoxSearchSubjectActionPerformed(evt);
            }
        });

        jLabel11.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel11.setText("Select Subjet");

        jLabel12.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel12.setText("Teacher Id");

        jComboBoxSearchTeacher.setFont(new java.awt.Font("Bahnschrift", 0, 13)); // NOI18N
        jComboBoxSearchTeacher.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBoxSearchTeacher.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jComboBoxSearchTeacher.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jComboBoxSearchTeacherItemStateChanged(evt);
            }
        });
        jComboBoxSearchTeacher.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBoxSearchTeacherActionPerformed(evt);
            }
        });

        jLabel15.setFont(new java.awt.Font("Bahnschrift", 0, 16)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(0, 204, 204));
        jLabel15.setText("OR");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jComboBoxSearchSubject, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel15)
                .addGap(18, 18, 18)
                .addComponent(jLabel12)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jComboBoxSearchTeacher, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(79, 79, 79)
                .addComponent(jButtonClearSearch)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 515, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jComboBoxSearchTeacher, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jComboBoxSearchSubject, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel15)
                        .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jButtonClearSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 313, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(22, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jButtonBack, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(189, 189, 189)
                        .addComponent(jLabel1)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addGap(0, 0, Short.MAX_VALUE))))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jButtonBack, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 489, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonBackActionPerformed
        new Admin().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButtonBackActionPerformed

    private void jButtonUpdate1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonUpdate1ActionPerformed
        int selectedRow = jTable1.getSelectedRow();

        if (selectedRow == -1) {
            //message
            JOptionPane.showConfirmDialog(this, "Please Select a row", "Warning", JOptionPane.PLAIN_MESSAGE);

        } else {
            //date picker 
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

            //get data
            String id = String.valueOf(jTable1.getValueAt(selectedRow, 0));

            String subjectId = String.valueOf(jComboBoxSubjectId.getSelectedItem());
            String subject = jLabelSubject.getText();
            String teacherId = String.valueOf(jComboBoxTeacherId.getSelectedItem());
            String name1 = String.valueOf(jLabelTeacherName1.getText());
            String name2 = String.valueOf(jLabelTeacherName2.getText());
            String startTime = String.valueOf(jTextFieldTimeStrat.getText());
            String endTime = jTextFieldTimeStrat.getText();

            //get date
            String date = null;
            if (jDatePickerDate.getDate() != null) {
                date = dateFormat.format(jDatePickerDate.getDate());
            }

            //get messages
            if (subjectId.isEmpty()) {
                JOptionPane.showConfirmDialog(this, "Please select a Subject", "Warning", JOptionPane.PLAIN_MESSAGE);
                jComboBoxSubjectId.requestFocus();

            } else if (teacherId.isEmpty()) {
                JOptionPane.showConfirmDialog(this, "Please select a Teacher", "Warning", JOptionPane.PLAIN_MESSAGE);
                jComboBoxTeacherId.requestFocus();

            } else if (date == null) {
                JOptionPane.showConfirmDialog(this, "Please select a valid date", "Warning", JOptionPane.PLAIN_MESSAGE);
                jDatePickerDate.requestFocus();

            } else if (startTime.isEmpty()) {
                JOptionPane.showConfirmDialog(this, "Please select a Teacher", "Warning", JOptionPane.PLAIN_MESSAGE);
                jTextFieldTimeStrat.requestFocus();

            } else if (endTime.isEmpty()) {
                JOptionPane.showConfirmDialog(this, "Please select a Teacher", "Warning", JOptionPane.PLAIN_MESSAGE);
                jTextFieldTimeEnd.requestFocus();

            } else {

                try {
                    //update user
                    MySQL.execute("UPDATE `class` SET "
                            + "`subject_subno`='" + subjectId + "', "
                            + "`teacher_tno`='" + teacherId + "', "
                            + "`date`='" + date + "', "
                            + "`time_from`='" + startTime + "', "
                            + "`time_to`='" + endTime + "' "
                            + "WHERE `cno`='" + id + "'");

                    jButtonInsert.setEnabled(true);// "Add Class" unlock
                    jTable1.setEnabled(true);//table unlock
                    loadClasses();
                    resetForm();

                } catch (Exception e) {
                    e.printStackTrace();
                }

                //success message
                JOptionPane.showConfirmDialog(this, "Updated", "Successfull", JOptionPane.PLAIN_MESSAGE);
            }
        }
    }//GEN-LAST:event_jButtonUpdate1ActionPerformed

    private void jButtonDelete1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonDelete1ActionPerformed
        int selectedRow = jTable1.getSelectedRow();

        if (selectedRow == -1) {
            //message
            JOptionPane.showConfirmDialog(this, "Please Select a row", "Warning", JOptionPane.PLAIN_MESSAGE);

        } else {
            String id = String.valueOf(jTable1.getValueAt(selectedRow, 0));

            try {
                //delete user
                MySQL.execute("DELETE FROM `class` WHERE `cno`='" + id + "'");

                loadClasses();
                resetForm();

                jTable1.setEnabled(true);//unlock table
                jButtonInsert.setEnabled(true);//unlock Add class button

            } catch (Exception e) {
                e.printStackTrace();
            }

            //success message
            JOptionPane.showConfirmDialog(this, "Deleted", "Successfull", JOptionPane.PLAIN_MESSAGE);
        }
    }//GEN-LAST:event_jButtonDelete1ActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        if (evt.getClickCount() == 2) {
            jTable1.setEnabled(false); // Table lock
            jButtonInsert.setEnabled(false); // "Add Class" lock

            int selectedRow = jTable1.getSelectedRow();

            // Selected row in form
            String subjectId = String.valueOf(jTable1.getValueAt(selectedRow, 1));
            jComboBoxSubjectId.setSelectedItem(subjectId);

            String teacherId = String.valueOf(jTable1.getValueAt(selectedRow, 3));
            jComboBoxTeacherId.setSelectedItem(teacherId);

            String selectedDate = String.valueOf(jTable1.getValueAt(selectedRow, 4));
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            Date date;
            try {
                date = dateFormat.parse(selectedDate);
                jDatePickerDate.setDate(date);
            } catch (Exception e) {
                e.printStackTrace();
            }

            String startTime = String.valueOf(jTable1.getValueAt(selectedRow, 5));
            jTextFieldTimeStrat.setText(startTime);

            String endTime = String.valueOf(jTable1.getValueAt(selectedRow, 6));
            jTextFieldTimeEnd.setText(startTime);
        }
    }//GEN-LAST:event_jTable1MouseClicked

    private void jComboBoxSubjectIdItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jComboBoxSubjectIdItemStateChanged
        // Get subject name
        String subjectId = String.valueOf(jComboBoxSubjectId.getSelectedItem());

        jLabelSubject.setText(" ");

        if (!subjectId.equals("Select")) {
            Subjects subjects = subjectMap.get(subjectId);
            jLabelSubject.setText(String.valueOf(subjects.getName()));
        }
    }//GEN-LAST:event_jComboBoxSubjectIdItemStateChanged

    private void jComboBoxTeacherIdItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jComboBoxTeacherIdItemStateChanged
        //get teacher name 
        String teacherId = String.valueOf(jComboBoxTeacherId.getSelectedItem());

        jLabelTeacherName1.setText(" ");
        jLabelTeacherName2.setText(" ");

        if (!teacherId.equals("Select")) {
            Teachers teachers = teacherMap.get(teacherId);
            jLabelTeacherName1.setText(String.valueOf(teachers.getName1()));
            jLabelTeacherName2.setText(String.valueOf(teachers.getName2()));
        }
    }//GEN-LAST:event_jComboBoxTeacherIdItemStateChanged

    private void jComboBoxSubjectIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxSubjectIdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBoxSubjectIdActionPerformed

    private void jButtonInsertActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonInsertActionPerformed
        //date picker & time picker
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm");

        // Get data
        String teacher = String.valueOf(jComboBoxTeacherId.getSelectedItem());
        String subject = String.valueOf(jComboBoxSubjectId.getSelectedItem());
        String startTime = String.valueOf(jTextFieldTimeStrat.getText());
        String endTime = String.valueOf(jTextFieldTimeEnd.getText());

        //get date
        String date = null;
        if (jDatePickerDate.getDate() != null) {
            date = dateFormat.format(jDatePickerDate.getDate());
        }

        //get messages
        if (subject.equals("Select")) {
            JOptionPane.showConfirmDialog(this, "Please Select a Subject Id", "Warning", JOptionPane.PLAIN_MESSAGE);
            jComboBoxSubjectId.requestFocus();

        } else if (teacher.equals("Select")) {
            JOptionPane.showConfirmDialog(this, "Please select a Teacher Id", "Warning", JOptionPane.PLAIN_MESSAGE);
            jComboBoxTeacherId.requestFocus();

        } else if (date == null) {
            JOptionPane.showConfirmDialog(this, "Please select a valid date", "Warning", JOptionPane.PLAIN_MESSAGE);
            jDatePickerDate.requestFocus();

        } else if (startTime.equals("")) {
            JOptionPane.showConfirmDialog(this, "Please select a valid Time", "Warning", JOptionPane.PLAIN_MESSAGE);
            jTextFieldTimeStrat.requestFocus();

        } else if (endTime.equals("00:00:00")) {
            JOptionPane.showConfirmDialog(this, "Please select a valid Time", "Warning", JOptionPane.PLAIN_MESSAGE);
            jTextFieldTimeEnd.requestFocus();

        } else {
            //get teacher id
            int teacherId = teacherMap.get(teacher).getId("tno");

            //get subject id
            int subjectId = subjectMap.get(subject).getId("subno");

            try {
                // Insert 
                MySQL.execute("INSERT INTO `class` (`date`, `time_from`,`time_to`, `teacher_tno`, `subject_subno`) "
                        + "VALUES ('" + date + "', '" + startTime + "', '" + endTime + "', " + teacherId + ", " + subjectId + ")");

                //update table & clear form
                loadClasses();
                resetForm();

                //  message
                JOptionPane.showConfirmDialog(this, "New Class Added", "Successful", JOptionPane.PLAIN_MESSAGE);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }//GEN-LAST:event_jButtonInsertActionPerformed

    private void jToggleButtonTimeStartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButtonTimeStartActionPerformed
        timeStart.showPopup();
    }//GEN-LAST:event_jToggleButtonTimeStartActionPerformed

    private void jToggleButtonTimeEndActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButtonTimeEndActionPerformed
        timeEnd.showPopup();
    }//GEN-LAST:event_jToggleButtonTimeEndActionPerformed

    private void jTextFieldTimeStratActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldTimeStratActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldTimeStratActionPerformed

    private void jButtonClearSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonClearSearchActionPerformed
        jComboBoxSearchSubject.setSelectedIndex(0);
        jComboBoxSearchTeacher.setSelectedIndex(0);
        loadClasses();
    }//GEN-LAST:event_jButtonClearSearchActionPerformed

    private void jComboBoxSearchSubjectItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jComboBoxSearchSubjectItemStateChanged
        String subjectName = String.valueOf(jComboBoxSearchSubject.getSelectedItem());

        if (!subjectName.equals("Select")) {
            //check subject map
            Subjects subject = subjectMap.get(subjectName);

            //get subject id
            int subjectId = subject.getId("subno");

            try {
                ResultSet resultSet = MySQL.execute("SELECT * FROM `class`"
                        + " INNER JOIN `subject` ON `class`.`subject_subno`=`subject`.`subno`"
                        + " INNER JOIN `teacher` ON `class`.`teacher_tno`=`teacher`.`tno`"
                        + " WHERE `subject_subno`='" + subjectId + "'"
                        + " ORDER BY `cno` ASC");

                DefaultTableModel defaultTableModel = (DefaultTableModel) jTable1.getModel();
                defaultTableModel.setRowCount(0);

                if (resultSet.next()) {
                    Vector search = new Vector();
                    search.add(resultSet.getString("cno"));
                    search.add(resultSet.getString("subno"));
                    search.add(resultSet.getString("sub_name"));
                    search.add(resultSet.getString("teacher_tno"));
                    search.add(resultSet.getString("date"));
                    search.add(resultSet.getString("time_from"));
                    search.add(resultSet.getString("time_to"));

                    defaultTableModel.addRow(search);
                }

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }//GEN-LAST:event_jComboBoxSearchSubjectItemStateChanged

    private void jComboBoxSearchSubjectActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxSearchSubjectActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBoxSearchSubjectActionPerformed

    private void jComboBoxSearchTeacherItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jComboBoxSearchTeacherItemStateChanged
        String teacherId = String.valueOf(jComboBoxSearchTeacher.getSelectedItem());

        if (!teacherId.equals("Select")) {
            //check teacher map
            Teachers teacher = teacherMap.get(teacherId);

            //get teacher id
            int integerTeacherId = teacher.getId("tno");

            try {
                ResultSet resultSet = MySQL.execute("SELECT * FROM `class`"
                        + " INNER JOIN `subject` ON `class`.`subject_subno`=`subject`.`subno`"
                        + " INNER JOIN `teacher` ON `class`.`teacher_tno`=`teacher`.`tno`"
                        + " WHERE `teacher_tno`='" + integerTeacherId + "'"
                        + " ORDER BY `cno` ASC");

                DefaultTableModel defaultTableModel = (DefaultTableModel) jTable1.getModel();
                defaultTableModel.setRowCount(0);

                if (resultSet.next()) {
                    Vector search = new Vector();
                    search.add(resultSet.getString("cno"));
                    search.add(resultSet.getString("subno"));
                    search.add(resultSet.getString("sub_name"));
                    search.add(resultSet.getString("teacher_tno"));
                    search.add(resultSet.getString("date"));
                    search.add(resultSet.getString("time_from"));
                    search.add(resultSet.getString("time_to"));

                    defaultTableModel.addRow(search);
                }

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }//GEN-LAST:event_jComboBoxSearchTeacherItemStateChanged

    private void jComboBoxSearchTeacherActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxSearchTeacherActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBoxSearchTeacherActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ClassRegister.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ClassRegister.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ClassRegister.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ClassRegister.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ClassRegister().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonBack;
    private javax.swing.JButton jButtonClearSearch;
    private javax.swing.JButton jButtonDelete1;
    private javax.swing.JButton jButtonInsert;
    private javax.swing.JButton jButtonUpdate1;
    private com.toedter.calendar.JCalendar jCalendar1;
    private javax.swing.JComboBox<String> jComboBoxSearchSubject;
    private javax.swing.JComboBox<String> jComboBoxSearchTeacher;
    private javax.swing.JComboBox<String> jComboBoxSubjectId;
    private javax.swing.JComboBox<String> jComboBoxTeacherId;
    private com.toedter.calendar.JDateChooser jDatePickerDate;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel jLabelSubject;
    private javax.swing.JLabel jLabelTeacherName1;
    private javax.swing.JLabel jLabelTeacherName2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextFieldTimeEnd;
    private javax.swing.JTextField jTextFieldTimeStrat;
    private javax.swing.JToggleButton jToggleButtonTimeEnd;
    private javax.swing.JToggleButton jToggleButtonTimeStart;
    private cambodia.raven.Time timeEnd;
    private cambodia.raven.Time timeStart;
    // End of variables declaration//GEN-END:variables
}
