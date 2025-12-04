package com.koreait.www.service;

import java.util.List;
import com.koreait.www.domain.BoardVO;

public interface BoardService {
	int register(BoardVO bvo);
	List<BoardVO> getList();
	BoardVO getDetail(int bno);
	int modify(BoardVO bvo);
}