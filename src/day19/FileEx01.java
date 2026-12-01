package day19;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class FileEx01 {

	public static void main(String[] args) throws IOException {
		// writer.txt 를 읽어들여 map 저장
		// 명단 출력 / 합계/ 평균 출력
		// 점수가 80점 이상인 학생 명단 출력 => 인원수 몇명인지 출력
		
		BufferedReader br = new BufferedReader(new FileReader("writer.txt"));
		
		Map<String, Integer> map = new HashMap<>();
		
		int sum = 0;
		
		while(true) {
			String line = br.readLine();
			if(line == null) {
				break;
			}
			
			// String substring , split
//			String name = line.substring(0, line.indexOf(","));
//			int score = Integer.parseInt(line.substring(line.indexOf(",")+1));
//			map.put(name, score);
			
			String[] str = line.split(",");
			map.put(str[0], Integer.parseInt(str[1]));
		}
		
		System.out.println(map);
		
		for(String key : map.keySet()) {
			System.out.println(key+":"+map.get(key));
			sum += map.get(key);
		}
		System.out.println("합계:"+sum +" / 평균:"+((double)sum/map.size()));
		
		System.out.println("성적우수자");
		int count=0;
		for(String key : map.keySet()) {
			if(map.get(key) >= 80) {
				count++;
				System.out.println(key+" : "+map.get(key));
			}
			
		}
		System.out.println("성적우수자 : "+ count);
		
		Map<String, Integer> result = map.entrySet().stream()
			.filter(n -> n.getValue() >= 80)
			.collect(Collectors.toMap(
					k -> k.getKey(), 
					v->v.getValue()
			));
		System.out.println(result);
		
		
		br.close();
		

	}

}
