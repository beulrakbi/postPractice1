package jay.practice1.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@Entity
@Table(name = "posts")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class PostsEntity {
    /*
    * 1. springBoot에 DB 연결
    * 2. @Entity 어노테이션
    * 3. @Table(name = ) 어노테이션으로 DB에 있는 실제 테이블 연결
    */


    /*
    * 1. @Id 어노테이션 실제 DB 테이블에서 Pk 컬럼
    * 2. @GeneratedValue(strategy = GenerationType.IDENTITY) 1씩 데이터 자동 증가
    * */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /*
    * 1. @Column 테이블에 있는 컬럼 연결
    * 2. nullable = false, length = 100 널값 저장 불가, 최대 길이 100
    * */
    @Column(nullable = false, length = 100)
    private String title;

    /*
    * columnDefinition = "TEXT"로 DB에서 TEXT 속성 사용중이니 content에 대해 TEXT로 정의
    * */
    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @Column(nullable = false, length = 50)
    private String author;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    /*
    * 1. 글을 작성했을 때 title, content, author를 받아와 저장하고 시간은 현재 시간을 저장한다.
    * */
    public PostsEntity(String title, String content, String author) {
        this.title = title;
        this.content = content;
        this.author = author;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    /*
    * 1. 게시글 수정 시 제목과 내용을 받아와 최신화 하고 수정 시간을 현재시간으로 최신화
    * */
    public void update(String title, String content) {
        this.title = title;
        this.content = content;
        this.updatedAt = LocalDateTime.now();
    }
}
