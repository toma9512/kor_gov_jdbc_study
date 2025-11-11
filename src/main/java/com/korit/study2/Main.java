package com.korit.study2;

import com.korit.study2.dto.GetUserListRespDto;
import com.korit.study2.dto.SigninReqDto;
import com.korit.study2.dto.SignupReqDto;
import com.korit.study2.entity.User;
import com.korit.study2.service.UserService;

import java.util.Scanner;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserService userService = UserService.getInstance();
        User principal = null;

        while (true) {
            System.out.println("[ 회원관리 ]");
            if (principal == null) {
                System.out.println("1. 회원가입");
                System.out.println("2. 로그인");
            } else {
                System.out.println("1. ");
                System.out.println("2. 로그아웃");
            }
            System.out.println("3. 전체 회원 조회");
            System.out.println("4. 회원 검색");
            System.out.println("q. 종료");
            System.out.print("메뉴 선택 >> ");
            String selectMenu = scanner.nextLine();

            if ("q".equalsIgnoreCase(selectMenu)) {
                System.out.println("프로그램 종료");
                break;
            } else if ("1".equals(selectMenu) && principal == null) {
                System.out.println("[ 회원가입 ]");
                SignupReqDto signupReqDto = new SignupReqDto();

                while (true) {
                    System.out.print("username >> ");
                    signupReqDto.setUsername(scanner.nextLine());
                    if (!userService.isDuplicatedUsername(signupReqDto.getUsername())) {
                        System.out.println("사용가능한 username입니다.");
                        break;
                    }
                    System.out.println("중복된 username입니다.");
                }

                System.out.print("password >> ");
                signupReqDto.setPassword(scanner.nextLine());

                while (true) {
                    System.out.print("email >> ");
                    signupReqDto.setPassword(scanner.nextLine());
                    if (!userService.isDuplicatedEmail(signupReqDto.getEmail())) {
                        System.out.println("사용가능한 email입니다.");
                        break;
                    }
                    System.out.println("중복된 email입니다.");
                }

                int updateInt = userService.signup(signupReqDto);
                if (updateInt == 1) {
                    System.out.println("[ 회원 가입 완료 ]");
                } else {
                    System.out.println("[ 회원 가입 실패 ]");
                }
            } else if ("1".equals(selectMenu)) {

            }else if ("2".equals(selectMenu) && principal == null) {
                SigninReqDto signinReqDto = new SigninReqDto();
                System.out.println("[ 로그인 ]");
                System.out.print("username >> ");
                signinReqDto.setUsername(scanner.nextLine());
                System.out.print("password >> ");
                signinReqDto.setPassword(scanner.nextLine());

                User foundUser = userService.signin(signinReqDto);

                if (foundUser == null) {
                    System.out.println("로그인에 실패하였습니다.");
                } else {
                    System.out.println("[ 로그인 성공 ]");
                    principal = foundUser;
                }
            } else if ("2".equals(selectMenu)) {
                System.out.println("[ 로그아웃 ]");
                principal = null;
            }else if ("3".equals(selectMenu)) {
                System.out.println("[ 전체 회원 조회 ]");
                userService.getUserAllList().forEach(System.out::println);
            } else if ("4".equals(selectMenu)) {
                System.out.println("[ 회원 검색 ]");
                System.out.print("username >> ");
                String username = scanner.nextLine();

                List<GetUserListRespDto> foundUserList = userService.getUserByKeyword(username);
                if (foundUserList.isEmpty()) {
                    System.out.println("해당 회원이 존재하지 않습니다.");
                } else {
                    foundUserList.forEach(System.out::println);
                }
            }
        }
    }
}
