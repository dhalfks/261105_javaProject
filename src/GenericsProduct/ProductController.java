package GenericsProduct;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class ProductController  {
	//1.메뉴추가 | 2.메뉴보기 | 3.제품주문 | 4.주문내역보기
	private Scanner scan;
	// 메뉴저장리스트
	private List<Product<String, Integer>> menuList = new ArrayList<>();
	
	// 주문저장리스트
	private List<Order<String, Integer>> orderList = new ArrayList<>();
	
	public ProductController(Scanner scan) {
		this.scan = scan;
		addMenu();
	}
	
	public void addMenu() {
		// 기본 메뉴 추가
		menuList.add(new Product<String, Integer>("김밥",2000));
		menuList.add(new Product<String, Integer>("라면",3000));
		menuList.add(new Product<String, Integer>("떡볶이",3500));
		menuList.add(new Product<String, Integer>("음료수",2000));
	}

	public void run() {
		// TODO Auto-generated method stub
		int number = 0;
		while(true) {
			
			try {
				System.out.println("1.메뉴추가 | 2.메뉴보기 | "
						+ "3.제품주문 | 4.주문내역보기 | 5.종료");
				System.out.println("선택>");
				
				number = scan.nextInt();
				
				if(number == 5) {
					System.out.println("종료!!");
					break;
				}
				
				switch(number) {
				case 1: insertMenu(); break;
				case 2: printMenu(); break;
				case 3: orderPick(); break;
				case 4: orderPrint(); break;
				default: throw new RuntimeException("잘못된 메뉴입니다.");
				}
				
			} catch (InputMismatchException e) {
				// TODO: handle exception
				System.out.println("입력타입이 잘못되었습니다.");
				scan.nextLine();
				
			} catch(Exception e) {
				System.out.println(e.getMessage());
				scan.nextLine();
			}
			
		}
		
	}

	private void orderPrint() {
		// TODO Auto-generated method stub
		int cnt = 0;
		System.out.println("--주문내역보기--");
		for(Order<String, Integer> o : orderList) {
			cnt++;
			System.out.print(cnt+". ");
			o.print();
		}
		
	}

	private void orderPick() {
		// 제품주문
		// 번호로 주문 번호 => 번호-1 => index
		printMenu();
		System.out.println("주문번호>");
		int no = scan.nextInt();
		System.out.println("수량>");
		int count = scan.nextInt();
		
		// 기존에 메뉴가 존재한다면... 수량만 추가
		Order<String, Integer> p2 = 
				new Order<String, Integer>(menuList.get(no-1).getMenu());
		
		int orderIndex = this.orderList.indexOf(p2);
		//System.out.println(orderIndex);
		if(orderIndex != -1) {
			// 기존 메뉴 가져오기 => 수량을 가져와서 => 추가수량을 더하고 => 다시 수량을 set(계산)
			int addCount = orderList.get(orderIndex).getCount() + count;
			orderList.get(orderIndex).setCount(addCount);
			System.out.println("추가주문완료!!");
 			return;
		}
		
		// 없다면 다 추가.
		Product<String, Integer> p = menuList.get(no-1); // 내가 주문한 메뉴, 가격
		Order<String, Integer> o = new Order<String, Integer>(p, count);
		//orderList.add(new Order<String, Integer>(p, count));
		orderList.add(o);
		System.out.println("주문완료!!");
	}

	private void printMenu() {
		// 메뉴보기
		int cnt = 0;
		System.out.println("--메뉴보기--");
		for(Product<String, Integer> p : menuList) {
			cnt++;
			System.out.println(cnt+". "+p);
		}
		
	}

	private void insertMenu() {
		// 메뉴추가
		System.out.println("메뉴명>");
		String menu = scan.next();
		System.out.println("가격>");
		int price = scan.nextInt();
		
		//menuList에 같은 메뉴가 있으면 등록X
		if(menuList.contains(new Product<String, Integer>(menu))) {
			System.out.println("이미 있는 메뉴입니다.");
			return;
		}
		
		// 같은 메뉴가 없다면...
		menuList.add(new Product<String, Integer>(menu, price));
		System.out.println("메뉴추가완료!!");
	}
	
	

}
