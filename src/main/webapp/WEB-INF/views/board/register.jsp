<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>글쓰기</title>
</head>
<body>
    <h1>게시글 작성</h1>
    <form action="/board/register" method="post">
        제목: <input type="text" name="title"><br>
        작성자: <input type="text" name="writer"><br>
        내용: <textarea name="content"></textarea><br>
        <button type="submit">등록</button>
    </form>
    <a href="/board/list">목록으로</a>
</body>
</html>