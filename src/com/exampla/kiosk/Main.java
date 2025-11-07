package com.exampla.kiosk;

import java.util.ArrayList;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 1. 안내메시지 출력
        // 4. 1~3 메뉴 다시 보여져야하니까 반복문 필요
        while (true) {
            System.out.println("[ SHAKESHACK MENU ]");
            System.out.println(" 1. ShakeBurger | W 6.9 | 토마토, 양상추, 쉑소스가 토핑된 치즈버거");
            System.out.println(" 2. SmokeShack  | W 8.9 | 베이컨, 체리 페퍼에 쉑소스가 토핑된 치즈버거");
            System.out.println(" 3. CheesBurger | W 6.9 | 포테이토 번과 비프패티, 치즈가 토핑된 치즈버거");
            System.out.println(" 4. HamBurger   | W 5.4 | 비프패티를 기반으로 야채가 들어간 기본버거");
            System.out.println(" 0.     종료      | 종료");
            // 2. 데이터를 입력받아와야합니다. 정수데이터를 입력받아와야합니다.
            Scanner sc = new Scanner(System.in);
            int num = sc.nextInt();
            // 3. 데이터에 해당하는 메뉴보여주기

            if (num == 1) {
                System.out.println(" ShakeBurger W 6.9 입니다");
            } else if (num == 2) {
                System.out.println(" SmokeShack  W 8.9 입니다");
            } else if (num == 3) {
                System.out.println(" CheesBurger W 6.9 입니다.");
            } else if (num == 4) {
                System.out.println(" HamBurger   W 5.4 입니다");
            } else if (num == 0) {
                System.out.println("종료합니다");
                break;
            } else {
                System.out.println(" 잘못된입력입니다");
            }
            // 리스트 선언
        }
            //클래스 객체 생성
                MenuItem menuItem1 = new MenuItem("Shakeburger", 6900, "토마토, 양상추, 쉑소스가 토핑된 치즈버거");
                MenuItem menuItem2 = new MenuItem("SmokeShack", 8900, "베이컨, 체리 페퍼의 쉑소스가 토핑된 치즈버거");
                MenuItem menuItem3 = new MenuItem("CheesBurger", 6900, "포테이토 번과 비프패티, 치즈가 토핑된 치즈버거");
                MenuItem menuItem4 = new MenuItem("Hamburger", 5400, "비프패티를 기반으로 야채가 들어간 치즈버거");

                ArrayList<String> menuItems = new ArrayList<>();
                menuItems.add("Shakeburger");
                menuItems.add("SmokeShack");
                menuItems.add("CheesBurger");
                menuItems.add("Hamburger");

                ArrayList<Integer> arrayList = new ArrayList<>();
                arrayList.add(6900);
                arrayList.add(8900);
                arrayList.add(6900);
                arrayList.add(5400);



         //       menuItem1.add(menuItem1.name + menuItem1.price + menuItem1.explain);

         //       menuItems.add("Shakeburger" + 6900 + "토마토, 양상추, 쉑소스가 토핑된 치즈버거");
         //       menuItems.add("SmokeShack" + 8900 + "베이컨, 체리 페퍼에 쉑소스가 토핑된 치즈버거");
         //       menuItems.add("CheesBurger" + 6900 + "포테이토 번과 비프패티, 치즈가 토핑된 치즈버거");
         //       menuItems.add("Hamburger" + 5400 + "비프패티를 기반으로 야채가 들어간 치즈버거");

                Scanner sc = new Scanner(System.in);

        //        MenuItem menuItem1 = new MenuItem("Shakeburger", 6900, "토마토, 양상추, 쉑소스가 토핑된 치즈버거");
        //        System.out.println("menuitem1 = " + menuItem1);
        //        MenuItem menuItem2 = new MenuItem("SmokeShack", 8900, "베이컨,체리 페퍼의 쉑소스가 토핑된 치즈버거");
        //        System.out.println("menuitem2 = " + menuItem2);
        //        MenuItem menuItem3 = new MenuItem("CheesBurger", 6900, "포테이토 번과 비프패티, 치즈가 토핑된 치즈버거");
        //        System.out.println("menuitem3 = " + menuItem3);
        //        MenuItem menuItem4 = new MenuItem("HamBurger", 5400, "비프패티를 기반으로 야채가 들어간 기본버거");
        //        System.out.println("menuitem4 = " + menuItem4);


                //      String getName () {
                //          return this.name;
            }
        }











