const id = new URLSearchParams(window.location.search).get("id");

$.get(`http://localhost:8080/api/blogs/${id}`, function (blog) {
    $("#title").text(blog.title);
    $("#category").text(blog.category.name);
    $("#content").text(blog.content);
});
