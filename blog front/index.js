let page = 0;
let keyword = "";
let isLast = false;

function loadBlogs(reset = false) {

    if (isLast && !reset) return;  

    if (reset) {
        page = 0;
        isLast = false;
        $("#blogTable").html("");     
        $("#loadMoreBtn").show();     
    }

    let url;
    if (keyword === "") {
        url = `http://localhost:8080/api/blogs?page=${page}`;
    } else {
        url = `http://localhost:8080/api/blogs/search?keyword=${encodeURIComponent(keyword)}&page=${page}`;
    }

    $.get(url, function (data) {

        let html = "";

        data.content.forEach(b => {
            html += `
            <tr>
                <td>${b.id}</td>
                <td>${b.title}</td>
                <td>${b.category.name}</td>
                <td>
                    <a href="detail.html?id=${b.id}">View</a> 
                </td>
            </tr>`;
        });

        $("#blogTable").append(html);

        $("#pageInfo").text(`Trang ${page + 1} / ${data.totalPages}`);

        if (data.last === true) {
            $("#loadMoreBtn").hide();
            isLast = true;
        }

        page++;
    });
}

function searchBlog() {
    keyword = $("#search").val().trim();
    loadBlogs(true);
}

$("#loadMoreBtn").click(function () {
    loadBlogs();
});

loadBlogs();
