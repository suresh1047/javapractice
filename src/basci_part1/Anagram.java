package basci_part1;
import java.util.Arrays;
import java.util.Scanner;

public class Anagram {
	static boolean isAnagram(String a, String b) {
		// Complete the function
		if(a.length() != b.length()) {
			return false;
			}
		char[] charA = a.toLowerCase().toCharArray();
		char[] charB = b.toLowerCase().toCharArray();
		Arrays.sort(charA);
		Arrays.sort(charB);
		return Arrays.equals(charA, charB);
	}
	
//	static boolean isAnagram(String a, String b) {
//		char[] charA = a.toLowerCase().toCharArray();
//		char[] charB = b.toLowerCase().toCharArray();
//		Arrays.sort(charA);
//		Arrays.sort(charB);
//		for(int i = 0; i < a.length(); i++)
//			try {
//				if(Character.toUpperCase(charA[i]) != Character.toLowerCase(charB[i])) return false;
//			}catch(Exception e) {
//				return false;
//			}	
//		return true;
//		
//	   }
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		System.out.println("enter string: ");
		String a = scan.next();
		String b = scan.next();
		scan.close();
//		boolean ret1 = isAnagram1(a, b);
		boolean ret = isAnagram(a,b);
		System.out.println((ret) ? "Anagrams" : "Not Anagrams");
	}

}
