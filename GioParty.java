import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

import javax.swing.*;

public class GioParty extends JPanel{
    Scanner scanner = new Scanner(System.in);
    ArrayList<Integer> questionBank1 = new ArrayList<>();
    ArrayList<String> imageBank = new ArrayList<>();
    ArrayList<String> answerBank1 = new ArrayList<>();
    ArrayList<DrawRectangle> coverBank = new ArrayList<>();
    ArrayList<Integer> coversToMake = new ArrayList<>();
    int questionBankInUse = 1;
    int currentPlayer = -1;
    int player1Score = 0;
    int player2Score = 0;
    int currentQuestion = -1;
    boolean firstAnswerCorrect = false;
    boolean drawCovers = false;
    private JFrame myJFrame;
    private ImageIcon myPic;
    private DrawRectangle cover1, cover2, cover3, cover4, cover5, cover6, cover7, cover8, cover9, cover10, cover11, cover12, cover13, cover14, cover15, cover16;
    
    public void addAnswersToBank1(){
        answerBank1.add("batman");
        answerBank1.add("medusa");
        answerBank1.add("flash");
        answerBank1.add("joker");
        answerBank1.add("finland");
        answerBank1.add("australia");
        answerBank1.add("canada");
        answerBank1.add("zimbabwe");
        answerBank1.add("ford");
        answerBank1.add("beetle");
        answerBank1.add("subaru");
        answerBank1.add("benz");
        answerBank1.add("car");
        answerBank1.add("coaster");
        answerBank1.add("coaster");
        answerBank1.add("car");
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
                currentPlayer = 0;
                System.out.println("");
                System.out.println("Player 1 is currently playing.");
                break;
            }
            else if (hyperbaiter.substring(0,1).equals("m")){
                currentPlayer = 1;
                System.out.println("");
                System.out.println("Player 2 is currently playing.");
                break;
            }
            else{
                System.out.println(""); 
                System.out.println("Try again, bozos");
            }      
        }
    }

    public int askForQuestionNumber(ArrayList<Integer>l){
        boolean legal = false;
        System.out.println("");
        System.out.println("Enter the question number of the question you wish to answer: (only numbers in the top right of questions on the board): ");
        int q = scanner.nextInt();
        scanner.nextLine();
        if (l.contains(q)){
            legal = true;
            return q;
        }
        while(!legal){
            System.out.println("");
            System.out.println("Enter a question on the board. ");
            q = scanner.nextInt();
            scanner.nextLine();
            if (l.contains(q-1)){
                legal = true;
                return q;
            }
        }
        return 69420;
    }

    public int questionPoints(int q){
        int points = 0;
        if (q%4 != 0)
            points = (q%4)*200;
        else
            points = 800;
        return points;
    }

    public void getAnswerFirstAnswer(int q){
        System.out.println("");
        System.out.println("Answer:");
        String a = scanner.nextLine().toLowerCase(); //Check this line to see if it works correctly
        if(a.equals(answerBank1.get(q-1))){
            firstAnswerCorrect = true;
            if(currentPlayer==0){
                player1Score+=questionPoints(q);
                System.out.println("");
                System.out.println("Player 1 gained " + questionPoints(q) + " points.");    
            }
            if(currentPlayer==1){
                player2Score+=questionPoints(q);
                System.out.println("");
                System.out.println("Player 2 gained " + questionPoints(q) + " points.");
            }      
        }
        else{
            if(currentPlayer==0){
                player1Score-=questionPoints(q);
                System.out.println("");
                System.out.println("Incorrect. Player 1 lost " + questionPoints(q) + " points.");    
            }
            if(currentPlayer==1){
                player2Score-=questionPoints(q);
                System.out.println("");
                System.out.println("Incorrect. Player 2 lost " + questionPoints(q) + " points.");
            } 
            System.out.println("");
            System.out.println("The other player may now answer.");
        }
    }

    public void getAnswerSecondAnswer(int q){
        if (currentPlayer==0){
            System.out.println("");
            System.out.println("Player 1 is currently playing.");
        }
        if (currentPlayer==1){
            System.out.println("");
            System.out.println("Player 2 is currently playing.");
        }
        System.out.println("");
        System.out.println("Answer:");
        String a = scanner.nextLine().toLowerCase(); //Check this line to see if it works correctly
        if(a.equals(answerBank1.get(q-1))){
            if(currentPlayer==0){
                player1Score+=questionPoints(q);
                System.out.println("");
                System.out.println("Player 1 gained " + questionPoints(q) + " points.");    
            }
            if(currentPlayer==1){
                player2Score+=questionPoints(q);
                System.out.println("");
                System.out.println("Player 2 gained " + questionPoints(q) + " points.");
            }      
        }
        else if (a.equals("pass")){
            System.out.println("");
            System.out.println("Player 2 passed.");
        }
        else{
            System.out.println("");
            System.out.println("Incorrect. Back to the questions...");
        }
    }
    
    public GioParty(){
        myJFrame = new JFrame("GioParty");
        myJFrame.add(this);
        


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
        addImagesToBank();
        addCoversToBank();
        addAnswersToBank1();
        
        constructImage("mafia1.jpeg");
        repaint();
        System.out.println("Welcome to GioParty! Use the terminal for instructions and gameplay.");
        waitABeat(4200);
        System.out.println("Player 1 buzzes with the 'z' key, and Player 2 buzzes with the 'm' key.");
        waitABeat(4200);
        System.out.println("");
        System.out.println("Here we go.");
        waitABeat(125);
        for (int qs = 1; qs <= 16; qs++){
            System.out.println("");
            System.out.println("Player 1 current score: " + player1Score);
            System.out.println("");
            System.out.println("Player 2 current score: " + player2Score);
            constructImage("mafia1.jpeg");
            drawCovers = true;
            repaint();
            waitABeat(1500);
            currentQuestion = askForQuestionNumber(questionBank1);
            waitABeat(500);
            System.out.println("");
            System.out.println("Question:");
            waitABeat(250);
            constructImage(imageBank.get(currentQuestion-1));
            drawCovers = false;
            waitABeat(1500);
            buzz();
            repaint();
            getAnswerFirstAnswer(currentQuestion);
            if(!firstAnswerCorrect){
                currentPlayer = (currentPlayer + 1) % 2;
                getAnswerSecondAnswer(currentQuestion-1);
            }
            firstAnswerCorrect = false;
            coversToMake.add(currentQuestion);
            int rem = questionBank1.indexOf(currentQuestion);
            questionBank1.remove(rem);
            waitABeat(1000);
        }
        constructImage("mafia1.jpeg");
        drawCovers = true;
        repaint();
        System.out.println("");
        System.out.println("Game over!");
        waitABeat(500);
        System.out.println("");
        System.out.println("Player 1 final score: " + player1Score);
        System.out.println("");
        System.out.println("Player 2 final score: " + player2Score);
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
        if(drawCovers == true){
            for (int i = 1; i <= 16; i++){
            if (coversToMake.contains(i)){
                (coverBank.get(i-1)).draw(g);
            }
        }
        }
    }
    
    public void waitABeat(int ms){
        try {
            Thread.sleep(ms);
        } catch(Exception e){
        
        }
    }
    
    public static void main(String[] args) {
        new GioParty();
    }
}
