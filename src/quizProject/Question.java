package quizProject;

import java.util.ArrayList;

public class Question {
	
	public String qText;
	public String qAnswer;
	public ArrayList <String> options = new ArrayList<>();
	
	public Question (String question, String answer,String inc1,String inc2, String inc3) {
		qText= question;
		qAnswer=answer;
		options.add(answer);
		options.add(inc1);
		options.add(inc2);
		options.add(inc3);
	}
	
	public String getQuestion() {
		return qText;
	}
	public String getAnswer() {
		return qAnswer;
	}
	
}
