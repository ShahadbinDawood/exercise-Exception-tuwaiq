import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Vector;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            /*

        //q1

            System.out.print("Input first number: ");
            int firstNum = input.nextInt();
            System.out.print("Input second number: ");
            int secondNum = input.nextInt();
            calculator(firstNum,secondNum);

             */



        /*
        //q2

            System.out.print("Input a number : ");
            int num = input.nextInt();
            multiplayer(num);

 */


            /*
            //q3
            System.out.print("Input the Radius : ");
            double radius = input.nextDouble();
            circle(radius);


             */
            /*

            //q4
            average();
             */
            /*
            //q5
            System.out.print("Input the first number : ");
            int firstNum =input.nextInt();
            System.out.print("Input the second number : ");
            int secondNum = input.nextInt();
            System.out.print("Input the third number : ");
            int thirdNum = input.nextInt();
            isEqual(firstNum,secondNum,thirdNum);

             */
            /*
            //q6
            System.out.print("Input a word: ");
            String reversed = input.nextLine();

            int wordLength = reversed.length();
            System.out.print("Reverse word:");
            while (!(wordLength==0)){
                char hold = reversed.charAt(wordLength-1);
                System.out.print(hold);
                wordLength--;
            }

             */
            /*
            //q7
            System.out.println("Enter a number:");
            int num = input.nextInt();
            isEven(num);

             */
            /*
            //q8
            System.out.println("Enter temperature in Centigrade:");
            double Celsius =input.nextDouble();
            System.out.println("Temperature in Fahrenheit is: "+((Celsius*1.8)+32));

             */
            /*
            //q9
            System.out.print("Input a string: ");
            String text = input.nextLine();
            System.out.print("Input a number: ");
            int num = input.nextInt();
            System.out.println(text.charAt(num));

             */
            /*
            //q10
            System.out.print("Enter Width:" );
            double width= input.nextDouble();
            System.out.print("Enter Height:" );
            double height= input.nextDouble();
            System.out.println("Area is "+width+" * "+height+"= "+(width*height));
            System.out.println("Perimeter is 2 * ( "+width+" +  "+height+") = "+(2*(width+height)));

             */
            /*
            //q11
            System.out.print("Input first integer: " );
            int firstNum = input.nextInt();
            System.out.print("Input second integer: " );
            int secondNum = input.nextInt();
            comber(firstNum ,secondNum );

             */
            /*
            //q12
            System.out.print("Input seconds: ");
            int secondsInput = input.nextInt();
            int  hours = secondsInput / 3600;
            int minutes = (secondsInput % 3600) / 60;
            int seconds = secondsInput % 60;


            System.out.println(hours+":"+minutes+":"+seconds);
            */
            /*
            //q13
            System.out.print("Input first number: ");
            int first = input.nextInt();
            System.out.print("Input second number: ");
            int second= input.nextInt();
            System.out.print("Input third number: ");
            int third= input.nextInt();
            System.out.print("Input fourth number: ");
            int fourth = input.nextInt();
            isforEqual(first,second,third,fourth);

             */
            /*
            //q14
            System.out.print("Enter a number: ");
            int num = input.nextInt();
            whatNumIs(num);

             */
            /*
            //q15
            counter();

             */
            /*
            //q16
            System.out.print("Enter a numbers : ");
            int num = input.nextInt();
            int length = String.valueOf(num).length();
            while (length!=0){
                System.out.print(String.valueOf(num).charAt(length-1));
                length--;
            }

             */
            //q17
           // largerSmaller();
            //q18
            countLetters();














        } catch (InputMismatchException e) {
            System.out.println("invalid input  ");

        }catch (Exception e){
            System.out.println(e.getMessage());
        }



    }
    public static void calculator(int firstNum , int secondNum ) {
        try {
            if(secondNum==0){
                throw new Exception("you can not divide by 0 ");

            }
            System.out.println(firstNum+" + "+secondNum+" = "+(firstNum+secondNum));
            System.out.println(firstNum+" - "+secondNum+" = "+(firstNum-secondNum));
            System.out.println(firstNum+" x "+secondNum+" = "+(firstNum*secondNum));
            System.out.println(firstNum+" / "+secondNum+" = "+(firstNum/secondNum));
            System.out.println(firstNum+" mod "+secondNum+" = "+(firstNum%secondNum));

        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
    public static void multiplayer (int num ) throws Exception{

        for (int i = 1; i <=10 ; i++) {
            System.out.println(num+" x "+i+" = "+(num*i));

        }

    }
    public static void circle (double radius){
        try {


        if (radius<=0){
            throw new Exception("enter 1 or higher number");
        }

        System.out.println("Perimeter is = "+(2*Math.PI*radius));
        System.out.println("Area is = "+ (Math.PI*(radius*radius)));
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

    }
    public static void average () throws Exception{
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the count of numbers:");
        int count = input.nextInt();
        double sum =0;
        for (int i = 0; i <count ; i++) {
            System.out.println("Enter an integer:");
            int num = input.nextInt();
            sum+=num;

        }
        System.out.println("The average is: "+(sum/count));

    }
    public static void isEqual(int firstNum ,int secondNum , int thirdNum ){

        try {
        if ((firstNum+secondNum)==thirdNum) {
            System.out.println("The result is true ");
        }else throw  new Exception("The result is false");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
    public static void isEven(int num ){
        try {

            if ((num % 2) == 0) {
                System.out.println("The number is Even");
            } else throw new Exception("The number is odd");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

    }
    public static void comber (int firstNum , int  secondNum){
        try {
            if (firstNum == secondNum) {
                throw new Exception(firstNum + " == " + secondNum+"\n"+firstNum + " <= " + secondNum+"\n"+firstNum + " >= " + secondNum);
            } else if (firstNum < secondNum) {

                throw new Exception(firstNum + " != " + secondNum+"\n"+firstNum + " < " + secondNum+"\n"+firstNum + " <= " + secondNum);
            } else {

                throw new Exception(firstNum + " != " + secondNum+"\n"+firstNum + " > " + secondNum+"\n"+firstNum + " >= " + secondNum);

            }
        }catch (Exception e ){
            System.out.println(e.getMessage());
        }
    }
    public static void  isforEqual (int first,int second , int third , int fourth ){
        String output="Numbers are not equal!" ;
        try {
        if(first==second){
            if (second==third){
                if(third==fourth){

                        throw new Exception("Numbers are  equal!" );


                }
            }
        } System.out.println(output);

    } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    public static void whatNumIs(int num ){
        try {


            if (num > 0) {
                throw new Exception("Numbers are  positive!");
            } else if (num == 0) {
                throw new Exception("Numbers are  zero!");

            }
            throw new Exception("Numbers are  negative !");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    public static void counter(){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a numbers : ");

        int positive = 0 ;
        int zero = 0 ;
        int negatives = 0 ;
        boolean check = false;

        while (!check){
            try {
                int num = input.nextInt();


                if (num > 0) {
                    throw new Exception("positive");
                } else if (num == 0) {
                    throw new Exception("zero");
                } else if (num == -1) {
                    throw new Exception("stop");
                } else {
                    throw new Exception("negative");
                }

            } catch (Exception e){

                String message = e.getMessage();

                if (message.equals("positive")) {
                    positive++;
                } else if (message.equals("zero")) {
                    zero++;
                } else if (message.equals("negative")) {
                    negatives++;
                } else if (message.equals("stop")) {
                    check = true;
                }
            }
        }
        System.out.println(positive+" positive\n"+zero+" zero\n"+negatives+" negatives");
    }


    public static void largerSmaller() {
        Scanner input = new Scanner(System.in);
        int max = 0;
        int min = 0;
        boolean isFirstNumber = true;

        System.out.println("Note: Enter -99999999 to stop.");

        while (true) {
            System.out.print("Enter the number: ");
            int num = input.nextInt();

            if (num == -99999999) {
                break;
            }

            try {
                if (isFirstNumber) {
                    throw new Exception("first");
                }
                else if (num > max) {
                    throw new Exception("newmax");
                }
                else if (num < min) {
                    throw new Exception("newmin");
                }
                else {
                    throw new Exception("normal");
                }
            }
            catch (Exception e) {
                String result = e.getMessage();

                switch (result) {
                    case "first":
                        max = num;
                        min = num;
                        isFirstNumber = false;
                        break;
                    case "newmax":
                        max = num;
                        break;
                    case "newmin":
                        min = num;
                        break;
                    case "normal":

                        break;
                }
            }
        }

        System.out.println("\nThe large number : " + max);
        System.out.println("The small number : " + min);

        input.close();
    }
    public static void countLetters() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter String:");
        String text = input.nextLine();
        int counter = 0;

        for (int i = 0; i < text.length(); i++) {
            try {
                char c = text.charAt(i);


                if (c == 'a' || c == 'A') {
                    throw new Exception("found");
                }

            } catch (Exception e) {

                if (e.getMessage().equals("found")) {
                    counter++;
                }
            }
        }
        System.out.println("Number of a's:" + counter);
    }
}