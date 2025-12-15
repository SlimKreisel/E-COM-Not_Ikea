public class Lotto4 {
    private String playername;
    private String num1,num2,num3, num4;
    private String playAgainAnswer;



    public String confirmNumbers(){
        return "numberok";
    }


    public String checkplayer(){
        if(playAgainAnswer.equalsIgnoreCase("Yes"))
            return "playAgain";
        else
            return "dontPlayAgain";
    }

    public String getPlayAgainAnswer() {
        return playAgainAnswer;
    }

    public void setPlayAgainAnswer(String playAgainAnswer) {
        this.playAgainAnswer = playAgainAnswer;
    }
    public String getNum1() {
        return num1;
    }

    public void setNum1(String num1) {
        this.num1 = num1;
    }

    public String getNum2() {
        return num2;
    }

    public void setNum2(String num2) {
        this.num2 = num2;
    }

    public String getNum3() {
        return num3;
    }

    public void setNum3(String num3) {
        this.num3 = num3;
    }

    public String getNum4() {
        return num4;
    }

    public void setNum4(String num4) {
        this.num4 = num4;
    }

    public String getPlayername() {
        return playername;
    }

    public void setPlayername(String playername) {
        this.playername = playername;
    }
}
