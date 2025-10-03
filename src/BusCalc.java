
public class BusCalc {
	void  yen(int age,double dis) {
		if (age < 6) {
			System.out.println("0円");
		}else if (age < 12) {
			System.out.println(((dis * 100) / 2) + "円");
		}else if (age >= 65) {
			double kin = dis * 100 -150;
			if (kin < 0) {
				kin = 0;
				System.out.println(kin + "円");
			}
		}else {
			System.out.println((dis * 100) + "円");
		}
	}
}
