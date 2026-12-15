import java.io.*;
import java.util.*;

public class Main {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		
		long[] dist = new long[N-1];
		long[] city = new long[N];
		
		st = new StringTokenizer(br.readLine());
		for (int i=0; i<N-1; i++) {
			dist[i] = Integer.parseInt(st.nextToken());
		}
		
		st = new StringTokenizer(br.readLine());
		for (int i=0; i<N; i++) {
			city[i] = Integer.parseInt(st.nextToken());
		}
		
		long start = city[0];
		long totalDist = 0;
		long totalCost = 0;

		for (int i=0; i<N-1; i++) { // 0 1
			// city[i]가 다음 city보다 크거나 같다면 갱신 큰 city부터 다시 시작
			if (start >= city[i+1]) { //
				if (totalDist == 0) {
					totalCost += dist[i] * start;
				} else {
					totalCost += (dist[i] + totalDist) * start;
					totalDist = 0;
				}
				
				start = city[i+1];
			}
			// city[i]가 다음 city보다 작으면 거리(km)만 플러스
			else {  // 
				totalDist += dist[i];
			}
		}
		
		if (totalDist > 0) {
			totalCost += totalDist * start;
		}
		
		System.out.println(totalCost);
	}
}
