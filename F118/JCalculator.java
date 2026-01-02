import java.awt.*;
import java.awt.event.*;
public class JCalculator extends Frame implements ActionListener
{
    Label l1,l2,l3,title;
    TextField t1,t2,t3;
    Button add,sub,mul,div,clear;
    JCalculator()
    {
        setLayout(null);

        Font titlef=new Font("Arial",Font.BOLD,20);
        title=new Label("Simple Java Calculator",Label.CENTER);
        title.setFont(titlef);
        title.setBounds(50,40,300,30);
        add(title);

        Font label=new Font("Arial",Font.BOLD,14);

        l1=new Label("Enter num1:");
        l1.setFont(label);
        l1.setBounds(50,90,80,25);

        l2=new Label("Enter num2:");
        l2.setFont(label);
        l2.setBounds(50,130,80,25);

        l3=new Label("Result :");
        l3.setFont(label);
        l3.setBounds(50,170,80,25);

        add(l1); add(l2); add(l3);

        Font text=new Font("Arial",Font.BOLD,16);

        t1=new TextField();
        t1.setFont(text);
        t1.setBounds(150,90,180,25);

        t2=new TextField();
        t2.setFont(text);
        t2.setBounds(150,130,180,25);


        t3=new TextField();   
        t3.setFont(text);
        t3.setBounds(150,170,180,25);
        t3.setEditable(false);
        t3.setBackground(Color.LIGHT_GRAY);

        add(t1); add(t2); add(t3);

        add=new Button("+");
        add.setFont(text);
        add.setBounds(50,220,60,35);
        add.setBackground(Color.PINK);
        add.addActionListener(this);
        add(add);

        sub=new Button("-");
        sub.setFont(text);
        sub.setBounds(115,220,60,35);
        sub.setBackground(Color.PINK);
        sub.addActionListener(this);
        add(sub);

        mul=new Button("*");
        mul.setFont(text);
        mul.setBounds(180,220,60,35);
        mul.setBackground(Color.PINK);
        mul.addActionListener(this);
        add(mul);

        div=new Button("/");
        div.setFont(text);
        div.setBounds(245,220,60,35);
        div.setBackground(Color.PINK);
        div.addActionListener(this);
        add(div);

        clear=new Button("Clear");
        clear.setFont(text);
        clear.setBounds(310,220,60,35);
        clear.setBackground(Color.GRAY);
        clear.addActionListener(this);
        add(clear);

        setTitle("Calculator");
        setSize(420,320);
        setBackground(Color.WHITE);
        setVisible(true);

        addWindowListener(new WindowAdapter(){
            public void windowClosing(WindowEvent e){
                System.exit(0);
            }
        });
    }
    public void actionPerformed(ActionEvent e)
    { try {
            float a=Float.parseFloat(t1.getText());
            float b=Float.parseFloat(t2.getText());
            float c=0;

            if(e.getSource()==add)c=a+b;
            else if(e.getSource()==sub)c=a-b;
            else if(e.getSource()==mul)c=a*b;
            else if(e.getSource()==div){
            if(b==0)throw new ArithmeticException();
            c=a/b;
            }
            t3.setText(String.valueOf(c));
        }
        catch(ArithmeticException exp){
            t3.setText("Cannot divide by zero");
        }
        catch(NumberFormatException ex){
            t3.setText("Ivalid input");
        }
        if(e.getSource()==clear)
        {
            t1.setText("");
            t2.setText("");
            t3.setText("");
        }
    }
    public static void main(String CP[])
    {
        new JCalculator();
    }
}
