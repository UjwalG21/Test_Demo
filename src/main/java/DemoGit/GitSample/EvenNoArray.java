package DemoGit.GitSample;

public class EvenNoArray {

	public static void main(String[] args) {

		int a[] = { 10, 20, 30, 40, 54, 29, 78, 287, 35 };

		int n = a.length;

		for (int i = 0; i < n; i++) {
			if (a[i] % 2 == 0) {
				System.out.println("EvenNo" + " " + a[i]);
			} else {
				System.out.println("OddNo" + " " + a[i]);
			}
		}
	}
}
