public class Average {
	public int calculate(int[] arr) {
		int avg = 0;
		for(int i : arr) {
			avg += i;
		}
		return avg/arr.length;
	}
	
}