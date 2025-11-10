-- 기본적인 용어
-- 스키마(Schema) - 데이터 베이스, 프로젝트 하나의 저장소
-- 테이블(Table) - 데이터를 저장하는 표 (회원 정보, 게시물 등등)
-- 행(Row, Tuple) - 테이블에 들어가는 한 줄의 데이터
-- 카디널리티(Cardinality) - 튜플의 갯수
-- 열(Column, Attribute) - 속성 하나 (id, 이름, 나이 등등)
-- 차수(Degree) - 속성의 갯수

-- DDL, DML, DCL

-- DDL(데이터 정의어)
-- CREATE DATABASE DB 생성
-- CREATE TABLE 테이블 생성
-- ALTER TABLE 테이블 수정 (칼럼 추가, 수정 등)
-- DROP TABLE 테이블 삭제

-- DML(데이터 조작어)
-- INSERT INTO 데이터 추가
-- SELECT 데이터 조회

insert into 
	user_tb (user_id, username, password, age, create_dt)
values
	(0, "gildong2", "1q2w3e4r", 30, now());

select
	user_id,
    username,
    password,
    age,
    create_dt
    -- *
from
	user_tb
-- where
	-- user_id = 1;
	-- username like "d%"; -- username이 d로 시작하는
    -- username like "%g"; -- username이 g로 끝나는
    -- username like "%ld%";
    -- user_id in (1,2,3,4);
    -- and : 그리고
    -- or : 또는
order by
	age asc; -- asc : 오름차순(기본), desc : 내림차순
    
-- todo_tb -> todo_id, content, username, create_dt, update_dt
-- username은 중복 됨, update_dt는 null가능
-- 테이블 만들고 데이터 5개 삽입하기 (3개는 본인의 영문이름으로 username 넣기)
-- 전체, 최신순, 본인의 영문이름 조회

-- 데이터 5개 삽입
insert into
	todo_tb (todo_id, content, username, create_dt, update_dt)
values
	(0, "Hello, MySql", "heewon", now(), null),
	(0, "Hello, Java", "heewon", now(), null),
    (0, "Hello, Java", "gildong", now(), null),
    (0, "Hello, Python", "gildong2", now(), null),
    (0, "Hello, World!", "heewon", now(), null);
    
-- 전체 조회
select
	*
from
	todo_tb;

-- 최신순 조회
select
	*
from
	todo_tb
order by
	create_dt desc;

-- 본인 영문이름만 조회
select
	*
from
	todo_tb
where
	username = "heewon";
	
    
