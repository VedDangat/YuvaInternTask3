/* =====================================================
   YUVA STUDENT MANAGEMENT PORTAL
   Main JavaScript File
   ===================================================== */


/* ---------- DELETE CONFIRMATION ---------- */

function confirmDelete(event, itemName) {

    const answer = confirm(
        "Are you sure you want to delete this " +
        itemName + "?\n\nThis action cannot be undone."
    );

    if (!answer) {
        event.preventDefault();
        return false;
    }

    return true;
}


/* ---------- FORM VALIDATION ---------- */

function validateStudentForm() {

    const name = document.getElementById("name");
    const email = document.getElementById("email");
    const phone = document.getElementById("phone");
    const age = document.getElementById("age");

    if (name && name.value.trim() === "") {
        alert("Please enter student name.");
        name.focus();
        return false;
    }

    if (email) {

        const emailPattern =
            /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

        if (!emailPattern.test(email.value.trim())) {
            alert("Please enter a valid email address.");
            email.focus();
            return false;
        }
    }

    if (phone && phone.value.trim() !== "") {

        const phonePattern = /^[0-9]{10}$/;

        if (!phonePattern.test(phone.value.trim())) {
            alert("Please enter a valid 10-digit phone number.");
            phone.focus();
            return false;
        }
    }

    if (age && age.value.trim() !== "") {

        const ageValue = Number(age.value);

        if (!Number.isInteger(ageValue) ||
            ageValue < 1 || ageValue > 120) {

            alert("Please enter a valid age.");
            age.focus();
            return false;
        }
    }

    return true;
}


/* ---------- COURSE FORM VALIDATION ---------- */

function validateCourseForm() {

    const courseName =
        document.getElementById("courseName");

    const courseCode =
        document.getElementById("courseCode");

    if (courseName &&
        courseName.value.trim() === "") {

        alert("Please enter course name.");
        courseName.focus();
        return false;
    }

    if (courseCode &&
        courseCode.value.trim() === "") {

        alert("Please enter course code.");
        courseCode.focus();
        return false;
    }

    return true;
}


/* ---------- RESULT FORM VALIDATION ---------- */

function validateResultForm() {

    const student =
        document.getElementById("student");

    const subject =
        document.getElementById("subject");

    const marks =
        document.getElementById("marks");

    const totalMarks =
        document.getElementById("totalMarks");

    if (student && student.value === "") {
        alert("Please select a student.");
        student.focus();
        return false;
    }

    if (subject && subject.value.trim() === "") {
        alert("Please enter subject name.");
        subject.focus();
        return false;
    }

    if (marks && totalMarks) {

        const obtained = Number(marks.value);
        const total = Number(totalMarks.value);

        if (marks.value.trim() === "" ||
            totalMarks.value.trim() === "" ||
            !Number.isFinite(obtained) ||
            !Number.isFinite(total)) {

            alert("Please enter valid marks.");
            marks.focus();
            return false;
        }

        if (total <= 0 || obtained < 0 ||
            obtained > total) {

            alert("Marks must be between zero and total marks.");
            marks.focus();
            return false;
        }
    }

    return true;
}


/* ---------- SEARCH TABLE ---------- */

function searchTable(inputId, tableId) {

    const input = document.getElementById(inputId);
    const table = document.getElementById(tableId);

    if (!input || !table) {
        return;
    }

    const searchValue = input.value.toLowerCase();

    const rows = table.querySelectorAll("tbody tr");

    rows.forEach(function(row) {

        const rowText = row.textContent.toLowerCase();

        if (rowText.includes(searchValue)) {
            row.style.display = "";
        } else {
            row.style.display = "none";
        }

    });
}


/* ---------- AUTO HIDE ALERTS ---------- */

document.addEventListener("DOMContentLoaded", function() {

    const alerts = document.querySelectorAll(
        ".alert-success, .alert-info"
    );

    alerts.forEach(function(alert) {

        setTimeout(function() {

            alert.style.transition = "opacity 0.5s ease";
            alert.style.opacity = "0";

            setTimeout(function() {
                alert.style.display = "none";
            }, 500);

        }, 4000);

    });

});


/* ---------- MOBILE SIDEBAR ---------- */

function toggleSidebar() {

    const sidebar = document.querySelector(".sidebar");

    if (sidebar) {
        sidebar.classList.toggle("sidebar-open");
    }

}


/* ---------- PASSWORD VISIBILITY ---------- */

function togglePassword() {

    const password = document.getElementById("password");

    if (!password) {
        return;
    }

    if (password.type === "password") {
        password.type = "text";
    } else {
        password.type = "password";
    }

}


/* ---------- PREVENT DOUBLE FORM SUBMISSION ---------- */

document.addEventListener("DOMContentLoaded", function() {

    const forms = document.querySelectorAll(
        "form[data-prevent-double-submit]"
    );

    forms.forEach(function(form) {

        form.addEventListener("submit", function() {

            const submitButton =
                form.querySelector('button[type="submit"]');

            if (submitButton) {
                submitButton.disabled = true;
                submitButton.textContent = "Please wait...";
            }

        });

    });

});


/* ---------- RESULT PERCENTAGE ---------- */

function calculatePercentage() {

    const marks = document.getElementById("marks");
    const totalMarks = document.getElementById("totalMarks");
    const percentage = document.getElementById("percentage");

    if (!marks || !totalMarks || !percentage) {
        return;
    }

    const obtained = Number(marks.value);
    const total = Number(totalMarks.value);

    if (total > 0 && obtained >= 0 && obtained <= total) {

        percentage.value =
            ((obtained / total) * 100).toFixed(2) + "%";

    } else {

        percentage.value = "";

    }

}


/* ---------- CURRENT YEAR ---------- */

document.addEventListener("DOMContentLoaded", function() {

    const yearElement =
        document.getElementById("currentYear");

    if (yearElement) {
        yearElement.textContent =
            new Date().getFullYear();
    }

});


/* ---------- END ---------- */
