import java.util.Scanner;
public class Quiz {
	Question[] questions;
	int score = 0;
	public Quiz(Question[] questions) {
		this.questions= questions;
	}
	public void start() {
		Scanner sc= new Scanner(System.in);
		for(int i=0;i<questions.length;i++) {
			Question q= questions[i];
			System.out.println(q.questionText);
			for(int j=0;j<q.options.length;j++) {
				System.out.println((j+1) + ". " + q.options[j]);
			}
			int answer= sc.nextInt();
			if(answer < 1 || answer > q.options.length){
    		System.out.println("Invalid choice!");
    		continue;
			}
			if(answer-1==q.correctAnswer) {
				System.out.println("Correct!  +2");
				score+=2;
				}
			else if(i==1 && answer-1==0) {
				System.out.println("Incorrect, but you do get a point for that answer!");
				score++;
			}
			else if(i==4) {
				System.out.println("How dare you give this a bad rating? Instant -10 for you!");
				score-=10;
			}
			}
			System.out.println("Final Score: " + score+"/10");
		}
	}
				