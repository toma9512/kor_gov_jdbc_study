package com.korit.study3;

import com.korit.study3.dto.AddPostReqDto;
import com.korit.study3.entity.Post;
import com.korit.study3.service.PostService;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PostService postService = PostService.getInstance();

        while (true) {
            System.out.println("[ 게시물 관리 ]");
            System.out.println("1. 게시물 추가");
            System.out.println("2. 닉네임으로 게시물 조회");
            System.out.println("3. 키워드로 조회");
            System.out.println("q. 종료");
            System.out.print(">> ");
            String selectMenu = scanner.nextLine();

            if ("q".equalsIgnoreCase(selectMenu)) break;
            else if ("1".equals(selectMenu)) {
                System.out.println("[ 게시물 추가 ]");
                AddPostReqDto addPostReqDto = new AddPostReqDto();
                while (true) {
                    System.out.print("title >> ");
                    addPostReqDto.setTitle(scanner.nextLine());
                    if (!postService.isDuplicatedTitle(addPostReqDto)) {
                        System.out.println("사용가능한 title입니다.");
                        break;
                    }
                    System.out.println("중복된 title입니다.");
                }

                System.out.print("content >> ");
                addPostReqDto.setContent(scanner.nextLine());

                System.out.print("username >> ");
                addPostReqDto.setUsername(scanner.nextLine());

                int result = postService.addPost(addPostReqDto);
                if (result == 1) {
                    System.out.println("게시물 등록 성공!");
                } else {
                    System.out.println("게시물 등록 실패..");
                }
            } else if ("2".equals(selectMenu)) {
                System.out.println("[ 닉네임으로 게시물 조회 ]");
                System.out.print("username >> ");

                List<Post> postList = postService.getPostListByUsername(scanner.nextLine());

                if (postList.isEmpty()) System.out.println("조회된 게시물이 없습니다.");
                else postList.forEach(System.out::println);
            } else if ("3".equals(selectMenu)) {
                System.out.println("[ 키워드로 조회 ]");
                System.out.print("keyword >> ");

                List<Post> postList = postService.getPostListByKeyword(scanner.nextLine());

                if (postList.isEmpty()) System.out.println("조회된 게시물이 없습니다.");
                else postList.forEach(System.out::println);
                // 키워드 조회 메소드
            }
        }
    }
}
