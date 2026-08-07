function courses() {
    fetch("http://localhost:8080/courses")
        .then((response) => response.json())
        .then((courses) => {
            const dataTable = document.getElementById("coursetable");

            courses.forEach((course) => {
                const row = `
                    <tr>
                        <td>${course.coureseId}</td>
                        <td>${course.courseName}</td>
                        <td>${course.trainer}</td>
                        <td>${course.durationInWeeks}</td>
                    </tr>
                `;

                dataTable.innerHTML += row;
            });
        })
        .catch((error) => {
            console.error("Error:", error);
        });
}




function showEnrolledStudents() {
    fetch("http://localhost:8080/courses/enrolled")
        .then((response) => response.json())
        .then((students) => {
            const dataTable = document.getElementById("enrolledtable");
            dataTable.innerHTML = "";

            students.forEach((student) => {
                const row = `
                    <tr>
                        <td>${student.name}</td>
                        <td>${student.email_id}</td>
                        <td>${student.Course_name}</td>
                    </tr>
                `;

                dataTable.innerHTML += row;
            });
        })
        .catch((error) => {
            console.error("Error:", error);
        });
}