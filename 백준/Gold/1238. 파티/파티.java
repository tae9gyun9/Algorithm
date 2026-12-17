import java.io.*;
import java.util.*;

public class Main {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
	
		int N = Integer.parseInt(st.nextToken());  // 마을
		int M = Integer.parseInt(st.nextToken());  // 단방향 도로들
		int X = Integer.parseInt(st.nextToken());  // 파티를 벌이는 장소
		
		ArrayList<ArrayList<Pos>> homeToParty = new ArrayList<>();
		ArrayList<ArrayList<Pos>> partyToHome = new ArrayList<>();
		
		for (int i=0; i<=N; i++) {
			homeToParty.add(new ArrayList<>());
			partyToHome.add(new ArrayList<>());
		}
		
		for (int i=0; i<M; i++) {
			st = new StringTokenizer(br.readLine());
			int start = Integer.parseInt(st.nextToken());
			int end = Integer.parseInt(st.nextToken());
			int dist = Integer.parseInt(st.nextToken());
			
			homeToParty.get(start).add(new Pos(end, dist));
			partyToHome.get(end).add(new Pos(start, dist));
		}
		
		int[] homeToPartyMaxDist = dijkstra(N, X, homeToParty);
		int[] partyToHomeMaxDist = dijkstra(N, X, partyToHome);
		
		int maxDist = 0;
		for (int i=1; i<=N; i++) {
			if (i == X) {
				continue;
			}
			
			if (homeToPartyMaxDist[i] + partyToHomeMaxDist[i] > maxDist) {
				maxDist = homeToPartyMaxDist[i] + partyToHomeMaxDist[i];
			}
		}
		
		System.out.println(maxDist);
	}
	
	static class Pos {
		int node;
		int dist;
		
		public Pos (int node, int dist) {
			this.node = node;
			this.dist = dist;
		}
	}
	
	static int[] dijkstra(int N, int startNode, ArrayList<ArrayList<Pos>> graph) {
		
		PriorityQueue<Pos> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.dist, b.dist));
		pq.offer(new Pos(startNode, 0));
		
		int[] dists = new int[N+1];
		for (int i=0; i<=N; i++) {
			dists[i] = Integer.MAX_VALUE;
		}
		
		while (!pq.isEmpty()) {
			Pos cPos = pq.poll();
			int curNode = cPos.node;
			int curDist = cPos.dist;
			
			if (curDist > dists[curNode]) {
				continue;
			}
			
			for (Pos nPos : graph.get(curNode)) {
				int nextNode = nPos.node;
				int nextDist = curDist + nPos.dist;
				
				if (dists[nextNode] > nextDist) {
					dists[nextNode] = nextDist;
					pq.offer(new Pos(nextNode, nextDist));
				}
			}
		}
		
		return dists;
	}
}
