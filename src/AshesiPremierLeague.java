import java.util.Scanner;

public class AshesiPremierLeague {
    public static void main(String[] args) {
        String name;
        int age;
        float weight;
        float height;
        int JerseyNumber;

        Scanner input = new Scanner(System.in);
        System.out.print("Enter your name: ");
        name = input.nextLine();
        System.out.print("Enter your age: ");
        age = input.nextInt();
        System.out.print("Enter your weight: ");


        weight = input.nextFloat();
        System.out.print("Enter your height: ");
        height = input.nextFloat();
        System.out.print("Enter your JerseyNumber: ");
        JerseyNumber = input.nextInt();

        System.out.println("name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Weight: " + weight);
        System.out.println("Height: " + height);
        System.out.println("JerseyNumber: " + JerseyNumber);


        //Increment and Decrement Operators

        age++;
        System.out.println("Updated age Information");
        System.out.println("Age: " + age);


        //decrease JerseyNumber
        JerseyNumber--;
        System.out.println("Updated JerseyNumber: " + JerseyNumber);

        //Boolean Expressions and Logical Operators
        age = 25;
        weight = 45;

        boolean Iseligible =(age >= 18) && (age <= 35) && (weight < 90);
        System.out.println("Eligibility: " + Iseligible);

        boolean notEligible =! Iseligible;
        System.out.println("Not Eligible: " + notEligible);


        // Selection Statements
        // Categorizing players by age

        String category;

        if (age < 20){
            category = "Rising Star";}
        else if (age >= 20 && age <= 30){
            category = "Prime Player";}
        else{
            category = "Veteran";
        }
        System.out.println("Category: " + category);

        // Switch Cases
        String position = "";
        switch (JerseyNumber) {
            case 1:
                position = "GoalKeeper";
                break;
            case 2:
                position = "Defender";
                break;
            case 3:
                position = "Defender";
                break;
            case 4:
                position = "Defender";
                break;
            case 5:
                position = "Defender";
                break;
            case 6:
                position = "Defensive Midfielder";
                break;
            case 7:
                position = "Winger";
                break;
            case 8:
                position = "Midfielder";
                break;
            case 9:
                position = "Striker";
                break;
            case 10:
                position = "PlayMaker";
                break;
            default:
                position = "Unknown Player Position";
                break;
        }

            System.out.println("Jersey Number: " + JerseyNumber + " Position: " + position);

            System.out.println("1 = GoalKeeper");
            System.out.println("2 = Defender");
            System.out.println("3 = Defender");
            System.out.println("4 = Defender");
            System.out.println("5 = Defender");
            System.out.println("6 = Defensive Midfielder");
            System.out.println("7 = Winger");
            System.out.println("8 = Midfielder");
            System.out.println("9 = Striker");
            System.out.println("10 = PlayMaker");

            //Grouped Cases

            switch (JerseyNumber) {
                case 1:
                    System.out.println("GoalKeeper");
                    break;
                case 2:
                case 3:
                case 4:
                case 5:
                    System.out.println("Defender");
                    break;
                case 6:
                    System.out.println("Defensive Midfielder");
                    break;
                case 7:
                case 11:
                    System.out.println("Winger");
                    break;
                case 8:
                    System.out.println("Midfielder");
                    break;
                case 9:
                    System.out.println("Striker");
                case 10:
                    System.out.println("PlayMaker");
                    break;
                default:
                    System.out.println("Unknown Player Position");
                    break;
            }

                // Nested ifs

                String category2 = "Prime Player";
                weight = 76;
                String Inlineup;

                if (category2.equals("Prime Player")) {
                    if (weight < 80) {
                        Inlineup = "In starting lineup";
                    } else {
                        Inlineup = "On Bench";
                    }
                    System.out.println("Line up Decision: " + Inlineup);


                    // Eligibility Test
                    boolean Eligible = true;
                    String Decision = Eligible ? "Play" : "Rest";
                    System.out.println("Final Decision: " + Decision);


                }
            }
        }