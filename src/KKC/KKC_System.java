// v1.0 - 기본 장비 관리 기능 완성
// 2026.09.14

// v1.1 - 장비 상태 관리 추가
// 2026.09.16

// v1.2 - 호구 구성 및 수리 이력 관리 기능 완성
// 2026.09.27


package KKC;

import java.util.Scanner;
import Equipment.Equipment_Manager;

import java.util.InputMismatchException;
public class KKC_System {
	Scanner scanner = new Scanner(System.in);
	private  KKC_Member_Manager memberManager;
	private Equipment_Manager equipmentManager;
	
	int answer;
	
	public void getMenu() {
		while (true) {
		System.out.println();
		System.out.println("            Member Management");
		System.out.println("            Equipment Management");
		System.out.println();
		System.out.print("choice... 1(Member) | 2(Equipment) | 3(Close) >>");
		
		try {
		answer = scanner.nextInt();
		}
		catch (InputMismatchException e) {
			System.out.println();
			System.out.println("잘못된 입력입니다.");
			System.out.println("다시 입력하세요.");
			scanner.nextLine();
			continue;
		}
		
		scanner.nextLine();
		
		if(answer == 1) {
			while (true) {
			System.out.println();
			System.out.println("            View member list");
			System.out.println("            Register as a new member");
			System.out.println("            Find member information");
			System.out.println("            Delete member information");
			System.out.print("choice... 1(View List) | 2(Register) | 3(Find) | 4(Delete) | 5(Back)>>");
			try {
			answer = scanner.nextInt();
			}
			catch (InputMismatchException e) {
				System.out.println();
				System.out.println("잘못된 입력입니다.");
				System.out.println("다시 입력하세요.");
				scanner.nextLine();
				continue;
			}
			
			scanner.nextLine();
			
			if(answer == 1) {
				System.out.println("등록된 총 부원은 "+memberManager.getMemberList().size()+"명 입니다.");
				System.out.println("            부원 목록");
				System.out.println();
				memberManager.showMemberList();
				System.out.print("Enter to back...");
				scanner.nextLine();
				continue;
			}
			
			else if(answer == 2) {
				System.out.println("부원 등록을 시작합니다.");
				System.out.print("이름 >>");
				String name = scanner.nextLine();
				System.out.print("성별 >>");
				String gender = scanner.nextLine();
				System.out.print("학번 >>");
				String studentID = scanner.nextLine();
				System.out.print("전화번호 >>");
				String phone = scanner.nextLine();
				
				memberManager.addMember(name, gender, studentID, phone);
				System.out.print("Enter to back...");
				scanner.nextLine();
				continue;
			}
			
			else if(answer == 3) {
				System.out.println("등록된 부원 정보를 찾습니다.");
				System.out.print("찾을 부원의 학번을 입력하세요 >>");
				String studentID = scanner.nextLine();
				System.out.println();
				memberManager.findMember(studentID);
				System.out.print("Enter to back...");
				scanner.nextLine();
				continue;
			}
			
			else if(answer == 4) {
				System.out.println("등록된 부원 정보를 삭제합니다.");
				System.out.print("삭제할 부원의 학번을 입력하세요 >>");
				String studentID = scanner.nextLine();
				KKC_Member findMember = memberManager.findMember(studentID);
				
				if(findMember == null) {
					System.out.print("Enter to back...");
					scanner.nextLine();
					continue;
				}
				
				while (true) {
				System.out.print("위의 부원의 정보를 삭제하시겠습니까? (Y/N)");
				String YesOrNo = scanner.nextLine();
				if(YesOrNo.equals("y") || YesOrNo.equals("Y")) {
					memberManager.deleteMember(findMember);
					for(int i=0; i<equipmentManager.getHoguList().size(); i++) {
						if(equipmentManager.getHoguList().get(i).getMember() == findMember) {
							equipmentManager.deleteHogu(equipmentManager.getHoguList().get(i).getNumber());
							i--;
						}
					}
					
					for(int i=0; i<equipmentManager.getShinaiList().size(); i++) {
						if(equipmentManager.getShinaiList().get(i).getMember() == findMember) {
							equipmentManager.deleteShinai(equipmentManager.getShinaiList().get(i).getNumber());
							i--;
						}
					}
					
					equipmentManager.deleteRepairUser(findMember);
					
					break;
				}
				
				else if(YesOrNo.equals("n") || YesOrNo.equals("N")){
					System.out.println("부원 삭제를 취소하였습니다.");
					break;
				}
				
				else {
					System.out.println();
					System.out.println("잘못된 입력입니다.");
					System.out.println("다시 입력하세요.");
					continue;
				}
				}
				System.out.print("Enter to back...");
				scanner.nextLine();
				continue;
			}
			
			else if(answer == 5) {
				break;
			}
			
			else {
				System.out.println();
				System.out.println("잘못된 입력입니다.");
				System.out.println("다시 입력하세요.");
				continue;
			}
			}
			
		}
		
		else if(answer == 2) {
			while (true) {
				System.out.println();
				System.out.println("            View Equipment list");
				System.out.println("            Register new equipment");
				System.out.println("            Equipment User Registration/Change");
				System.out.println("            Hogu Component Replacement");
				System.out.println("            Change equipment status");
				System.out.println("            Find equipment information");
				System.out.println("            Delete equipment information");
				System.out.println("            Equipment Repair History");
				System.out.print("choice... 1(View List) | 2(Equipment Register) | 3(User Register/Change) | 4(Hogu Component Replacement) | ５(Changer Status) | ６(Find) | ７(Delete) | ８(Repair History) | ９(Back) >>");
				
				try {
				answer = scanner.nextInt();
				}
				catch (InputMismatchException e) {
					System.out.println();
					System.out.println("잘못된 입력입니다.");
					System.out.println("다시 입력하세요.");
					scanner.nextLine();
					continue;
				}
				scanner.nextLine();
				
				if(answer == 1) { //view list
					boolean running = true;
					while(running) {
						System.out.print("어떤 장비를 보시겠습니까 (죽도 / 호구 / 호면 / 호완 / 갑 / 갑상 / 도복)>>");
						String EquipmentType = scanner.nextLine();
						switch (EquipmentType) {
						case "죽도" : {
							if(equipmentManager.getShinaiList().size() == 0) {
								System.out.println("현재 등록되어 있는 죽도가 없습니다.");
								break;
							}
							
							System.out.println("현재 " + equipmentManager.getShinaiList().size() + "개의 죽도가 등록되어 있습니다.");
							System.out.println();
							equipmentManager.showShinaiList();
							System.out.println("*****************************************");
							break; }
						
						case "호구" : {
							if(equipmentManager.getHoguList().size() == 0) {
								System.out.println("현재 등록되어 있는 호구가 없습니다.");
								break;
							}
							
							System.out.println("현재 " + equipmentManager.getHoguList().size() + "개의 호구가 등록되어 있습니다.");
							System.out.println();
							equipmentManager.showHoguList();
							System.out.println("*****************************************");
							break; }
							
						case "호면" : {
							if(equipmentManager.getHomenList().size() == 0) {
								System.out.println("현재 등록되어 있는 호면이 없습니다.");
								break;
							}
							
							System.out.println("현재 " + equipmentManager.getHomenList().size() + "개의 호면이 등록되어 있습니다.");
							System.out.println();
							equipmentManager.showHomenList();
							System.out.println("*****************************************");
							break; }
							
						case "호완" : {
							if(equipmentManager.getHowanList().size() == 0) {
								System.out.println("현재 등록되어 있는 호완이 없습니다.");
								break;
							}
							
							System.out.println("현재 " + equipmentManager.getHowanList().size() + "개의 호완이 등록되어 있습니다.");
							System.out.println();
							equipmentManager.showHowanList();
							System.out.println("*****************************************");
							break; }
							
						case "갑" : {
							if(equipmentManager.getGapList().size() == 0) {
								System.out.println("현재 등록되어 있는 갑이 없습니다.");
								break;
							}
							
							System.out.println("현재 " + equipmentManager.getGapList().size() + "개의 갑이 등록되어 있습니다.");
							System.out.println();
							equipmentManager.showGapList();
							System.out.println("*****************************************");
							break; }
							
						
						case "갑상" : {
							if(equipmentManager.getGapsangList().size() == 0) {
								System.out.println("현재 등록되어 있는 갑상이 없습니다.");
								break;
							}
							
							System.out.println("현재 " + equipmentManager.getGapsangList().size() + "개의 갑상이 등록되어 있습니다.");
							System.out.println();
							equipmentManager.showGapsangList();
							System.out.println("*****************************************");
							break; }
						
						case "도복" : {
							if(equipmentManager.getDobokList().size() == 0) {
								System.out.println("현재 등록되어 있는 도복이 없습니다.");
								break;
							}
							
							System.out.println("현재 " + equipmentManager.getDobokList().size() + "개의 도복이 등록되어 있습니다.");
							System.out.println();
							equipmentManager.showDobokList();
							System.out.println("*****************************************");
							break; }
						
						case "종료" : {
							running = false;
							break;}
							
						default :
							System.out.println("잘못된 입력입니다. 다시 입력하세요.");
						} 
					}
					System.out.print("Enter to back...");
					scanner.nextLine();
					continue;
				}
				
				else if(answer == 2) { //Equipment Register
					System.out.println("장비 등록을 시작합니다.");
					System.out.println("등록할 장비 종류를 입력하세요 (죽도 / 호구 / 호면 / 호완 / 갑 / 갑상 / 도복)>>");
					String EquipmentType = scanner.nextLine();
					switch (EquipmentType) {
					case "죽도" : {
						if(equipmentManager.getShinaiList().size() != 0) {
							System.out.println("등록할 장비 번호는 "+ equipmentManager.getNowShinaiNumber() +" 입니다."); }
							
							else {System.out.println("첫 장비 등록입니다. 장비번호는 1 입니다.");}
							
							System.out.print("등록일 >>");
							String date = scanner.nextLine();
							while (true) {
							System.out.print("이용자 학번 (없다면 Enter)>>");
							String studentID = scanner.nextLine();
							if(studentID.isEmpty()) {
								equipmentManager.addShinai(date); 
								break;
							}
							else {
								KKC_Member setMember = memberManager.findMember(studentID);
								System.out.println();
								if(setMember != null) {
									equipmentManager.addShinai(setMember, date);
									break;
								}
								
								else {
									continue;
								}
							}
							
							} 
							break;
					}
							
					case "호구" : {
						int setHomenNumber;
						int setHowanNumber;
						int setGapNumber;
						int setGapsangNumber;
						
						if(equipmentManager.getHoguList().size() != 0) {
							System.out.println("등록할 장비 번호는 "+ equipmentManager.getNowHoguNumber() +" 입니다."); }
							
							else {System.out.println("첫 장비 등록입니다. 장비번호는 1 입니다.");}
							
							while (true) {
								System.out.print("등록할 호면번호 >>");
								setHomenNumber = scanner.nextInt();
								scanner.nextLine();
								if(equipmentManager.findHomen(setHomenNumber) == null) {
									System.out.println("찾을 수 없습니다. 장비번호를 확인하세요.");
									continue;
								}
								else
									break;
								}
							
							while (true) {
								System.out.print("등록할 호완번호 >>");
								setHowanNumber = scanner.nextInt();
								scanner.nextLine();
								if(equipmentManager.findHowan(setHowanNumber) == null) {
									System.out.println("찾을 수 없습니다. 장비번호를 확인하세요.");
									continue;
								}
								else
									break;
								}
							
							while (true) {
								System.out.print("등록할 갑번호 >>");
								setGapNumber = scanner.nextInt();
								scanner.nextLine();
								if(equipmentManager.findGap(setGapNumber) == null) {
									System.out.println("찾을 수 없습니다. 장비번호를 확인하세요.");
									continue;
								}
								else
									break;
								}
							
							while (true) {
								System.out.print("등록할 갑상번호 >>");
								setGapsangNumber = scanner.nextInt();
								scanner.nextLine();
								if(equipmentManager.findGapsang(setGapsangNumber) == null) {
									System.out.println("찾을 수 없습니다. 장비번호를 확인하세요.");
									continue;
								}
								else
									break;
								}
							
							while (true) {
							scanner.nextLine();
							System.out.print("이용자 학번>>");
							String studentID = scanner.nextLine();
							KKC_Member setMember = memberManager.findMember(studentID);
							System.out.println();
							if(setMember != null) {
								equipmentManager.addHogu(equipmentManager.findHomen(setHomenNumber), equipmentManager.findHowan(setHowanNumber), equipmentManager.findGap(setGapNumber), equipmentManager.findGapsang(setGapsangNumber), setMember);
								break;
							}
								
								else {
									continue;
								}
							}
							
							break;
					}
					
					case "호면" : {
						if(equipmentManager.getHomenList().size() != 0) {
							System.out.println("등록할 장비 번호는 "+ equipmentManager.getNowHomenNumber() +" 입니다."); }
							
							else {System.out.println("첫 장비 등록입니다. 장비번호는 1 입니다.");}
							
							System.out.print("등록일 >>");
							String date = scanner.nextLine();
							
							equipmentManager.addHomen(date);
							
							break;
					}
					

					case "호완" : {
						if(equipmentManager.getHowanList().size() != 0) {
							System.out.println("등록할 장비 번호는 "+ equipmentManager.getNowHowanNumber() +" 입니다."); }
							
							else {System.out.println("첫 장비 등록입니다. 장비번호는 1 입니다.");}
							
							System.out.print("등록일 >>");
							String date = scanner.nextLine();
							
							equipmentManager.addHowan(date);
							
							break;
						
					}
					

					case "갑" : {
						if(equipmentManager.getGapList().size() != 0) {
							System.out.println("등록할 장비 번호는 "+ equipmentManager.getNowGapNumber() +" 입니다."); }
							
							else {System.out.println("첫 장비 등록입니다. 장비번호는 1 입니다.");}
							
							System.out.print("등록일 >>");
							String date = scanner.nextLine();
							
							equipmentManager.addGap(date);
							
							break;
						
					}
					

					case "갑상" : {
						if(equipmentManager.getGapsangList().size() != 0) {
							System.out.println("등록할 장비 번호는 "+ equipmentManager.getNowGapsangNumber() +" 입니다."); }
							
							else {System.out.println("첫 장비 등록입니다. 장비번호는 1 입니다.");}
					
							System.out.print("등록일 >>");
							String date = scanner.nextLine();
							
							equipmentManager.addGapsang(date);
							
							break;
						
					}
					

					case "도복" : {
						if(equipmentManager.getDobokList().size() != 0) {
							System.out.println("등록할 장비 번호는 "+ equipmentManager.getNowDobokNumber() +" 입니다."); }
							
							else {System.out.println("첫 장비 등록입니다. 장비번호는 1 입니다.");}
							
							
							System.out.print("등록일 >>");
							String date = scanner.nextLine();
							
							equipmentManager.addDobok(date);
							
							break;
						
					}
					

					case "종료" : {
						break;
					}
					
					default :
						System.out.println("잘못된 입력입니다.");
					
				}
					
					System.out.print("Enter to back...");
					scanner.nextLine();
					continue;
				}
				
				else if(answer == 3) { //User Register or Change
					
					while (true) {
						System.out.println();
						System.out.println("            Equipment User Registration/Change");
						System.out.println("            Equipment User Registration");
						System.out.println("            Equipment User Change");
						System.out.print("choice... 1(User Registration) | 2(User Change) | 3(Back) >>");
						
						try {
						answer = scanner.nextInt();
						}
						catch (InputMismatchException e) {
							System.out.println();
							System.out.println("잘못된 입력입니다.");
							System.out.println("다시 입력하세요.");
							scanner.nextLine();
							continue;
						}
						scanner.nextLine();
						break;
					}
					if(answer == 1) {
					System.out.println("죽도 이용자를 등록합니다.");
					while (true) {
					System.out.print("이용자 미등록 죽도 목록을 보시겠습니까? (Y/N) >>");
					String YesOrNo = scanner.nextLine();
					
					if(YesOrNo.equals("y") || YesOrNo.equals("Y")) {
						System.out.println("현재 이용자 미등록 장비는 "+equipmentManager.getShinaiNullUserCount()+"개 입니다.");
						System.out.println("            미등록 장비 목록");
						System.out.println();
						equipmentManager.showShinaiNullUserList();
						System.out.print("Enter to continue...");
						scanner.nextLine();
						break;
					}
					
					else if(YesOrNo.equals("n") || YesOrNo.equals("N"))
						break;
					
					else {
						System.out.println();
						System.out.println("잘못된 입력입니다.");
						System.out.println("다시 입력하세요.");
						continue;
					}
					
					}
					
					if(equipmentManager.getShinaiNullUserCount() == 0) {
						System.out.println("현재 모든 장비 이용자가 등록되어 있습니다.");
						System.out.print("Enter to back...");
						scanner.nextLine();
						continue;
					}
					
					System.out.print("등록할 장비 번호를 입력하세요 >>");
					String checkN = scanner.next();
					scanner.nextLine();
					
					if(checkN.equals("취소")) {
						System.out.println("이용자 등록을 종료합니다.");
						System.out.println("Enter to back...");
						scanner.nextLine();
						continue;
					}
					
					int number;
					
					try {
						number = Integer.valueOf(checkN);
					}
					catch (NumberFormatException e) {
						System.out.println("잘못된 입력입니다. 다시 입력하세요.");
						continue;
					}
					
					
					while (true) {
					System.out.print("등록할 사용자의 학번을 입력하세요 >>");
					String studentID = scanner.nextLine();
					KKC_Member member = memberManager.findMember(studentID); 
					if(member == null) {
						continue;
					}
					else {
						equipmentManager.setEquipment_User("죽도", number, member);
						break;
						}
					}
					
					System.out.print("Enter to back...");
					scanner.nextLine();
					continue;
					}
					
					else if(answer == 2) {
						
						String StudentID;
						int number;
						int count = 0;
						boolean okey1 = false;
						boolean okey2 = false;
						
						System.out.println("장비 이용자를 변경합니다.");
						System.out.print("변경할 장비 종류를 입력하세요 (죽도 / 호구) >>");
						String EquipmentType = scanner.nextLine();
						switch (EquipmentType) {
						case "죽도" : {
							while (true) {
								System.out.print("변경할 장비 번호를 입력하세요 >>");
								String checkN = scanner.next();
								scanner.nextLine();
								
								if(checkN.equals("취소")) {
									System.out.println("이용자 등록을 종료합니다.");
									System.out.println("Enter to back...");
									scanner.nextLine();
									continue;
								}
								
								try {
									number = Integer.valueOf(checkN);
								}
								catch (NumberFormatException e) {
									System.out.println("잘못된 입력입니다. 다시 입력하세요.");
									continue;
								}
								
							
								if(equipmentManager.findShinai(number) == null) {
									++count;
									if(count == 3) {
										System.out.println("장비를 찾을 수 없습니다. 장비 이용자 변경을 종료합니다.");
										break;
									}
									
									else {
									System.out.println("장비를 찾을 수 없습니다. 장비 번호를 확인하세요. 3번 틀릴 시 종료합니다. 현재 "+ count);
									continue; 
									}
								}
								
								else {
									okey1 = true;
									break;
								}
								
							}
							
								if(okey1 == false)
									break;
								
								while (true) {
								System.out.print("변경할 이용자의 학번를 입력하세요 >>");
								StudentID = scanner.nextLine();
								
								if(StudentID.equals("취소")) {
									break;
								}
								
								if(memberManager.findMemberNoComment(StudentID) == null) {
									System.out.println("이용자를 찾을 수 없습니다. 학번을 확인하세요.");
									continue;
								}
								
								else {
									okey2 = true;
									break;
								}
								
								}
								
								if(okey2 == false)
									break;
								
								equipmentManager.setEquipment_User(EquipmentType, number, memberManager.findMemberNoComment(StudentID));
								
								
								System.out.println("변경 완료");
								equipmentManager.showShinai(number);
								break;
							
							} 
						
							
						
						
						case "호구" : {
							while (true) {
								System.out.print("변경할 장비 번호를 입력하세요 >>");
								String checkN = scanner.next();
								scanner.nextLine();
								
								if(checkN.equals("취소")) {
									System.out.println("이용자 등록을 종료합니다.");
									System.out.println("Enter to back...");
									scanner.nextLine();
									continue;
								}
								
								try {
									number = Integer.valueOf(checkN);
								}
								catch (NumberFormatException e) {
									System.out.println("잘못된 입력입니다. 다시 입력하세요.");
									continue;
								}
								
								if(equipmentManager.findHogu(number) == null) {
									++count;
									if(count == 3) {
										System.out.println("장비를 찾을 수 없습니다. 장비 이용자 변경을 종료합니다.");
										break;
									}
									
									else {
									System.out.println("장비를 찾을 수 없습니다. 장비 번호를 확인하세요. 3번 틀릴 시 종료합니다. 현재 "+ count);
									continue; 
									}
								}
								
								else {
									okey1 = true;
									break;
								}
								
							}
							
								if(okey1 == false)
									break;
								
								while (true) {
								System.out.print("변경할 이용자의 학번를 입력하세요 >>");
								StudentID = scanner.nextLine();
								
								if(StudentID.equals("취소")) {
									break;
								}
								
								if(memberManager.findMemberNoComment(StudentID) == null) {
									System.out.println("이용자를 찾을 수 없습니다. 학번을 확인하세요.");
									continue;
								}
								
								else {
									okey2 = true;
									break;
								}
								
								}
								
								if(okey2 == false)
									break;
								
								equipmentManager.setEquipment_User(EquipmentType, number, memberManager.findMemberNoComment(StudentID));
								
								
								System.out.println("변경 완료");
								equipmentManager.showHogu(number);
								break;
					
						}
						
						case "종료" : {
							break;
						}
						
						default :
							System.out.println("잘못된 입력입니다.");
						
						
						}
						
						System.out.print("Enter to back...");
						scanner.nextLine();
						continue;
						
					}
						
						
					
					else if(answer == 3)
						break;
					
					else {
						System.out.println();
						System.out.println("잘못된 입력입니다.");
						System.out.println("다시 입력하세요.");
						continue;
					}
					
				}
				
				else if(answer == 4) { // Hogu Component Replacement
					int setHogu_Number, setEquipment_Number;
					String setPart;
					System.out.println("등록된 호구 구성을 변경합니다.");
					while (true) {
						System.out.print("변경할 호구 번호를 입력하세요 >>");
						setHogu_Number = scanner.nextInt();
						scanner.nextLine();
						
						if(equipmentManager.findHogu(setHogu_Number) == null) {
							System.out.println("장비를 찾을 수 없습니다. 다시 입력하세요.");
							continue;
						}
						
						else
							break;
					}
					
					while (true) {
						System.out.print("변경할 장비 부위를 입력하세요(호면 / 호완 / 갑 / 갑상) >>");
						setPart = scanner.nextLine();
						
						if(setPart.equals("호면") || setPart.equals("호완") || setPart.equals("갑") || setPart.equals("갑상"))
							break;
						
						else {
							System.out.println("잘못된 입력입니다. 다시 입력하세요.");
							continue;
						}
					}
					
					System.out.print("변경할 " + setPart + " 번호를 입력하세요 >>");
					setEquipment_Number = scanner.nextInt();
					scanner.nextLine();
					
					equipmentManager.setHogu(setHogu_Number, setPart, setEquipment_Number);
				
					scanner.nextLine();
					System.out.print("Enter to back...");
					scanner.nextLine();
					continue;
									
				}
				
				
				
				else if(answer == 5) { // Changer Status
					System.out.println("장비 상태를 변경합니다.");
					System.out.print("변경할 장비 종류를 입력하세요 (죽도 / 호면 / 호완 / 갑 / 갑상) >>");
					String EquipmentType = scanner.nextLine();
					String part, statusType;
					int number;
					switch (EquipmentType) {
					case "죽도" : {
						while (true) {
							System.out.print("변경할 장비 번호를 입력하세요 >>");
							String checkN = scanner.next();
							scanner.nextLine();
							
							if(checkN.equals("취소")) {
								System.out.println("장비 상태 변경을 종료합니다.");
								System.out.println("Enter to back...");
								scanner.nextLine();
								continue;
							}
							
							try {
								number = Integer.valueOf(checkN);
							}
							catch (NumberFormatException e) {
								System.out.println("잘못된 입력입니다. 다시 입력하세요.");
								continue;
							}
						 	
						 	if(equipmentManager.findShinai(number) == null) {
								System.out.println("장비를 찾을 수 없습니다. 장비 번호를 확인하세요.");
								continue;
							}
						 	
						 	break;
						 	
						}
						 	
						while (true) {
						 	System.out.println("| 선혁 | 선고무 | 중혁 | 병혁 | 등줄 | 코등이 | 코등이 받침 |");
						 	System.out.print("변경할 장비 부위를 선택하세요>>");
						 	part = scanner.nextLine();
						 	
						 	if(part.equals("선혁") || part.equals("선고무") || part.equals("중혁") || part.equals("병혁")
						 	|| part.equals("등줄") || part.equals("코등이") || part.equals("코등이 받침")) {
						 		break;
						 	}
						 	
						 	else {
						 		System.out.println("잘못된 입력입니다. 다시 입력하세요.");
						 		continue;
						 	}
						 	
						}
						
						while (true) {
						 	System.out.println("| 사용가능 | 수리필요 | 수리불가능 | 폐기 |");
						 	System.out.print("지정할 상태를 입력하세요 >>");
						 	statusType = scanner.nextLine();
						 
						 	if(statusType.equals("사용가능") || statusType.equals("수리필요") 
						 	|| statusType.equals("수리불가능") || statusType.equals("폐기")) {
						 		break;
						 	}
						 	
						 	else {
						 		System.out.println("잘못된 입력입니다. 다시 입력하세요.");
						 		continue;
						 	}
			
						}
						
						equipmentManager.setShinai_Status(number, part, statusType);
						System.out.println("변경 완료");
						equipmentManager.showShinai(number);
						break;
					}
					
					case "호면" : {
						while (true) {
							System.out.print("변경할 장비 번호를 입력하세요 >>");
							String checkN = scanner.next();
							scanner.nextLine();
							
							if(checkN.equals("취소")) {
								System.out.println("장비 상태 변경을 종료합니다.");
								System.out.println("Enter to back...");
								scanner.nextLine();
								continue;
							}
							
							try {
								number = Integer.valueOf(checkN);
							}
							catch (NumberFormatException e) {
								System.out.println("잘못된 입력입니다. 다시 입력하세요.");
								continue;
							}
						 	
						 	if(equipmentManager.findHomen(number) == null) {
								System.out.println("장비를 찾을 수 없습니다. 장비 번호를 확인하세요.");
								continue;
							}
						 	
						 	break;
						 	
						}
						
						while (true) {
						 	System.out.println("| 사용가능 | 수리필요 | 수리불가능 | 폐기 |");
						 	System.out.print("지정할 상태를 입력하세요 >>");
						 	statusType = scanner.nextLine();
						 
						 	if(statusType.equals("사용가능") || statusType.equals("수리필요") 
						 	|| statusType.equals("수리불가능") || statusType.equals("폐기")) {
						 		break;
						 	}
						 	
						 	else {
						 		System.out.println("잘못된 입력입니다. 다시 입력하세요.");
						 		continue;
						 	}
			
						}
						
						equipmentManager.setHomen_Status(number, statusType);
						System.out.println("변경 완료");
						equipmentManager.showHomen(number);
						break;
						
					}
					

					case "호완" : {
						while (true) {
							System.out.print("변경할 장비 번호를 입력하세요 >>");
							String checkN = scanner.next();
							scanner.nextLine();
							
							if(checkN.equals("취소")) {
								System.out.println("장비 상태 변경을 종료합니다.");
								System.out.println("Enter to back...");
								scanner.nextLine();
								continue;
							}
							
							try {
								number = Integer.valueOf(checkN);
							}
							catch (NumberFormatException e) {
								System.out.println("잘못된 입력입니다. 다시 입력하세요.");
								continue;
							}
						 	
						 	if(equipmentManager.findHowan(number) == null) {
								System.out.println("장비를 찾을 수 없습니다. 장비 번호를 확인하세요.");
								continue;
							}
						 	
						 	break;
						 	
						}
						
						while (true) {
						 	System.out.println("| 사용가능 | 수리필요 | 수리불가능 | 폐기 |");
						 	System.out.print("지정할 상태를 입력하세요 >>");
						 	statusType = scanner.nextLine();
						 
						 	if(statusType.equals("사용가능") || statusType.equals("수리필요") 
						 	|| statusType.equals("수리불가능") || statusType.equals("폐기")) {
						 		break;
						 	}
						 	
						 	else {
						 		System.out.println("잘못된 입력입니다. 다시 입력하세요.");
						 		continue;
						 	}
			
						}
						
						equipmentManager.setHowan_Status(number, statusType);
						System.out.println("변경 완료");
						equipmentManager.showHowan(number);
						break;
						
					}
					

					case "갑" : {
						while (true) {
							System.out.print("변경할 장비 번호를 입력하세요 >>");
							String checkN = scanner.next();
							scanner.nextLine();
							
							if(checkN.equals("취소")) {
								System.out.println("장비 상태 변경을 종료합니다.");
								System.out.println("Enter to back...");
								scanner.nextLine();
								continue;
							}
							
							try {
								number = Integer.valueOf(checkN);
							}
							catch (NumberFormatException e) {
								System.out.println("잘못된 입력입니다. 다시 입력하세요.");
								continue;
							}
						 	
						 	if(equipmentManager.findGap(number) == null) {
								System.out.println("장비를 찾을 수 없습니다. 장비 번호를 확인하세요.");
								continue;
							}
						 	
						 	break;
						 	
						}
						
						while (true) {
						 	System.out.println("| 사용가능 | 수리필요 | 수리불가능 | 폐기 |");
						 	System.out.print("지정할 상태를 입력하세요 >>");
						 	statusType = scanner.nextLine();
						 
						 	if(statusType.equals("사용가능") || statusType.equals("수리필요") 
						 	|| statusType.equals("수리불가능") || statusType.equals("폐기")) {
						 		break;
						 	}
						 	
						 	else {
						 		System.out.println("잘못된 입력입니다. 다시 입력하세요.");
						 		continue;
						 	}
			
						}
						
						equipmentManager.setGap_Status(number, statusType);
						System.out.println("변경 완료");
						equipmentManager.showGap(number);
						break;
						
					}
					

					case "갑상" : {
						while (true) {
							System.out.print("변경할 장비 번호를 입력하세요 >>");
							String checkN = scanner.next();
							scanner.nextLine();
							
							if(checkN.equals("취소")) {
								System.out.println("장비 상태 변경을 종료합니다.");
								System.out.println("Enter to back...");
								scanner.nextLine();
								continue;
							}
							
							try {
								number = Integer.valueOf(checkN);
							}
							catch (NumberFormatException e) {
								System.out.println("잘못된 입력입니다. 다시 입력하세요.");
								continue;
							}
						 	
						 	if(equipmentManager.findGapsang(number) == null) {
								System.out.println("장비를 찾을 수 없습니다. 장비 번호를 확인하세요.");
								continue;
							}
						 	
						 	break;
						 	
						}
						
						while (true) {
						 	System.out.println("| 사용가능 | 수리필요 | 수리불가능 | 폐기 |");
						 	System.out.print("지정할 상태를 입력하세요 >>");
						 	statusType = scanner.nextLine();
						 
						 	if(statusType.equals("사용가능") || statusType.equals("수리필요") 
						 	|| statusType.equals("수리불가능") || statusType.equals("폐기")) {
						 		break;
						 	}
						 	
						 	else {
						 		System.out.println("잘못된 입력입니다. 다시 입력하세요.");
						 		continue;
						 	}
			
						}
						
						equipmentManager.setGapsang_Status(number, statusType);
						System.out.println("변경 완료");
						equipmentManager.showGapsang(number);
						break;
						
					}
					

					case "종료" : {
						break;
					}
					
					default :
						System.out.println("잘못된 입력입니다.");
					
					
					}
					
					System.out.print("Enter to back...");
					scanner.nextLine();
					continue;
					
				}
				
				else if(answer == 6) { //Find Equipment
					
					String EquipmentType;
					int number = 0;
					
					System.out.println("등록된 장비 정보를 찾습니다.");
					while(true) {
						System.out.print("찾을 장비 종류를 입력하세요 (죽도 / 호구 / 호면 / 호완 / 갑 / 갑상) >>");
						EquipmentType = scanner.nextLine();
						
						if(!EquipmentType.equals("죽도") && !EquipmentType.equals("호구") && !EquipmentType.equals("호면") && !EquipmentType.equals("호완") && !EquipmentType.equals("갑")
								&& !EquipmentType.equals("갑상")) {
							System.out.println("잘못된 입력입니다. 다시 입력해주세요.");
							continue;
						}
						else break;
					}
					
					switch (EquipmentType) {
					case "죽도" : {
						while (true) {
							System.out.print("찾을 장비 번호를 입력하세요>>");
								
								String checkN = scanner.next();
								scanner.nextLine();
								
								if(checkN.equals("취소")) {
									break;
								}
								
								try {
									number = Integer.valueOf(checkN);
								}
								catch (NumberFormatException e) {
									System.out.println("잘못된 입력입니다. 다시 입력하세요.");
									continue;
								}
								break;
							}
						
						if(number == 0) {
							System.out.println("장비 검색을 종료합니다.");
							System.out.println("Enter to back...");
							scanner.nextLine();
							break;
						}
							
						if(equipmentManager.findShinai(number) != null) {
							equipmentManager.showShinai(number);
						}
						
						else
							System.out.println("등록된 장비가 없습니다.");
						
						System.out.print("Enter to back...");
						scanner.nextLine();
						break;
						
					}
				
					case "호구" : {
						while (true) {
							System.out.print("찾을 장비 번호를 입력하세요>>");

							String checkN = scanner.next();
							scanner.nextLine();
							
							if(checkN.equals("취소")) {
								break;
							}
							
							try {
								number = Integer.valueOf(checkN);
							}
							catch (NumberFormatException e) {
								System.out.println("잘못된 입력입니다. 다시 입력하세요.");
								continue;
							}
							break;
						}
					
					if(number == 0) {
						System.out.println("장비 검색을 종료합니다.");
						System.out.println("Enter to back...");
						scanner.nextLine();
						break;
					}
						if(equipmentManager.findHogu(number) != null) {
							equipmentManager.showHogu(number);
						}
						
						else
							System.out.println("등록된 장비가 없습니다.");
						
						System.out.print("Enter to back...");
						scanner.nextLine();
						break;
						
						
					}

					case "호면" : {
						while (true) {
							System.out.print("찾을 장비 번호를 입력하세요>>");

							String checkN = scanner.next();
							scanner.nextLine();
							
							if(checkN.equals("취소")) {
								break;
							}
							
							try {
								number = Integer.valueOf(checkN);
							}
							catch (NumberFormatException e) {
								System.out.println("잘못된 입력입니다. 다시 입력하세요.");
								continue;
							}
							break;
						}
					
					if(number == 0) {
						System.out.println("장비 검색을 종료합니다.");
						System.out.println("Enter to back...");
						scanner.nextLine();
						break;
					}
					
						if(equipmentManager.findHomen(number) != null) {
							equipmentManager.showHomen(number);
						}
						
						else
							System.out.println("등록된 장비가 없습니다.");
						
						System.out.print("Enter to back...");
						scanner.nextLine();
						break;
						
						
					}

					case "호완" : {
						while (true) {
							System.out.print("찾을 장비 번호를 입력하세요>>");

							String checkN = scanner.next();
							scanner.nextLine();
							
							if(checkN.equals("취소")) {
								break;
							}
							
							try {
								number = Integer.valueOf(checkN);
							}
							catch (NumberFormatException e) {
								System.out.println("잘못된 입력입니다. 다시 입력하세요.");
								continue;
							}
							break;
						}
					
					if(number == 0) {
						System.out.println("장비 검색을 종료합니다.");
						System.out.println("Enter to back...");
						scanner.nextLine();
						break;
					}
					
						if(equipmentManager.findHowan(number) != null) {
							equipmentManager.showHowan(number);
						}
						
						else
							System.out.println("등록된 장비가 없습니다.");
						
						System.out.print("Enter to back...");
						scanner.nextLine();
						break;
						
						
						
					}

					case "갑" : {
						while (true) {
							System.out.print("찾을 장비 번호를 입력하세요>>");

							String checkN = scanner.next();
							scanner.nextLine();
							
							if(checkN.equals("취소")) {
								break;
							}
							
							try {
								number = Integer.valueOf(checkN);
							}
							catch (NumberFormatException e) {
								System.out.println("잘못된 입력입니다. 다시 입력하세요.");
								continue;
							}
							break;
						}
					
					if(number == 0) {
						System.out.println("장비 검색을 종료합니다.");
						System.out.println("Enter to back...");
						scanner.nextLine();
						break;
					}
					
						if(equipmentManager.findGap(number) != null) {
							equipmentManager.showGap(number);
						}
						
						else
							System.out.println("등록된 장비가 없습니다.");
						
						System.out.print("Enter to back...");
						scanner.nextLine();
						break;
						
						
						
					}

					case "갑상" : {
						while (true) {
							System.out.print("찾을 장비 번호를 입력하세요>>");

							String checkN = scanner.next();
							scanner.nextLine();
							
							if(checkN.equals("취소")) {
								break;
							}
							
							try {
								number = Integer.valueOf(checkN);
							}
							catch (NumberFormatException e) {
								System.out.println("잘못된 입력입니다. 다시 입력하세요.");
								continue;
							}
							break;
						}
					
					if(number == 0) {
						System.out.println("장비 검색을 종료합니다.");
						System.out.println("Enter to back...");
						scanner.nextLine();
						break;
					}
					
						if(equipmentManager.findGapsang(number) != null) {
							equipmentManager.showGapsang(number);
						}
						
						else
							System.out.println("등록된 장비가 없습니다.");
						
						System.out.print("Enter to back...");
						scanner.nextLine();
						break;
						
						
					}
				
					case "종료" : {
						System.out.print("Enter to back...");
						scanner.nextLine();
						break;
					}
					
					}
	
 				}
				
				else if(answer == 7) { //Delete Equipment
					String EquipmentType;
					int number;
					
					System.out.println("등록된 장비 정보를 삭제합니다.");
					System.out.print("삭제할 장비 종류를 입력하세요 (죽도 / 호구 / 호면 / 호완 / 갑 / 갑상 / 도복) >>");
					EquipmentType = scanner.nextLine();
					
					switch (EquipmentType) {
					case "죽도" : {
						while (true) {
						System.out.print("삭제할 장비 번호를 입력하세요>>");
						try {
						number = scanner.nextInt(); }
						catch (InputMismatchException e) {
							System.out.println("\n잘못된 입력입니다.\n다시입력하세요.\n");
							scanner.nextLine();
							continue;
						}
						scanner.nextLine();
						break;
						}
						if(equipmentManager.findShinai(number) != null) {
							equipmentManager.showShinai(number);
							
							while (true) {
								System.out.print("위 장비의 정보를 삭제하시겠습니까? (Y/N)");
								String YesOrNo = scanner.nextLine();
								if(YesOrNo.equals("y") || YesOrNo.equals("Y")) {
									equipmentManager.deleteShinai(number);
									break;
								}
								
								else if(YesOrNo.equals("n") || YesOrNo.equals("N")){
									System.out.println("장비 삭제를 취소하였습니다.");
									break;
								}
								
								else {
									System.out.println();
									System.out.println("잘못된 입력입니다.");
									System.out.println("다시 입력하세요.");
									continue;
								}
								}
							
							
						}
						
						else
							System.out.println("등록된 장비가 없습니다.");
						
						break;
						
					}
				
					case "호구" : {
						while (true) {
							System.out.print("삭제할 장비 번호를 입력하세요>>");
							try {
							number = scanner.nextInt(); }
							catch (InputMismatchException e) {
								System.out.println("\n잘못된 입력입니다.\n다시입력하세요.\n");
								scanner.nextLine();
								continue;
							}
							scanner.nextLine();
							break;
							}
						if(equipmentManager.findHogu(number) != null) {
							equipmentManager.showHogu(number);
							
							while (true) {
								System.out.print("위 장비의 정보를 삭제하시겠습니까? (Y/N)");
								String YesOrNo = scanner.nextLine();
								if(YesOrNo.equals("y") || YesOrNo.equals("Y")) {
									equipmentManager.deleteHogu(number);
									break;
								}
								
								else if(YesOrNo.equals("n") || YesOrNo.equals("N")){
									System.out.println("장비 삭제를 취소하였습니다.");
									break;
								}
								
								else {
									System.out.println();
									System.out.println("잘못된 입력입니다.");
									System.out.println("다시 입력하세요.");
									continue;
								}
								}
							
							
						}
						
						else
							System.out.println("등록된 장비가 없습니다.");
						
						break;
						
						
					}

					case "호면" : {
						while (true) {
							System.out.print("삭제할 장비 번호를 입력하세요>>");
							try {
							number = scanner.nextInt(); }
							catch (InputMismatchException e) {
								System.out.println("\n잘못된 입력입니다.\n다시입력하세요.\n");
								scanner.nextLine();
								continue;
							}
							scanner.nextLine();
							break;
							}
						if(equipmentManager.findHomen(number) != null) {
							equipmentManager.showHomen(number);
							
							if(equipmentManager.checkComponents(equipmentManager.findHomen(number)) != null) {
								System.out.println("현재 호구 " + equipmentManager.checkComponents(equipmentManager.findHomen(number)).getNumber() + " 에 구성된 장비입니다.");
								System.out.println("구성요소를 변경 또는 제거 후 다시 시도해주세요.");
								break;
							}
							
							while (true) {
								System.out.print("위 장비의 정보를 삭제하시겠습니까? (Y/N)");
								String YesOrNo = scanner.nextLine();
								if(YesOrNo.equals("y") || YesOrNo.equals("Y")) {
									equipmentManager.deleteHomen(number);
									break;
								}
								
								else if(YesOrNo.equals("n") || YesOrNo.equals("N")){
									System.out.println("장비 삭제를 취소하였습니다.");
									break;
								}
								
								else {
									System.out.println();
									System.out.println("잘못된 입력입니다.");
									System.out.println("다시 입력하세요.");
									continue;
								}
								}
							
						}
						
						else
							System.out.println("등록된 장비가 없습니다.");
						
						break;
						
						
					}

					case "호완" : {
						while (true) {
							System.out.print("삭제할 장비 번호를 입력하세요>>");
							try {
							number = scanner.nextInt(); }
							catch (InputMismatchException e) {
								System.out.println("\n잘못된 입력입니다.\n다시입력하세요.\n");
								scanner.nextLine();
								continue;
							}
							scanner.nextLine();
							break;
							}
						if(equipmentManager.findHowan(number) != null) {
							equipmentManager.showHowan(number);
							
							if(equipmentManager.checkComponents(equipmentManager.findHowan(number)) != null) {
								System.out.println("현재 호구 " + equipmentManager.checkComponents(equipmentManager.findHowan(number)).getNumber() + " 에 구성된 장비입니다.");
								System.out.println("구성요소를 변경 또는 제거 후 다시 시도해주세요.");
								break;
							}
							
							while (true) {
								System.out.print("위 장비의 정보를 삭제하시겠습니까? (Y/N)");
								String YesOrNo = scanner.nextLine();
								if(YesOrNo.equals("y") || YesOrNo.equals("Y")) {
									equipmentManager.deleteHowan(number);
									break;
								}
								
								else if(YesOrNo.equals("n") || YesOrNo.equals("N")){
									System.out.println("장비 삭제를 취소하였습니다.");
									break;
								}
								
								else {
									System.out.println();
									System.out.println("잘못된 입력입니다.");
									System.out.println("다시 입력하세요.");
									continue;
								}
								}
							
						}
						
						else
							System.out.println("등록된 장비가 없습니다.");
						
						break;
						
						
						
					}

					case "갑" : {
						while (true) {
							System.out.print("삭제할 장비 번호를 입력하세요>>");
							try {
							number = scanner.nextInt(); }
							catch (InputMismatchException e) {
								System.out.println("\n잘못된 입력입니다.\n다시입력하세요.\n");
								scanner.nextLine();
								continue;
							}
							scanner.nextLine();
							break;
							}
						if(equipmentManager.findGap(number) != null) {
							equipmentManager.showGap(number);
							
							if(equipmentManager.checkComponents(equipmentManager.findGap(number)) != null) {
								System.out.println("현재 호구 " + equipmentManager.checkComponents(equipmentManager.findGap(number)).getNumber() + " 에 구성된 장비입니다.");
								System.out.println("구성요소를 변경 또는 제거 후 다시 시도해주세요.");
								break;
							}
							
							while (true) {
								System.out.print("위 장비의 정보를 삭제하시겠습니까? (Y/N)");
								String YesOrNo = scanner.nextLine();
								if(YesOrNo.equals("y") || YesOrNo.equals("Y")) {
									equipmentManager.deleteGap(number);
									break;
								}
								
								else if(YesOrNo.equals("n") || YesOrNo.equals("N")){
									System.out.println("장비 삭제를 취소하였습니다.");
									break;
								}
								
								else {
									System.out.println();
									System.out.println("잘못된 입력입니다.");
									System.out.println("다시 입력하세요.");
									continue;
								}
								}
							
						}
						
						else
							System.out.println("등록된 장비가 없습니다.");
						
						break;
						
						
						
					}

					case "갑상" : {
						while (true) {
							System.out.print("삭제할 장비 번호를 입력하세요>>");
							try {
							number = scanner.nextInt(); }
							catch (InputMismatchException e) {
								System.out.println("\n잘못된 입력입니다.\n다시입력하세요.\n");
								scanner.nextLine();
								continue;
							}
							scanner.nextLine();
							break;
							}
						
						if(equipmentManager.findGapsang(number) != null) {
							equipmentManager.showGapsang(number);
							
							if(equipmentManager.checkComponents(equipmentManager.findGapsang(number)) != null) {
								System.out.println("현재 호구 " + equipmentManager.checkComponents(equipmentManager.findGapsang(number)).getNumber() + " 에 구성된 장비입니다.");
								System.out.println("구성요소를 변경 또는 제거 후 다시 시도해주세요.");
								break;
							}
							
							while (true) {
								System.out.print("위 장비의 정보를 삭제하시겠습니까? (Y/N)");
								String YesOrNo = scanner.nextLine();
								if(YesOrNo.equals("y") || YesOrNo.equals("Y")) {
									equipmentManager.deleteGapsang(number);
									break;
								}
								
								else if(YesOrNo.equals("n") || YesOrNo.equals("N")){
									System.out.println("장비 삭제를 취소하였습니다.");
									break;
								}
								
								else {
									System.out.println();
									System.out.println("잘못된 입력입니다.");
									System.out.println("다시 입력하세요.");
									continue;
								}
								}
							
						}
						
						else
							System.out.println("등록된 장비가 없습니다.");
						
						break;
						
						
					}
					
					case "도복" : {
						while (true) {
							System.out.print("삭제할 장비 번호를 입력하세요>>");
							try {
							number = scanner.nextInt(); }
							catch (InputMismatchException e) {
								System.out.println("\n잘못된 입력입니다.\n다시입력하세요.\n");
								scanner.nextLine();
								continue;
							}
							scanner.nextLine();
							break;
							}
						
						if(equipmentManager.findDobok(number) != null) {
							equipmentManager.showDobok(number);
							
							while (true) {
								System.out.print("위 장비의 정보를 삭제하시겠습니까? (Y/N)");
								String YesOrNo = scanner.nextLine();
								if(YesOrNo.equals("y") || YesOrNo.equals("Y")) {
									equipmentManager.deleteDobok(number);
									break;
								}
								
								else if(YesOrNo.equals("n") || YesOrNo.equals("N")){
									System.out.println("장비 삭제를 취소하였습니다.");
									break;
								}
								
								else {
									System.out.println();
									System.out.println("잘못된 입력입니다.");
									System.out.println("다시 입력하세요.");
									continue;
								}
								}
							
						}
						
						else
							System.out.println("등록된 장비가 없습니다.");
						
						break;
						
						
					}
				
					case "종료" : {
						break;
					}
					
					default :
						System.out.println("잘못된 입력입니다.");
					
					
					}
					
					System.out.print("Enter to back...");
					scanner.nextLine();
					continue;
	
 				}
				
				else if(answer == 8) { //Repair History
					
					while (true) {
						System.out.println();
						System.out.println("            Equipment Repair History");
						System.out.println("            Repair History Registration");
						System.out.println("            Repair History Lookup");
						System.out.print("choice... 1(Registration) | 2(Lookup) | 3(Back) >>");
						
						try {
						answer = scanner.nextInt();
						}
						catch (InputMismatchException e) {
							System.out.println();
							System.out.println("잘못된 입력입니다.");
							System.out.println("다시 입력하세요.");
							scanner.nextLine();
							continue;
						}
						scanner.nextLine();
					
					if(answer == 1) { // 수리내역 등록
						
						int number;
						String chackN;
						
						String equipmentType, date, detail, result;
						int partNumber = 0;
						
						System.out.println("\n장비 수리 내역을 등록합니다.");
						while (true) {
							System.out.print("등록할 장비 종류를 입력하세요( 죽도 / 호구 / 취소 ) >>");
							equipmentType = scanner.nextLine();
							
							if(equipmentType.equals("죽도") || equipmentType.equals("호구") || equipmentType.equals("취소")) {
								break;
							}
							
							else {
								System.out.println("잘못된 입력입니다. 다시 입력하세요.");
								continue;
							}
							
						}
							
							switch (equipmentType) {
							case "취소" : {
								System.out.print("Enter to back...");
								scanner.nextLine();
								break;
							}
							
							case "죽도" : {
								
								while (true) {
								System.out.print("죽도 번호를 입력하세요 >>");
								
								chackN = scanner.next();
								scanner.nextLine();
								
								if(chackN.equals("취소")) {
									break;
								}
								
								try {
									number = Integer.valueOf(chackN);
									}
									catch (NumberFormatException e) {
										System.out.println("잘못된 입력입니다. 다시 입력하세요.");
										continue;
									}
								
								if(equipmentManager.findShinai(number) == null) {
									System.out.println("등록된 장비를 찾을 수 없습니다. 다시 입력하세요.");
									continue;
								}
								
								else
									break;
								
								}
								
								if(chackN.equals("취소")) {
									System.out.println("수리 내역 등록을 취소합니다.");
									System.out.print("Enter to back...");
									scanner.nextLine();
									break;
								}
								
								number = Integer.valueOf(chackN);
								
								System.out.print("등록일을 작성하세요 >>");
								date = scanner.nextLine();
								
								System.out.println("예시) 등줄 | 끊어짐으로 새로 연결");
								System.out.print("기록할 부위와 세부 내용을 작성하세요 >>");
								detail = scanner.nextLine();
								
								System.out.print("수리 결과를 입력하세요 >>");
								result = scanner.nextLine();
								
								equipmentManager.addShinaiRepairHistory(number, date, detail, result);
								
								System.out.println("죽도-"+ number + " 기록 완료");
								
								System.out.print("Enter to back...");
								scanner.nextLine();
								break;
								
								
							}
							
							case "호구" : {

								while (true) {
								System.out.print("호구 번호를 입력하세요(개별 장비라면 0 입력) >>");

								chackN = scanner.next();
								scanner.nextLine();
								
								if(chackN.equals("취소")) {
									break;
								}
								
								try {
									number = Integer.valueOf(chackN);
									}
									catch (NumberFormatException e) {
										System.out.println("잘못된 입력입니다. 다시 입력하세요.");
										continue;
									}
							
							if(number == 0)
								break;
							
							else if(equipmentManager.findHogu(number) == null) {
								System.out.println("등록된 장비를 찾을 수 없습니다. 다시 입력하세요.");
								continue;
							}
							
							else
								break;
							
							}
							
							if(chackN.equals("취소")) {
								System.out.println("수리 내역 등록을 취소합니다.");
								System.out.print("Enter to back...");
								scanner.nextLine();
								break;
							}
							
							number = Integer.valueOf(chackN);
							
								
								while (true) {
									System.out.print("기록할 부위를 입력하세요(호면 / 호완 / 갑 / 갑상) >>");
									equipmentType = scanner.nextLine();
									
									if(equipmentType.equals("호면") || equipmentType.equals("호완") || equipmentType.equals("갑") || equipmentType.equals("갑상")) {
										break;
									}
									
									else {
										System.out.println("잘못된 입력입니다. 다시 입력하세요.");
										continue;
									}
								}
								
								if(number == 0) {
									while (true) {
										System.out.print("세부 장비 번호를 입력하세요 >>");
										try {
											partNumber = scanner.nextInt();
											}
											catch (InputMismatchException e) {
												System.out.println("잘못된 입력입니다. 다시 입력하세요.");
												scanner.nextLine();
												continue;
											}
										scanner.nextLine();
										
										if(equipmentType.equals("호면")) {
											if(equipmentManager.findHomen(partNumber) == null) {
												System.out.println("장비를 찾을 수 없습니다. 다시 입력하세요.");
												continue;
										}
											else
												break;
									
										}
										
										else if(equipmentType.equals("호완")) {
											if(equipmentManager.findHowan(partNumber) == null) {
												System.out.println("장비를 찾을 수 없습니다. 다시 입력하세요.");
												continue;
										}
											else
												break;
									
										}
										
										else if(equipmentType.equals("갑")) {
											if(equipmentManager.findGap(partNumber) == null) {
												System.out.println("장비를 찾을 수 없습니다. 다시 입력하세요.");
												continue;
										}
											else
												break;
									
										}
										
										else if(equipmentType.equals("갑상")) {
											if(equipmentManager.findGapsang(partNumber) == null) {
												System.out.println("장비를 찾을 수 없습니다. 다시 입력하세요.");
												continue;
										}
											else
												break;
									
										}
										
									}
								}
								
								System.out.print("등록일을 작성하세요 >>");
								date = scanner.nextLine();
								
								System.out.println("예시) 줄 끊어짐으로 다시 연결");
								System.out.print("세부 내용을 작성하세요 >>");
								detail = scanner.nextLine();
								
								System.out.print("수리 결과를 입력하세요 >>");
								result = scanner.nextLine();
								
								if(number == 0) {
									equipmentManager.addNullHoguRepairHistory(partNumber, equipmentType, date, detail, result);
									System.out.println(equipmentType+"-"+partNumber+" 기록 완료");
								}
								
								else {
								equipmentManager.addHoguRepairHistory(number, equipmentType, date, detail, result);
								
								System.out.println("호구-"+ number + " " + equipmentType + " 기록 완료");
								}
								
								System.out.print("Enter to back...");
								scanner.nextLine();
								
								break;
								
								
							}
							
						}
						
					}
					
					else if(answer == 2) {
						
						String equipmentType;
						int number;
						
						System.out.println("수리 기록을 열람합니다.");
						
						while (true) {
							System.out.print("열람할 장비 종류를 입력하세요( 죽도 / 호면 / 호완 / 갑 / 갑상 / 취소 ) >>");
							equipmentType = scanner.nextLine();
							
							if(equipmentType.equals("죽도") || equipmentType.equals("호면") || equipmentType.equals("호완") || equipmentType.equals("갑") || equipmentType.equals("갑상") || equipmentType.equals("취소")) {
								break;
							}
							
							else {
								System.out.println("잘못된 입력입니다. 다시 입력하세요.");
								continue;
							}
							
						}
						
						switch (equipmentType) {
						case "취소" : {
							System.out.print("Enter to back...");
							scanner.nextLine();
							break;
						}
						
						case "죽도" : {
							while (true) {
								System.out.print("열람할 장비 번호를 입력하세요 >>");
								try {
									number = scanner.nextInt();
									}
									catch (InputMismatchException e) {
										System.out.println("잘못된 입력입니다. 다시 입력하세요.");
										scanner.nextLine();
										continue;
									}
								scanner.nextLine();
							
								if(equipmentManager.findShinai(number) == null) {
									System.out.println("장비를 찾을 수 없습니다. 다시 입력하세요.");
									continue;
								}
								
								else
									break;
							
							}
							
							equipmentManager.showRepairHistory(equipmentType, number);
							
							System.out.print("Enter to back...");
							scanner.nextLine();
							break;
							
						}
						
						case "호면" : {
							while (true) {
								System.out.print("열람할 장비 번호를 입력하세요 >>");
								try {
									number = scanner.nextInt();
									}
									catch (InputMismatchException e) {
										System.out.println("잘못된 입력입니다. 다시 입력하세요.");
										scanner.nextLine();
										continue;
									}
								scanner.nextLine();
							
								if(equipmentManager.findHomen(number) == null) {
									System.out.println("장비를 찾을 수 없습니다. 다시 입력하세요.");
									continue;
								}
								
								else
									break;
							
							}
							
							equipmentManager.showRepairHistory(equipmentType, number);
							
							System.out.print("Enter to back...");
							scanner.nextLine();
							break;
							
						}
						
						case "호완" : {
							while (true) {
								System.out.print("열람할 장비 번호를 입력하세요 >>");
								try {
									number = scanner.nextInt();
									}
									catch (InputMismatchException e) {
										System.out.println("잘못된 입력입니다. 다시 입력하세요.");
										scanner.nextLine();
										continue;
									}
								scanner.nextLine();
							
								if(equipmentManager.findHowan(number) == null) {
									System.out.println("장비를 찾을 수 없습니다. 다시 입력하세요.");
									continue;
								}
								
								else
									break;
							
							}
							
							equipmentManager.showRepairHistory(equipmentType, number);
							
							System.out.print("Enter to back...");
							scanner.nextLine();
							break;
							
						}
						
						case "갑" : {
							while (true) {
								System.out.print("열람할 장비 번호를 입력하세요 >>");
								try {
									number = scanner.nextInt();
									}
									catch (InputMismatchException e) {
										System.out.println("잘못된 입력입니다. 다시 입력하세요.");
										scanner.nextLine();
										continue;
									}
								scanner.nextLine();
							
								if(equipmentManager.findGap(number) == null) {
									System.out.println("장비를 찾을 수 없습니다. 다시 입력하세요.");
									continue;
								}
								
								else
									break;
							
							}
							
							equipmentManager.showRepairHistory(equipmentType, number);
							
							System.out.print("Enter to back...");
							scanner.nextLine();
							break;
							
						}
						
						case "갑상" : {
							while (true) {
								System.out.print("열람할 장비 번호를 입력하세요 >>");
								try {
									number = scanner.nextInt();
									}
									catch (InputMismatchException e) {
										System.out.println("잘못된 입력입니다. 다시 입력하세요.");
										scanner.nextLine();
										continue;
									}
								scanner.nextLine();
							
								if(equipmentManager.findGapsang(number) == null) {
									System.out.println("장비를 찾을 수 없습니다. 다시 입력하세요.");
									continue;
								}
								
								else
									break;
							
							}
							
							equipmentManager.showRepairHistory(equipmentType, number);
							
							System.out.print("Enter to back...");
							scanner.nextLine();
							break;
							
						}
						
						
						
						}	
						
					}
					
					else if(answer == 3) {
						break;
					}
					
					else {
						System.out.println();
						System.out.println("잘못된 입력입니다.");
						System.out.println("다시 입력하세요.");
						continue;
					}
				}	
						
				}
				
				else if(answer == 9) { //Back to main
					break;
				}
				
				else {
					System.out.println();
					System.out.println("잘못된 입력입니다.");
					System.out.println("다시 입력하세요.");
					continue;
				}
			}
		}
		
		else if(answer == 3) {
			System.out.println("KKC Management Close");
			break;
		}
		
		else {
			System.out.println();
			System.out.println("잘못된 입력입니다.");
			System.out.println("다시 입력하세요.");
			continue;
		}
			
	}
		
	}
	

	public void testSet() {

	    // =========================
	    // Member Test Data
	    // =========================

		// 회원
		memberManager.addMember("김우람", "남성", "20201234", "010-1111-1111");
		memberManager.addMember("김민수", "남성",  "20211234", "010-2222-2222");
		memberManager.addMember("이준호", "남성",  "20221234", "010-3333-3333");
		memberManager.addMember("박지훈", "남성",  "20231234", "010-4444-4444");
		memberManager.addMember("최현우", "남성",  "20241234", "010-5555-5555");


	    // =========================
	    // Shinai Test Data
	    // =========================

		equipmentManager.addShinai(memberManager.findMemberNoComment("20201234"), "26-10-04");
		equipmentManager.addShinai("26-10-04");

		equipmentManager.addShinai(memberManager.findMemberNoComment("20221234"), "26-10-04");
		equipmentManager.addShinai("26-10-04");

		equipmentManager.addShinai(memberManager.findMemberNoComment("20211234"), "26-10-04");
		equipmentManager.addShinai("26-10-04");

		equipmentManager.addShinai(memberManager.findMemberNoComment("20241234"), "26-10-04");
		equipmentManager.addShinai("26-10-04");

		equipmentManager.addShinai(memberManager.findMemberNoComment("20231234"), "26-10-04");
		equipmentManager.addShinai("26-10-04");


	    // =========================
	    // Homen Test Data
	    // =========================

		equipmentManager.addHomen("26-10-04");
		equipmentManager.addHomen("26-10-04");
		equipmentManager.addHomen("26-10-04");
		equipmentManager.addHomen("26-10-04");
		equipmentManager.addHomen("26-10-04");
		equipmentManager.addHomen("26-10-04");

	    // =========================
	    // Howan Test Data
	    // =========================

		equipmentManager.addHowan("26-10-04");
		equipmentManager.addHowan("26-10-04");
		equipmentManager.addHowan("26-10-04");
		equipmentManager.addHowan("26-10-04");
		equipmentManager.addHowan("26-10-04");
		equipmentManager.addHowan("26-10-04");


	    // =========================
	    // Gap Test Data
	    // =========================

		equipmentManager.addGap("26-10-04");
		equipmentManager.addGap("26-10-04");
		equipmentManager.addGap("26-10-04");
		equipmentManager.addGap("26-10-04");
		equipmentManager.addGap("26-10-04");
		equipmentManager.addGap("26-10-04");


	    // =========================
	    // Gapsang Test Data
	    // =========================

		equipmentManager.addGapsang("26-10-04");
		equipmentManager.addGapsang("26-10-04");
		equipmentManager.addGapsang("26-10-04");
		equipmentManager.addGapsang("26-10-04");
		equipmentManager.addGapsang("26-10-04");
		equipmentManager.addGapsang("26-10-04");


	    // =========================
	    // Dobok Test Data
	    // =========================

		equipmentManager.addDobok("26-10-04");
		equipmentManager.addDobok("26-10-04");
		equipmentManager.addDobok("26-10-04");
		equipmentManager.addDobok("26-10-04");
		equipmentManager.addDobok("26-10-04");

	    // =========================
	    // Hogu Test Data
	    // =========================

	    equipmentManager.addHogu(
	    	    equipmentManager.findHomen(1),
	    	    equipmentManager.findHowan(1),
	    	    equipmentManager.findGap(1),
	    	    equipmentManager.findGapsang(1),
	    	    memberManager.findMemberNoComment("20201234")
	    	);

	    	equipmentManager.addHogu(
	    	    equipmentManager.findHomen(2),
	    	    equipmentManager.findHowan(2),
	    	    equipmentManager.findGap(2),
	    	    equipmentManager.findGapsang(2),
	    	    memberManager.findMemberNoComment("20211234")
	    	);

	    	equipmentManager.addHogu(
	    	    equipmentManager.findHomen(3),
	    	    equipmentManager.findHowan(3),
	    	    equipmentManager.findGap(3),
	    	    equipmentManager.findGapsang(3),
	    	    memberManager.findMemberNoComment("20221234")
	    	);

	    	equipmentManager.addHogu(
	    	    equipmentManager.findHomen(4),
	    	    equipmentManager.findHowan(4),
	    	    equipmentManager.findGap(4),
	    	    equipmentManager.findGapsang(4),
	    	    memberManager.findMemberNoComment("20231234")
	    	);

	    	equipmentManager.addHogu(
	    	    equipmentManager.findHomen(5),
	    	    equipmentManager.findHowan(5),
	    	    equipmentManager.findGap(5),
	    	    equipmentManager.findGapsang(5),
	    	    memberManager.findMemberNoComment("20241234")
	    	);
	}
	
	public void run(KKC_Member_Manager memberManager, Equipment_Manager equipmentManager) {
		this.equipmentManager = equipmentManager;
		this.memberManager = memberManager;
		
		testSet();
		
		System.out.println("******** KKC Management System ********");
		getMenu();
		
		scanner.close();
	}
	
	
	
	public static void main(String[] args) {
		KKC_System open = new KKC_System();
		KKC_Member_Manager memberManager = new KKC_Member_Manager();
		Equipment_Manager equipmentManager = new Equipment_Manager();
		open.run(memberManager, equipmentManager);
		
	}

}
