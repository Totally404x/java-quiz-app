import java.util.Scanner;
public class Quiz {
	Question[] questions;
	int score = 0;
	int late=0;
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
			long StartT=System.currentTimeMillis();
			int answer= sc.nextInt();
			long EndT=System.currentTimeMillis();
			if(EndT-StartT>5000) {
				if(late==0) {
				System.out.println("Faster mate! You ain't getting no points for this one..");
				late++;
				continue;
				}
				else if(late==1) {
				System.out.println("Late again? Is 5 seconds really not enough?!");
				late++;
				continue;
				}
				else if(late==2) {
				System.out.println("3rd time.. You just lost 6 points, you might as well just quit.");
				late++;
				continue;
				}
				else {
				System.out.println("There's no more hope my Friend, you already lost the quiz.");
				late++;
				continue;
				}
			}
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
				