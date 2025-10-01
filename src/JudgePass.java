import java.util.Scanner;

public class JudgePass {

	public static void main(String[] args) {
		
		String correctPass = "123456";
		
		
		Scanner scanner = new Scanner(System.in);
		Warning warning = new Warning();
		
		while(true) {
			warning.showPassCaution();
			
			System.out.println("パスワードを入力してください：");
			String input =  scanner.nextLine();
			
			if(input.equals(correctPass)) {
				System.out.println("ログイン成功しました");
				break;
			}else {
				warning.showFailPass();
			}
		}
		scanner.close();
	}

}
