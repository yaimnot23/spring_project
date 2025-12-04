<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Detail Page</title>
</head>
<body>
    <h1>게시글 상세 정보</h1>
    <table border="1">
        <tr>
            <th>번호</th>
            <td>${bvo.bno}</td>
        </tr>
        <tr>
            <th>제목</th>
            <td><input type="text" value="${bvo.title}" readonly="readonly"></td>
        </tr>
        <tr>
            <th>작성자</th>
            <td><input type="text" value="${bvo.writer}" readonly="readonly"></td>
        </tr>
        <tr>
            <th>작성일</th>
            <td>${bvo.regdate}</td>
        </tr>
        <tr>
            <th>내용</th>
            <td><textarea readonly="readonly">${bvo.content}</textarea></td>
        </tr>
    </table>
    
    <br>
    <a href="/board/list"><button>목록으로</button></a>
    <a href="/board/modify?bno=${bvo.bno}"><button>수정하기</button></a> 
    </body>
</html>