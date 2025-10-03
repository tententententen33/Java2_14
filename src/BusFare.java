import java.util.Scanner;
public class BusFare {
	public static void main(String[] args) {
		BusCalc bus = new BusCalc();
		Scanner sc = new Scanner(System.in);
		System.out.println("年齢を入力してください");
		int age = Integer.parseInt(sc.nextLine());
		System.out.println("距離を入力してください");
		double distance = Double.parseDouble(sc.nextLine());
		
		bus.yen(age, distance);
		
		sc.close();
	}
}
