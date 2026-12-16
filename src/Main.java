import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {
    static void main (String[] args) {
        boolean gameRunning = true;

        String filePath = "src/words.txt";
        ArrayList<String> words = new ArrayList<>();

        try(BufferedReader reader = new BufferedReader(new FileReader(filePath))){
            String line;
            while((line = reader.readLine()) != null){
                words.add(line.trim());
            }
        }
        catch(FileNotFoundException e){
            System.out.println("Could not find file");
        }
        catch(IOException e){
            System.out.println("Something went wrong");
        }

        Scanner scanner = new Scanner(System.in);

        while(gameRunning){
            Random random = new Random();

            String word = words.get(random.nextInt(words.size()));

            ArrayList<Character> wordState = new ArrayList<>();
            int wrongGuesses = 0;
            ArrayList<Character> wrongChar = new ArrayList<>();

            for (int i = 0; i < word.length(); i++) {
                wordState.add('_');
            }

            System.out.println("************************");
            System.out.println("Welcome to Java Hangman!");
            System.out.println("************************");

            while (wrongGuesses < 6) {

                System.out.print(getHangmanArt(wrongGuesses));

                System.out.print("Word: ");

                for (char c : wordState) {
                    System.out.print(c + " ");
                }
                System.out.println();
                if (!(wrongChar.isEmpty())) {
                    System.out.print("Wrong guesses: ");
                    for (char c : wrongChar) {
                        System.out.print(c + " ");
                    }
                    System.out.println();
                }

                System.out.print("Guess a letter: ");
                char guess = scanner.next().toLowerCase().charAt(0);
                scanner.nextLine();
                System.out.println();

                if (!Character.isLetter(guess)) {
                    System.out.println(guess + " is not a letter\n");
                } else if (word.indexOf(guess) >= 0) {
                    System.out.println("Correct guess!\n");

                    for (int i = 0; i < word.length(); i++) {
                        if (word.charAt(i) == guess) {
                            wordState.set(i, guess);
                        }
                    }

                    if (!wordState.contains('_')) {
                        System.out.println(getHangmanArt(wrongGuesses));
                        System.out.println("YOU WIN!");
                        System.out.println("The word was: " + word);
                        break;
                    }
                } else if (wrongChar.contains(guess)) {
                    System.out.println("You already guessed " + guess + "\n");
                } else {
                    wrongGuesses++;
                    wrongChar.add(guess);
                    System.out.println("Wrong guess\n");
                }
            }

            if (wrongGuesses >= 6) {
                System.out.println(getHangmanArt(wrongGuesses));
                System.out.println("GAME OVER!");
                System.out.println("The word was: " + word);
            }

            boolean replayChoiceTaken = false;

            while(!replayChoiceTaken) {
                System.out.println();
                System.out.print("Play again? (y/n): ");
                String playAgain = scanner.nextLine().toLowerCase();
                System.out.println();

                switch(playAgain){
                    case "y" -> replayChoiceTaken = true;
                    case "n" -> {
                        replayChoiceTaken = true;
                        gameRunning = false;
                    }
                    default -> System.out.println("Invalid Input");
                }
            }
        }
        scanner.close();
    }
    static String getHangmanArt(int wrongGuesses) {
        return switch (wrongGuesses){
            case 0 -> """
                       _____
                       |   |
                       |
                       |
                       |
                       |
                      """;
            case 1 -> """
                       _____
                       |   |
                       |   O
                       |
                       |
                       |
                      """;
            case 2 -> """
                       _____
                       |   |
                       |   O
                       |   |
                       |
                       |
                      """;
            case 3 -> """
                       _____
                       |   |
                       |   O
                       |  /|
                       |
                       |
                      """;
            case 4 -> """
                       _____
                       |   |
                       |   O
                       |  /|\\
                       |
                       |
                      """;
            case 5 -> """
                       _____
                       |   |
                       |   O
                       |  /|\\
                       |  /
                       |
                      """;
            case 6 -> """
                       _____
                       |   |
                       |   O
                       |  /|\\
                       |  / \\
                       |
                      """;
            default -> "";
        };
    }
}