<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>목록</title>
</head>
<body>
    <h1>게시글 목록</h1>
    <a href="/board/register">글쓰기</a>
    <hr>
    <table border="1">
        <tr>
            <th>번호</th>
            <th>제목</th>
            <th>작성자</th>
            <th>작성일</th>
        </tr>
        <c:forEach items="${list}" var="bvo">
            <tr>
                <td>
    <a href="/board/detail?bno=${bvo.bno}">${bvo.title}</a>
</td>
                <td>${bvo.title}</td>
                <td>${bvo.writer}</td>
                <td>${bvo.regdate}</td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>