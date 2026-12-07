package Objects;

import java.util.Arrays;

public class GuessedWord {
    private char[] hiddenWord;
    private char[] actualWord;


    public GuessedWord(String word){

        hiddenWord = new char[word.length()];
        actualWord = word.toLowerCase().toCharArray();

        System.out.println("Both arrays hiddenWord and actualWord were created with length " + actualWord.length);
    System.out.println();
        for(int i = 0; i < word.length(); i++){
            char current = Character.toLowerCase(word.charAt(i));

            if(current == ' ') {
                hiddenWord[i] = ' ';
            }else{
                hiddenWord[i] = '_';
            }
        }

    }

    private void setLetter(int position, char letter) {
        hiddenWord[position]=letter;
    }

    public boolean setALetter (char letter){
        //If the user entered something other than a character, return false
        if(!Character.isLetter(letter)){
            return false;
        }

        boolean found = false;

        for (int c = 0; c < actualWord.length; c ++){
            if(actualWord[c]==letter){
                found = true;
                setLetter(c, letter);
            }
        }
        return found;
    }

    public boolean checkWin(){
        return Arrays.equals(actualWord, hiddenWord);
    }

    public String getHiddenWord() {
        return new String(hiddenWord);
    }
    public String getActualWord() {
        return new String(actualWord);
    }

}
