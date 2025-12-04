package com.koreait.www.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.koreait.www.domain.BoardVO;
import com.koreait.www.service.BoardService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.web.bind.annotation.RequestParam;

@Controller
@Slf4j
@RequestMapping("/board/*")
@RequiredArgsConstructor
public class BoardController {
    
    private final BoardService bsv;

    // 1. 글쓰기 페이지로 이동 (GET)
    @GetMapping("/register")
    public void register() {
        log.info(">>> register page open");
    }

    // 2. 글 저장하기 (POST)
    @PostMapping("/register")
    public String register(BoardVO bvo) {
        log.info(">>> register data: " + bvo);
        bsv.register(bvo);
        return "redirect:/board/list"; // 저장 후 목록으로 이동
    }

    // 3. 목록 보기 (GET)
    @GetMapping("/list")
    public void list(Model model) {
        log.info(">>> list page open");
        List<BoardVO> list = bsv.getList();
        model.addAttribute("list", list);
        
    
    }
    
    @GetMapping("/detail")
    public void detail(@RequestParam("bno") int bno, Model model) {
        log.info(">>> detail page open, bno: " + bno);
        BoardVO bvo = bsv.getDetail(bno);
        model.addAttribute("bvo", bvo);
}
    
    @GetMapping("/modify")
	public void modify(@RequestParam("bno") int bno, Model model) {
		log.info(">>> modify page open, bno: " + bno);
		BoardVO bvo = bsv.getDetail(bno); // 기존 내용 가져오기
		model.addAttribute("bvo", bvo);
	}

	// 6. 수정 완료 후 저장 (POST)
	@PostMapping("/modify")
	public String modify(BoardVO bvo) {
		log.info(">>> modify data: " + bvo);
		bsv.modify(bvo);
		// 수정이 끝나면 '상세 페이지'로 다시 보내서 잘 고쳐졌는지 확인시킴
		return "redirect:/board/detail?bno=" + bvo.getBno();
	}
    
}