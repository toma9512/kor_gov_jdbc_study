package com.korit.study2.service;

import com.korit.study2.dao.UserDao;
import com.korit.study2.dto.GetUserListRespDto;
import com.korit.study2.dto.SigninReqDto;
import com.korit.study2.dto.SignupReqDto;
import com.korit.study2.entity.User;
import com.korit.study2.util.PasswordEncoder;

import java.util.Optional;
import java.util.List;
import java.util.ArrayList;

public class UserService {
    private static UserService instance;
    private UserDao userDao;

    private UserService(UserDao userDao) {
        this.userDao = userDao;
    }

    public static UserService getInstance() {
        if (instance == null) {
            instance = new UserService(UserDao.getInstance());
        }
        return instance;
    }

    // username 중복 확인
    public boolean isDuplicatedUsername(String username) {
        Optional<User> foundUser = userDao.findUserByUsername(username);
        // User user = null;
        // if (foundUser.isPresent()) {
        //     user = foundUser.get();
        // }
        return foundUser.isPresent();
    }

    // email 중복 확인
    public boolean isDuplicatedEmail(String email) {
        Optional<User> foundEmail = userDao.findUserByEmail(email);
        return foundEmail.isPresent();
    }

    // 회원가입
    public int signup(SignupReqDto signupReqDto) {
        return userDao.addUser(signupReqDto.toEntity());
    }

    // 로그인
    public User signin(SigninReqDto signinReqDto) {
        Optional<User> optionalUser = userDao.findUserByUsername(signinReqDto.getUsername());
        if (optionalUser.isEmpty()) return null;
        User foundUser = optionalUser.get();
        if (PasswordEncoder.match(signinReqDto.getPassword(), foundUser.getPassword())) {
            return foundUser;
        }
        return null;
    }

    // 회원 전체 조회
    public List<GetUserListRespDto> getUserAllList() {
        return userDao.getUserAllList();
    }

    // 회원 검색
    public List<GetUserListRespDto> getUserByKeyword(String username) {
        return userDao.getUserByKeyword(username);
    }
}
