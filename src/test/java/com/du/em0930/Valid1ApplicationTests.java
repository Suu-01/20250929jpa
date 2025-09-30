package com.du.em0930;

import com.du.em0930.entity.MyUser;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class Valid1ApplicationTests {

    @Autowired
    private EntityManagerFactory entityManagerFactory;

    @Test
    void testPersist() {
        EntityManager em = entityManagerFactory.createEntityManager();
        EntityTransaction transaction = em.getTransaction();

        transaction.begin();

        MyUser user = MyUser.builder()
                .name("홍길동")
                .email("hong@korea.com")
                .password("567890")
                .build();

        em.persist(user);

        user.setName("테스트");

        em.flush();
        transaction.commit();

        em.close();
    }

    @Test
    void testTemplate() {
        EntityManager em = entityManagerFactory.createEntityManager();
        EntityTransaction transaction = em.getTransaction();

        transaction.begin();


        em.flush();
        transaction.commit();

        em.close();
    }

    @Test
    void testFind() {
        EntityManager em = entityManagerFactory.createEntityManager();
        EntityTransaction transaction = em.getTransaction();

        transaction.begin();

        MyUser user = em.find(MyUser.class, 1L);
        System.out.println(user);

        em.flush();
        transaction.commit();

        em.close();
    }

    @Test
    void testMerge() {
        EntityManager em = entityManagerFactory.createEntityManager();
        EntityTransaction transaction = em.getTransaction();

        transaction.begin();

        MyUser user = MyUser.builder()
                .id(4L)
                .name("관리자")
                .email("admin@korea.com")
                .password("999999")
                .build();

        em.merge(user);

        em.flush();
        transaction.commit();

        em.close();
    }

    @Test
    void testRemove() {
        EntityManager em = entityManagerFactory.createEntityManager();
        EntityTransaction transaction = em.getTransaction();

        transaction.begin();

        MyUser user = em.find(MyUser.class, 6L);

        em.remove(user);

        em.flush();
        transaction.commit();

        em.close();
    }

    @Test
    void testSelectAll() {
        EntityManager em = entityManagerFactory.createEntityManager();
        EntityTransaction transaction = em.getTransaction();

        transaction.begin();

        List<MyUser> list = em.createQuery("select e from MyUser e", MyUser.class).getResultList();
        for (MyUser user : list) {
            System.out.println(user);
        }

        em.flush();
        transaction.commit();

        em.close();
    }
}
