import java.io.*;
import java.util.*;

public class Main {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int K = Integer.parseInt(st.nextToken());
		
		st = new StringTokenizer(br.readLine());
		String table = st.nextToken();
		
		char[] hp = new char[N];
		for (int i=0; i<N; i++) {
			hp[i] = table.charAt(i);
		}
		
		int cnt = 0;
		for (int i=0; i<N; i++) {
			if (hp[i] == 'P') {
				int start = Math.max(i - K, 0);
				int end = Math.min(i + K, N-1);
				
				for (int j=start; j<=end; j++) {
					if (hp[j] == 'H') {
						cnt++;
						hp[j] = 'O';
						break;
					}
				}
			}
		}
		
		System.out.println(cnt);
	}
}
