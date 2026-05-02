<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>Add Student</title>

    <style>
        body {
            margin: 0;
            font-family: Arial;
            background: #1f1f1f;
            color: #fff;

            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }

        .card {
            width: 380px;
            background: #2a2a2a;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.4);
        }

        h2 {
            text-align: center;
            margin-bottom: 20px;
        }

        input, select {
            width: 100%;
            padding: 10px;
            margin: 10px 0;
            border-radius: 6px;
            border: none;
            background: #1c1c1c;
            color: white;
        }

        button {
            width: 100%;
            padding: 10px;
            background: #4CAF50;
            border: none;
            color: white;
            border-radius: 6px;
            cursor: pointer;
        }

        button:hover {
            background: #45a049;
        }

        a {
            display: block;
            text-align: center;
            margin-top: 10px;
            color: #bbb;
            text-decoration: none;
        }

        a:hover {
            color: white;
        }
    </style>
</head>

<body>

<div class="card">

    <h2>Add Student</h2>

    <form action="/save" method="post">

        <input type="text" name="name" placeholder="Student Name" required />

        <select name="courseId" required>
            <option value="">Select Course</option>
            <c:forEach var="c" items="${courses}">
                <option value="${c.id}">${c.title}</option>
            </c:forEach>
        </select>

        <button type="submit">Save</button>

    </form>

    <a href="/">Back</a>

</div>

</body>
</html>