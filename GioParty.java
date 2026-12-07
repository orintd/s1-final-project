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
    int questionBankInUse = 1;
    int currentPlayer = 1;
    int player1Score = 0;
    int player2Score = 0;
    int player3Score = 0;
    private JFrame myJFrame;
    private ImageIcon myPic;
    private String fileName = "mafia1.jpeg";
    
    public void addBank(){
        for (int i = 1; i < 17; i++){
        questionBank1.add(i);
        questionBank2.add(i);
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
            System.out.println("Try again, goon");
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
        myJFrame = new JFrame("Kill Maggie");
        myJFrame.add(this);

        constructImage(fileName);
        myJFrame.setVisible(true);
    }

    private void constructImage(String fileName) {
        File imageFile = new File("./images/" + fileName);
        // an ImageIcon is a class that contains an image and knows how to draw itself
        myPic = new ImageIcon (imageFile.toString());
        JLabel robotomizedMargot = new JLabel(myPic);
        // sets the size of the window based on the picture loaded. 
        myJFrame.setSize(myPic.getIconWidth(), myPic.getIconHeight() );
        myJFrame.add(robotomizedMargot);
    }
    public static void main(String[] args) {
        new GioParty();
    }
}
