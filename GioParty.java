import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

import javax.swing.*;
import java.awt.event.*;

public class GioParty extends JPanel{
    Scanner scanner = new Scanner(System.in);
    ArrayList<Integer> questionBank1 = new ArrayList<>();
    ArrayList<String> imageBank = new ArrayList<>();
    ArrayList<String> answerBank1 = new ArrayList<>();
    ArrayList<DrawRectangle> coverBank = new ArrayList<>();
    ArrayList<Integer> coversToMake = new ArrayList<>();
    int questionBankInUse = 1;
    int currentPlayer = 1;
    int player1Score = 0;
    int player2Score = 0;
    private JFrame myJFrame;
    private ImageIcon myPic;
    private DrawRectangle cover1, cover2, cover3, cover4, cover5, cover6, cover7, cover8, cover9, cover10, cover11, cover12, cover13, cover14, cover15, cover16;
    
    public void addAnswersToBank1(){
        answerBank1.add("Batman");
        answerBank1.add("Medusa");
        answerBank1.add("Flash");
        answerBank1.add("Joker");
        answerBank1.add("Finland");
        answerBank1.add("Australia");
        answerBank1.add("Canada");
        answerBank1.add("Zimbabwe");
        answerBank1.add("Ford");
        answerBank1.add("Beetle");
        answerBank1.add("Subaru");
        answerBank1.add("Benz");
        answerBank1.add("Car");
        answerBank1.add("Coaster");
        answerBank1.add("Coaster");
        answerBank1.add("Car");


    }

    public void addImagesToBank(){
        imageBank.add("1-question1.jpg");
        imageBank.add("1-question2.jpg");
        imageBank.add("1-question3.jpg");
        imageBank.add("1-question4.jpg");
        imageBank.add("1-question5.jpg");
        imageBank.add("1-question6.jpg");
        imageBank.add("1-question7.jpg");
        imageBank.add("1-question8.jpg");
        imageBank.add("1-question9.jpg");
        imageBank.add("1-question10.jpg");
        imageBank.add("1-question11.jpg");
        imageBank.add("1-question12.jpg");
        imageBank.add("1-question13.jpg");
        imageBank.add("1-question14.jpg");
        imageBank.add("1-question15.jpg");
        imageBank.add("1-question16.jpg");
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
            System.out.println("");
            System.out.println("BUZZ NOW");
            System.out.println("");
            String hyperbaiter = scanner.nextLine().toLowerCase();
            if (hyperbaiter.substring(0,1).equals("z")){
                currentPlayer = 1;
                System.out.println("Player 1 is currently playing.");
                break;
            }
            else if (hyperbaiter.substring(0,1).equals("m")){
                currentPlayer = 2;
                System.out.println("Player 2 is currently playing.");
                break;
            }
            else 

                System.out.println("Try again, bozos");
        }
    }

    public int askForQuestionNumber(ArrayList<Integer>l){
        boolean legal = false;
        while(!legal){
            System.out.println("");
            System.out.println("Enter the question number of the question you wish to answer: (only numbers in the top right of questions on the board): ");
            int q = scanner.nextInt();
            scanner.nextLine();
            if (l.contains(q)){
                legal = true;
                return q;
            }
        }
        return 69420;
    }

    // public void doubleGioPartyTime(){
    //     questionBankInUse++;
    // }

    public int questionPoints(int q){
        int points = 0;
        if (q%4 != 0)
            points = (q%4)*200;
        else
            points = 800;
        return points;
    }




    public void getAnswer(int q){
        System.out.println("Answer:");
        String a = scanner.nextLine().toLowerCase(); //Check this line to see if it works correctly
        if(checkCorrectAnswer(a, q)){
            if(currentPlayer==1)
                player1Score+=questionPoints(q);
                System.out.println("Player 1 gained " + questionPoints(q) + "points.");
            if(currentPlayer==2)
                player2Score+=questionPoints(q);
                System.out.println("Player 2 gained " + questionPoints(q) + "points.");
        }
    }
    
    public boolean checkCorrectAnswer(String a, int q){
        if(questionBankInUse==1){
            if(a.toLowerCase().equals(answerBank1.get(q-1)))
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
        imageBank.add("1-question1.jpg");
        imageBank.add("1-question2.jpg");
        imageBank.add("1-question3.jpg");
        imageBank.add("1-question4.jpg");
        imageBank.add("1-question5.jpg");
        imageBank.add("1-question6.jpg");
        imageBank.add("1-question7.jpg");
        imageBank.add("1-question8.jpg");
        imageBank.add("1-question9.jpg");
        imageBank.add("1-question10.jpg");
        imageBank.add("1-question11.jpg");
        imageBank.add("1-question12.jpg");
        imageBank.add("1-question13.jpg");
        imageBank.add("1-question14.jpg");
        imageBank.add("1-question15.jpg");
        imageBank.add("1-question16.jpg");
        myJFrame.setVisible(true);
        addBank();
        addCoversToBank();
        addAnswersToBank1();
        


        int q = askForQuestionNumber(questionBank1);
        waitABeat(1000);
        constructImage(imageBank.get(q-1));
        waitABeat(3000);
        buzz();
        repaint();
        getAnswer(q);
    }

    private void showQuestion(int q){
        
    }

    private void constructImage(String fileName) {
        File imageFile = new File("./images/" + fileName);
        // System.out.println("./images/" + fileName);
        myPic = new ImageIcon (imageFile.toString());
        myJFrame.setSize(myPic.getIconWidth(), myPic.getIconHeight() );
    }

    public void paintComponent(Graphics g) {
        super.repaint();
        g.drawImage(myPic.getImage(), 0, 0, this);
        for (int i = 1; i <= 16; i++){
            if (coversToMake.contains(i)){
                (coverBank.get(i-1)).draw(g);
            }
        }
    }
    
    public void waitABeat(int ms){
        try {
            Thread.sleep(ms); //milliseconds
        } catch(Exception e){
        
        }
    }
    
    public static void main(String[] args) {
        new GioParty();
    }

}
