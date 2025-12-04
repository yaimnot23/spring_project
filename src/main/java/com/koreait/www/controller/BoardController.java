package com.koreait.www.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.koreait.www.service.BoardService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j
@RequestMapping("/board/*")
@RequiredArgsConstructor

public class BoardController {
	
	private final BoardService bsv;
	
	//return destPage와 비슷한 의미 => 내가 가야할 jsp 위치
	
	public String register() {
		return "";
	}

}
