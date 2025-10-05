package Lab_1;

import java.util.ArrayList;

public class StudentAnswerSheet {
    private ArrayList<String> answer;
    public String name;
    private double score;
    StudentAnswerSheet(String name, ArrayList<String> answer){
        this.name = name;
        this.answer = answer;
        this.score = 0;
    }

    public String getName(){
        return this.name;
    }

//    public double getScore(ArrayList<String> key){
//        for(var i = 0; i <key.size(); i++){
//            if(this.answer.get(i) == key.get(i)){
//                this.score+=1;
//            }
//            else if(this.answer.get(i)=="?"){
//                continue;
//            }
//            else{
//                this.score-=0.5;
//            }
//
//        }
//        return this.score;
//
//    }


}