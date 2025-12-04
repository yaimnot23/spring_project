<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Modify Page</title>
</head>
<body>
	<h1>게시글 수정</h1>
	<form action="/board/modify" method="post">
		<table border="1">
			<tr>
				<th>번호</th>
				<td>
					<input type="text" name="bno" value="${bvo.bno}" readonly="readonly">
				</td>
			</tr>
			<tr>
				<th>제목</th>
				<td><input type="text" name="title" value="${bvo.title}"></td>
			</tr>
			<tr>
				<th>작성자</th>
				<td>
					<input type="text" name="writer" value="${bvo.writer}" readonly="readonly">
				</td>
			</tr>
			<tr>
				<th>작성일</th>
				<td>${bvo.regdate}</td>
			</tr>
			<tr>
				<th>내용</th>
				<td><textarea name="content">${bvo.content}</textarea></td>
			</tr>
		</table>
		<br>
		<button type="submit">수정 완료</button>
		<a href="/board/list"><button type="button">취소(목록)</button></a>
	</form>
</body>
</html>