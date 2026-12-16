import java.io.*;
import java.util.*;

public class Main {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int V = Integer.parseInt(st.nextToken());
		int E = Integer.parseInt(st.nextToken());
		
		st = new StringTokenizer(br.readLine());
		int startNode = Integer.parseInt(st.nextToken());
		
		List<ArrayList<Pos>> graph = new ArrayList<>();
		for (int i=0; i<=V; i++) {
			graph.add(new ArrayList<>());
		}
		
		for (int i=0; i<E; i++) {
			st = new StringTokenizer(br.readLine());
			int start = Integer.parseInt(st.nextToken());
			int end = Integer.parseInt(st.nextToken());
			int dist = Integer.parseInt(st.nextToken());
			
			graph.get(start).add(new Pos(end, dist));
		}
		
		int[] dists = new int[V+1];
		for (int i=1; i<=V; i++) {
			dists[i] = Integer.MAX_VALUE;
		}
		
		PriorityQueue<Pos> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.dist, b.dist));
		pq.offer(new Pos(startNode, 0));  // 시작점
		dists[startNode] = 0;  // 시작점 자신은 0으로 출력
		
		while (!pq.isEmpty()) {
			Pos cPos = pq.poll();
			int curNode = cPos.node;
			int curDist = cPos.dist;
			
			for (Pos nPos : graph.get(curNode)) {
				int nextNode = nPos.node;
				int nextDist = nPos.dist;
				
				if (dists[nextNode] > curDist + nextDist) {
					dists[nextNode] = curDist + nextDist;
					pq.offer(new Pos(nextNode, curDist + nextDist));
				}
			}
		}
		
		for (int i=1; i<=V; i++) {
			if (dists[i] == Integer.MAX_VALUE) {
				System.out.println("INF");
			} else {
				System.out.println(dists[i]);
			}
		}
	}
	
	
	static class Pos {
		int node;
		int dist;
		
		public Pos(int node, int dist) {
			this.node = node;
			this.dist = dist;
		}
	}
}
