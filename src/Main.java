import Objects.GuessedWord;

//Takes a file, counts the line and return the number of lines, 0 if none.
public int countLines(Scanner file) {
    int count = 0;
    while (file.hasNextLine()) {
        file.nextLine();
        count++;
    }
    return count;
}

//Picking a random movie from the file
public String pickRandomMovie(String filename) throws IOException {

    System.out.println("Entered pickRandomMovie");
    File myFile = new File(filename);
    Scanner fileScan = new Scanner(myFile);

    int numLines = countLines(fileScan);

    fileScan.close();
    System.out.println("Number of lines of the file " + numLines);

    //Throws exception if the file is empty, number of line is 0
    if (numLines == 0) {
        throw new IllegalArgumentException("File opened was empty, please check the content inside.");
    }

    //Generate a number between the first and last line in the file(0 to numLines - 1)
    int randomNumberLine = (int) (Math.random() * numLines);

    String movieName = "";

    //Open a scanner on top of the file
    Scanner readScan = new Scanner(myFile);

    for (int i = 0; i <= randomNumberLine; i++) {
        if (readScan.hasNextLine()) {
            movieName = readScan.nextLine();
        }
    }

    readScan.close();
    return movieName;
}

//Alternative way to select a random movie from the file: Reservoir Sampling
public String pickRandomMovieReservoirSampling(String filename) throws Exception{
    String selectedMovie = null;
    int count =0;

    try(BufferedReader reader = new BufferedReader(new FileReader(filename))){
        String line;

        while((line = reader.readLine()) != null){
            if(line.isBlank()){
                continue;
            }
            count++;
            if(new Random().nextInt(count) == 0){
                selectedMovie = line;
            }
        }

        if (selectedMovie == null) {
            throw new IllegalArgumentException("Movie file is empty");
        }
    }
    return selectedMovie;
    /*Random random = new Random();
    String movie = movies.get(random.nextInt(movies.size()));*/
}

public void main(String[] args) {
    try {
        String movie = pickRandomMovie("movies.txt");

        //Creating an object of the word before guessed
        GuessedWord objectWord = new GuessedWord(movie);

        Scanner sc = new Scanner(System.in);
        char letter = ' ';

        //Initial point
        int remainingLives = 10;

        //Retain all letters that were already entered
        Set<Character> guessedLetters = new HashSet<>();


        while (remainingLives != 0) {
            System.out.println(objectWord.getHiddenWord());

            System.out.println("Enter a letter ");
            letter = sc.nextLine().charAt(0);
            if (!guessedLetters.add(letter)){
                System.out.println("You already guessed that letter!");
                continue;
            }

            //Validate whether the user entered a single character
            //            if (letter.length() != 1 || !Character.isLetter(letter.charAt(0))) {
            //
            //                System.out.println("Please enter a single letter.");
            //                continue;
            //
            //            }

            if (objectWord.setALetter(letter)) {
                System.out.println("Good guess!");
                if (objectWord.checkWin()) {
                    System.out.println("You Won!");
                    break;
                }
            } else {
                remainingLives--;
                System.out.println("Bad guess, -1 pts, points remaining: " + remainingLives);
            }
            System.out.println();
        }

        if (remainingLives == 0) {
            System.out.println("You are out of life point");
            System.out.println("The word was " + objectWord.getActualWord());
        }
    } catch (Exception e) {
        System.out.println("Error while reading form the file: " + e.getMessage());
    }


}