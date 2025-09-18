package com.Work.CalculatorDemo0;
import com.Lesson.layout.BorderLayout.BorderLayoutFrame;

import javax.swing.*;
import java.awt.*;
import java.awt.datatransfer.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.sql.SQLOutput;
import java.util.HashMap;
import java.util.Stack;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

public class Calculator  extends JFrame implements ActionListener {
    /*private String[] btn_text = {"%", "CE", "C", "<-",
            "1/x", "x²", "√x", "/",
            "7", "8", "9", "*",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "+/-", "0", ".", "="};
    private String[] regex = {"%", "CE", "C", "<-",
            "1/x", "x²", "√x", "/",
            "*", "-", "+", "="};

     */

    private String[] btn_text = {"(", ")", "C", "+",
            "7", "8", "9", "-",
            "4", "5", "6", "*",
            "1", "2", "3", "/",
            "<", "0", "=", "%"};
    private String[] regex = {"(", ")", "C", "<",
            "/", "*", "-", "+", "="};
    private int left_parent = 0;
    private int right_parent = 0;
    /*********************北面的控件************************/
    private JPanel jp_north = new JPanel();
    private JTextField input_text = new JTextField();
    private JMenuBar menubar = new JMenuBar();

    /*********************中间的控件************************/
    private JPanel jp_center = new JPanel();

    public Calculator() {
        super(Const.TITLE);
        init();
        addNorthComponent();
        addCenterButton();
    }

    //初始化
    public void init() {
        SetMenu();//为体现程序封装思想，这里将菜单组件设置单独放到函数SetMenu();中
        setSize(Const.FRAME_W, Const.FRAME_H);
        setLayout(new BorderLayout());
        setResizable(false);
        setLocation(Const.FRAME_X, Const.FRAME_Y);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
    public void SetMenu() {
        menubar=new JMenuBar();

        // FileMenu 的实现
        JMenu fileMenu = new JMenu("文件(F)");
        fileMenu.setMnemonic('F');

        JMenuItem aboutItem, exitItem;

        aboutItem = new JMenuItem("关于(A)");
        aboutItem.setMnemonic('A');
        aboutItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(Calculator.this, "这是102300225同志的计算器1.0版本",
                        "关于",JOptionPane.PLAIN_MESSAGE);
            }
        });
        fileMenu.add(aboutItem);

        exitItem = new JMenuItem("退出(E)");
        exitItem.setMnemonic('E');
        exitItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        fileMenu.add(exitItem);

        menubar.add(fileMenu);

//        // FormatMenu 的实现
//        JMenu formatMenu = new JMenu("格式(r)");
//        formatMenu.setMnemonic('r');
//
//        String colors[] = {"黑色", "蓝色", "红色", "绿色"};
//
//        JMenu color

        JMenu operatorMenu = new JMenu("操作(O)");
        operatorMenu.setMnemonic('O');
        JMenuItem item1, item2, item3;
        item1 = new  JMenuItem("复制(C)");
        item1.setMnemonic('C');
        item1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String temp = input_text.getText();
                if (temp != null && !temp.isEmpty()) {
                    Clipboard clip = Toolkit.getDefaultToolkit().getSystemClipboard();
                    Transferable tText = new StringSelection(temp);
                    clip.setContents(tText, null);
                }
                JOptionPane.showMessageDialog(Calculator.this, "复制成功",
                        "复制",JOptionPane.PLAIN_MESSAGE);
            }
        });

        item2 = new JMenuItem("粘贴(V)");
        item2.setMnemonic('V');
        item2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
                    Transferable contents = clipboard.getContents(null);
                    // 检查剪贴板中的内容是否是字符串格式
                    if (contents != null && contents.isDataFlavorSupported(DataFlavor.stringFlavor)) {
                        // 如果剪贴板内容是字符串类型，则将其取出
                        String clipboardText = (String) contents.getTransferData(DataFlavor.stringFlavor);

                        // 将获取到的文本插入到 JTextField 中
                        input_text.replaceSelection(clipboardText);  // 通过 replaceSelection 将剪贴板内容粘贴到文本框中光标的位置
                    }
                }
                catch (UnsupportedFlavorException | IOException ex) {
                    // 如果发生异常（例如剪贴板格式不支持或I/O错误），打印堆栈信息
                    ex.printStackTrace();
                }
                JOptionPane.showMessageDialog(Calculator.this, "粘贴成功",
                        "粘贴",JOptionPane.PLAIN_MESSAGE);
            }
        });

        item3 = new JMenuItem("剪切(X)");
        item3.setMnemonic('X');
        item3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String temp = input_text.getText();
                if (temp != null && !temp.isEmpty()) {
                    Clipboard clip = Toolkit.getDefaultToolkit().getSystemClipboard();
                    Transferable tText = new StringSelection(temp);
                    clip.setContents(tText, null);
                }
                input_text.setText("");
                JOptionPane.showMessageDialog(Calculator.this, "剪切成功",
                        "剪切",JOptionPane.PLAIN_MESSAGE);
            }
        });

        operatorMenu.add(item1);
        //operatorMenu.addSeparator();
        operatorMenu.add(item2);
        //operatorMenu.addSeparator();
        operatorMenu.add(item3);
        menubar.add(operatorMenu);

        this.setJMenuBar(menubar);
    }

    //添加北面的控件
    public void addNorthComponent() {
        input_text.setPreferredSize(new Dimension((Const.FRAME_W - 20), 60));
        input_text.setHorizontalAlignment(JTextField.RIGHT);
        input_text.setFont(new Font(null, 0, 30));
        input_text.setEditable(false);
        jp_north.add(input_text);

        add(jp_north, BorderLayout.NORTH);
    }

    //添加中间的按钮
    public void addCenterButton() {
        jp_center.setLayout(new GridLayout(5, 4, 7, 7));
        for (int i = 0; i < 20; i++) {
            String temp = btn_text[i];
            JButton btn = new JButton();
            btn.setText(temp);
            btn.setFont(new Font(null, 0, 30));
            if (is_operator(temp)) {
                btn.setBackground(new Color(246, 250, 252));
            } else {
                btn.setBackground(new Color(255, 255, 255));
            }
            if (temp.equals("=")) {
                btn.setBackground(new Color(51, 159, 255));
            }
            btn.addActionListener(this);
            jp_center.add(btn);
        }
        add(jp_center, BorderLayout.CENTER);
    }

    public boolean is_operator(String temp) {
        for (int i = 0; i < regex.length; i++) {
            if (temp.equals((regex[i]))) {
                return true;
            }
        }
        return false;
    }

    public boolean is_number(char temp) {
        if ("0123456789".indexOf(temp) != -1) return true;
        else return false;
    }

    private boolean flag = false;
    @Override
    public void actionPerformed(ActionEvent e) {
        String clickStr = e.getActionCommand();

        if (flag) {
            this.input_text.setText("");
            flag = false;
        }
        //"0123456789+-*/%".indexOf(clickStr) != -1
        if (clickStr.equals("=")) {
            equal_action();
        }
        else if (clickStr.equals("<")) {
            back_action();
        }
        else if(clickStr.equals("C")){
            this.input_text.setText("");
        }
        else
        {
            //JOptionPane.showMessageDialog(this,clickStr);
            input_action(clickStr);
        }

    }

    // 右括号自动补齐（默认末尾位置）
    public int is_parent_ok(){
        int temp = left_parent - right_parent;
        return temp;
    }

    public void equal_action(){

        String temp = input_text.getText();
        int parent_temp = is_parent_ok();
        for(int i = 0; i < parent_temp; i++) {
            temp = temp + ")";
        }
        this.input_text.setText("");
        if(!operation(temp)){
            this.input_text.setText("");
        }
        flag = true;
        left_parent = 0;
        right_parent = 0;
    }

    public void input_action(String clickStr){
        String result_temp;
        result_temp = input_text.getText();
        if(! result_temp.equals("")) {
            if (clickStr.equals("(")) {
                left_parent++;
            }
            if (clickStr.equals(")")) {
                String temp = input_text.getText();
                if (temp.charAt(temp.length() - 1) == '(') {
                    return;
                }
                if (right_parent < left_parent) {
                    this.input_text.setText(input_text.getText() + clickStr);
                    right_parent++;
                } else {
                    return;
                }
            } else {
                this.input_text.setText(input_text.getText() + clickStr);
            }
        }
        else{
            if("0123456789".indexOf(clickStr) != -1){
                this.input_text.setText(input_text.getText() + clickStr);
            }
            if (clickStr.equals("(")) {
                left_parent++;
                this.input_text.setText(input_text.getText() + clickStr);
            }
        }
    }

    public void back_action(){
        String temp = input_text.getText();
        temp = temp.substring(0,temp.length() - 1);
        this.input_text.setText(temp);
    }

    //运算符号实现方式
    public boolean operation(String input) {
        Stack<Character> stack = new Stack<>();
        ArrayList<String> suffix = new ArrayList<>();
        int n = 0;
        boolean sign = false;
        boolean nag_flag = false;
        char[] c_temp = input.toCharArray();

        // 判定首字符非数字或符号，判错
        if (!is_number(c_temp[0])){nag_flag = false;}
        // 转换成后缀式
        for (int i = 0; i < input.length(); i++) {
            char c = c_temp[i];
            char more;
            if(i != input.length() - 1) { more = c_temp[i + 1]; }


            // 数字转化
            if (is_number(c)) {
                n = n * 10 + c - '0';
                sign = true;
                continue;                                 // 2 * (123 + 6) - 2 -> 2 123 6 + * 2 -
            } else {
                if (sign) {
                    suffix.add(String.valueOf(n));
                    n = 0;
                    sign = false;
                }
            }
            // 运算符处理
            if (c == '(') {
                stack.push(c);
            } else if (c == ')') {
                while (!stack.empty() && stack.peek() != '(') {
                    suffix.add(String.valueOf(stack.pop()));
                }
                stack.pop();
            } else if (priority(c) > 0) {
                while (!stack.empty() && priority(stack.peek()) > priority(c)) {
                    suffix.add(String.valueOf(stack.pop()));
                }
                stack.push(c);
            }

        }

        // 最后一个数字
        if (sign) {
            suffix.add(String.valueOf(n));
        }

        //stack剩余符号全部入数组
        while (!stack.isEmpty()) {
            suffix.add(String.valueOf(stack.pop()));
        }


        Stack<String> num = new Stack<>();
        for (String s : suffix) {
            if (s.charAt(0) >= '0' && s.charAt(0) <= '9') {
                num.push(s);
            } else {
                int n2 = Integer.parseInt((num.pop()));
                int n1 = Integer.parseInt((num.pop()));
                int end = 0;
                if (s.equals("+")) end = n1 + n2;
                else if (s.equals("-")) end = n1 - n2;
                else if (s.equals("*")) end = n1 * n2;
                else if (s.equals("/")) {
                    if(n2 == 0){
                        JOptionPane.showMessageDialog(this,"除数不能为0");
                        return false;
                    }
                    end = n1 / n2;
                } else if (s.equals("%")) {
                    if(n2 == 0) {
                        JOptionPane.showMessageDialog(this, "除数不能为0");
                        return false;
                    }
                    end = n1 % n2;
                }

                num.push(String.valueOf(end));
            }
        }
        input_text.setText(num.pop());
        return true;
    }

    public int priority ( char operator) {
        if (operator == '+' || operator == '-') return 1;
        else if (operator == '*' || operator == '/' || operator == '%') return 2;
        else return 0;
    }

}