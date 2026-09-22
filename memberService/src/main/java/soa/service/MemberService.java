package soa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import soa.model.Member;
import soa.repo.MemberRepo;

@Service
public class MemberService {

    private final MemberRepo memberRepository;

    public MemberService(MemberRepo memberRepository) {
        this.memberRepository = memberRepository;
    }

    public Member saveMember(Member member) {
        member.setRole("MEMBER");
        member.setStatus("ACTIVE");
        return memberRepository.save(member);
    }

    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    public Optional<Member> getMemberById(Long id) {
        return memberRepository.findById(id);
    }

    public Optional<Member> getMemberByEmail(String email) {
        return memberRepository.findByEmail(email);
    }
}