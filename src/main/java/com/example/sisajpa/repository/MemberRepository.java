package com.example.sisajpa.repository;

import com.example.sisajpa.model.Member;
import com.example.sisajpa.model.MemberStatsNative;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
    List<Member> findByName(String name);

    List<Member> getByName(String name);

    List<Member> queryByName(String name);

    List<Member> readByName(String name);

    List<Member> searchByName(String name);

    @Query("""
            SELECT m.name, m.email, COUNT(a.id) as count
            FROM Member m LEFT JOIN Article a ON a.member = m
            GROUP BY m ORDER BY count DESC""")
    List<Object[]> getMemberStatsObject();

    @Modifying
    @Query("UPDATE Member m SET m.age=:age")
    @Transactional
    int setMemberAge(Integer age);

    @Query(value = """
                    SELECT m.name, m.email, count(a.id) AS count
                    FROM member m LEFT JOIN article a ON m.id=a.member_id
                                GROUP BY m.name, m.email ORDER BY count DESC
            """, nativeQuery = true)
    List<MemberStatsNative> getMemberStatsNative();
}
