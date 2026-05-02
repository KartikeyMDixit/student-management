<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>Student Dashboard</title>

    <style>
        body {
            margin: 0;
            font-family: Arial;
            background: #1f1f1f;
            color: #fff;
        }

        .container {
            max-width: 900px;
            margin: 40px auto;
            background: #2a2a2a;
            padding: 20px;
            border-radius: 10px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.4);
        }

        h2 {
            text-align: center;
            margin-bottom: 20px;
        }

        .top-bar {
            display: flex;
            justify-content: space-between;
            margin-bottom: 15px;
        }

        a.add-btn {
            background: #4CAF50;
            color: white;
            padding: 8px 12px;
            border-radius: 6px;
            text-decoration: none;
        }

        a.add-btn:hover {
            background: #45a049;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            overflow: hidden;
            border-radius: 8px;
        }

        th {
            background: #111;
            padding: 10px;
        }

        td {
            padding: 10px;
            text-align: center;
            border-bottom: 1px solid #444;
        }

        tr:hover {
            background: #3a3a3a;
        }

        .edit-btn {
            background: #2196F3;
            color: white;
            padding: 5px 10px;
            border-radius: 5px;
            text-decoration: none;
            margin-right: 5px;
        }

        .edit-btn:hover {
            background: #1976d2;
        }

        .delete-btn {
            background: #f44336;
            color: white;
            padding: 5px 10px;
            border-radius: 5px;
            text-decoration: none;
        }

        .delete-btn:hover {
            background: #d32f2f;
        }

        .course-list {
            font-size: 13px;
            color: #ccc;
        }
    </style>
</head>

<body>

<div class="container">

    <h2>Student Management System</h2>

    <div class="top-bar">
        <a class="add-btn" href="/add">+ Add Student</a>
    </div>

    <table>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Courses</th>
            <th>Actions</th>
        </tr>

        <c:forEach var="s" items="${students}">
            <tr>
                <td>${s.id}</td>
                <td>${s.name}</td>

                <td class="course-list">
                    <c:forEach var="c" items="${s.courses}">
                        ${c.title}<br/>
                    </c:forEach>
                </td>

                <td>
                    <a class="edit-btn" href="/edit/${s.id}">Edit</a>
                    <a class="delete-btn"
                       href="/delete/${s.id}"
                       onclick="return confirm('Delete this student?')">
                        Delete
                    </a>
                </td>
            </tr>
        </c:forEach>

    </table>

</div>

</body>
</html>