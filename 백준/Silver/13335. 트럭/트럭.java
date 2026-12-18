import java.io.*;
import java.util.*;

public class Main {
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int n = Integer.parseInt(st.nextToken());  // 트럭 개수
		int w = Integer.parseInt(st.nextToken());  // 트럭을 수용할 수 있는 다리 길이
		int l = Integer.parseInt(st.nextToken());  // 다리 위에 올라갈 수 있는 트럭의 무게
		
		st = new StringTokenizer(br.readLine());
		int[] truck = new int[n];
		for (int i=0; i<n; i++) {
			truck[i] = Integer.parseInt(st.nextToken());
		}
		
		Deque<Integer> bridge = new ArrayDeque<>();
		
		int curTruck = 0;
		int curWeight = 0;
		int cntTotal = 0;
		
		while (curTruck < n) {
			// 다리 길이만큼 건너야하는 로직이 없음
			
			if (bridge.size() >= w) {
				curWeight -= bridge.poll();
			}
		
			int nextWeight = curWeight + truck[curTruck]; 
			
			if (nextWeight <= l) {  // 다음 무게를 추가했을 때 무게가 안넘는다면
				bridge.offer(truck[curTruck]);
				curWeight += truck[curTruck];
				curTruck++;
			} else {  // 다음 무게를 추가했을 때 무게가 넘는다면
				bridge.offer(0);
			}	
			
			cntTotal++;
		}
		
//		System.out.println(bridge);
		
		if (!bridge.isEmpty()) {
			cntTotal += w;
		}
		
		System.out.println(cntTotal);
		
	}

}
