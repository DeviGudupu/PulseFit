package soa.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import soa.model.Member;

public interface MemberRepo extends JpaRepository<Member, Long> {

    Optional<Member> findByEmail(String email);
}