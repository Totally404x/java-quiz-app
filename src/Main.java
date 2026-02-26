public class Main {
	public static void main(String[] args) {
		Question q1=new Question("What is Java?", new String[]{"Programming Language", "Forest", "Attack Helicopter", "None"},0);
		Question q2=new Question("Who is Donald Trump?", new String[]{"Duck", "Fruit", "President of USA", "None"},2);
		Question q3=new Question("When was Java created?", new String[]{"1947", "1995", "2026", "None"},1);
		Question q4=new Question("What is the collective name of a group of Unicorns? ", new String[]{"School", "Herd", "Sparkle", "Blessing"},3);
		Question q5=new Question("How much do you rate this quiz?", new String[]{"1", "2", "3", "4","5"},4);
		Question[] questions={q1,q2,q3,q4,q5};
		Quiz quiz=new Quiz(questions);
		quiz.start();
	}
}
		