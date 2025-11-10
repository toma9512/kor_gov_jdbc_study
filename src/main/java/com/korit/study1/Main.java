package com.korit.study1;

import com.korit.study1.dao.TodoDao;
import com.korit.study1.dao.UserDao;
import com.korit.study1.entity.Todo;

public class Main {
    public static void main(String[] args) {
        UserDao userDao = UserDao.getInstance();
        TodoDao todoDao = TodoDao.getInstance();

        // insert
        // User user = User.builder()
        //         .username("gildong444")
        //         .password("1q2w3e4r")
        //         .age(25)
        //         .build();
        // int count = userDao.addUser(user);
        // System.out.println("추가된 행 개수 : " + count);
        // System.out.println("추가된 유저 정보 : " + user);

        // 단건 조회
        System.out.println(userDao.findUserByUsername("gildong111"));

        // 전체 조회
        System.out.println(userDao.getUserAllList());

        // username 키워드 검색
        System.out.println(userDao.getUserListByKeyword("gildong"));

        // 회원가입, 로그인, 탈퇴, 게시글 작성, 게시물 수정

        // username 으로 todoList 반환
        System.out.println(todoDao.getTodoListByUsername("heewon"));

        // username으로 content 작성
        // String username = "heewon12";
        // Todo todo = Todo.builder()
        //         .content("밥 먹기")
        //         .username(username)
        //         .build();
        //
        // int count = todoDao.addContent(todo);
        // System.out.println(count);
        // System.out.println(todoDao.getTodoListByUsername(username));
    }
}
