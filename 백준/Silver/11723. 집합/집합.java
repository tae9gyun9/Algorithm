import java.io.*;
import java.util.*;

public class Main {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		StringBuilder sb = new StringBuilder();
		
		int M = Integer.parseInt(st.nextToken());
		
		Set<Integer> set = new HashSet<>();
		
		for (int i=0; i<M; i++) {
			st = new StringTokenizer(br.readLine());
			
			String operation = st.nextToken();
			
			if (operation.equals("add")) {
				int num = Integer.parseInt(st.nextToken());	
				set.add(num);
			} else if (operation.equals("remove")) {
				int num = Integer.parseInt(st.nextToken());
				set.remove(num);
			} else if (operation.equals("check")) {
				int num = Integer.parseInt(st.nextToken());
				if (set.contains(num)) {
					sb.append(1).append("\n");
				} else {
					sb.append(0).append("\n");
				}
			} else if (operation.equals("toggle") ) {
				int num = Integer.parseInt(st.nextToken());
				if (set.contains(num)) {
					set.remove(num);
				} else {
					set.add(num);
				}
			} else if (operation.equals("all")) {
				set.clear();
				for (int j=1; j<21; j++) {
					set.add(j);
				}
			} else if (operation.equals("empty")) {
				set.clear();
			}
		}
		
		System.out.println(sb);
	}
}