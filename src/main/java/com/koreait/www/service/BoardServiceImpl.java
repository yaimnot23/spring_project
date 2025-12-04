package com.koreait.www.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.koreait.www.domain.BoardVO;
import com.koreait.www.repository.BoardDAO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class BoardServiceImpl implements BoardService {
    
    private final BoardDAO bdao;

    @Override
    public int register(BoardVO bvo) {
        return bdao.insert(bvo);
    }

    @Override
    public List<BoardVO> getList() {
        return bdao.getList();
    }
    
    @Override
    public BoardVO getDetail(int bno) {
        log.info(">>> detail service check : " + bno);
        return bdao.getDetail(bno);
    }
    
    @Override
	public int modify(BoardVO bvo) {
		log.info(">>> modify service check : " + bvo);
		return bdao.update(bvo);
	}
}