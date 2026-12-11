import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

import javax.swing.*;
import java.awt.event.*;

public class GioParty extends JPanel{
    Scanner scanner = new Scanner(System.in);
    ArrayList<Integer> questionBank1 = new ArrayList<>();
    ArrayList<Integer> questionBank2 = new ArrayList<>();
    ArrayList<String> answerBank1 = new ArrayList<>();
    ArrayList<String> answerBank2 = new ArrayList<>();
    ArrayList<DrawRectangle> coverBank = new ArrayList<>();
    ArrayList<Integer> coversToMake = new ArrayList<>();
    int questionBankInUse = 1;
    int currentPlayer = 1;
    int player1Score = 0;
    int player2Score = 0;
    int player3Score = 0;
    private JFrame myJFrame;
    private ImageIcon myPic;
    // private String fileName = "mafia1.jpeg";
    private DrawRectangle cover1, cover2, cover3, cover4, cover5, cover6, cover7, cover8, cover9, cover10, cover11, cover12, cover13, cover14, cover15, cover16;
    
    public void addCoversToDraw(){
        
    }

    public void addCoversToBank(){
        coverBank.add(cover1);
        coverBank.add(cover2);
        coverBank.add(cover3);
        coverBank.add(cover4);
        coverBank.add(cover5);
        coverBank.add(cover6);
        coverBank.add(cover7);
        coverBank.add(cover8);
        coverBank.add(cover9);
        coverBank.add(cover10);
        coverBank.add(cover11);
        coverBank.add(cover12);
        coverBank.add(cover13);
        coverBank.add(cover14);
        coverBank.add(cover15);
        coverBank.add(cover16);
    }
    
    public void addBank(){
        for (int i = 1; i < 17; i++){
        questionBank1.add(i);
        }
    }

    public void buzz(){
        while (true){
            String hyperbaiter = scanner.nextLine();
            if (hyperbaiter.substring(0,1)=="z"){
                currentPlayer = 1;
                break;
            }
            if (hyperbaiter.substring(0,1)=="v"){
                currentPlayer = 2;
                break;
            }
            if (hyperbaiter.substring(0,1)=="m"){
                currentPlayer = 3;
                break;
            }
            System.out.println("Try again, bozos");
    }

    }

    public int askForQuestionNumber(ArrayList<Integer>l){
        boolean legal = false;
        while(!legal){
            System.out.println("Enter the question number of the question you wish to answer: (only numbers in the top right of questions on the board): ");
            int q = scanner.nextInt();
            if (l.contains(q)){
                legal = true;
                return q;
            }
        }
        return 69420;
    }

    public void doubleGioPartyTime(){
        questionBankInUse++;
    }

    public int questionPoints(int q, int d){
        int points = 0;
        if (q%4 != 0)
            points = (q%4)*200;
        else
            points = 800;
        if (d==2)
            return points*2;
        return points;
    }




    public void getAnswer(int q, int d){
        System.out.println("Answer:");
        String a = scanner.nextLine().toLowerCase(); //Check this line to see if it works correctly
        if(checkCorrectAnswer(a, q)){
            if(currentPlayer==1)
                player1Score+=questionPoints(q, d);
            if(currentPlayer==2)
                player2Score+=questionPoints(q, d);
            if(currentPlayer==3)
                player3Score+=questionPoints(q, d);
        }
    }
    
    public boolean checkCorrectAnswer(String a, int q){
        if(questionBankInUse==1){
            if(a==answerBank1.get(q-1))
                return true;
            return false;
        }
        if(questionBankInUse==2){
            if(a==answerBank2.get(q-1))
                return true;
            return false;
        }
        return false;

    }
    public GioParty(){
        myJFrame = new JFrame("GioParty");
        myJFrame.add(this);

        constructImage("mafia1.jpeg");

        cover1 = new DrawRectangle(1);
        cover2 = new DrawRectangle(2);
        cover3 = new DrawRectangle(3);
        cover4 = new DrawRectangle(4);
        cover5 = new DrawRectangle(5);
        cover6 = new DrawRectangle(6);
        cover7 = new DrawRectangle(7);
        cover8 = new DrawRectangle(8);
        cover9 = new DrawRectangle(9);
        cover10 = new DrawRectangle(10);
        cover11 = new DrawRectangle(11);
        cover12 = new DrawRectangle(12);
        cover13 = new DrawRectangle(13);
        cover14 = new DrawRectangle(14);
        cover15 = new DrawRectangle(15);
        cover16 = new DrawRectangle(16);
        myJFrame.setVisible(true);
        addBank();
        addCoversToBank();
        coversToMake.add(1);
        coversToMake.add(7);
        coversToMake.add(16);
        coversToMake.add(3);
        coversToMake.add(11);
        coversToMake.add(12);
    }

    private void constructImage(String fileName) {
        File imageFile = new File("./images/" + fileName);
        myPic = new ImageIcon (imageFile.toString());
        myJFrame.setSize(myPic.getIconWidth(), myPic.getIconHeight() );
    }

    public void paintComponent(Graphics g) {
        g.drawImage(myPic.getImage(), 0, 0, this);
        for (int i = 1; i <= 16; i++){
            if (coversToMake.contains(i)){
                (coverBank.get(i-1)).draw(g);
            }
        }
    }
    
    public static void main(String[] args) {
        new GioParty();
    }
}
