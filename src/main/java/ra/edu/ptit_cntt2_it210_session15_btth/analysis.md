Xác định Input/Output cho từng tính năng
1. Lọc theo Category
Input: category
Output: List<Product>
Giải pháp kỹ thuật: Method Query

2. Danh sách Bán chạy
Input: page, size
Output: Page<Product>
Giải pháp kỹ thuật: @Query + Pageable

3. Mobile API
Input: id
Output:ProductInfo (Chỉ tên & giá)
Giải pháp kỹ thuật: Interface Projection

4. Tìm kiếm Động
Input: name, minPrice, maxPrice
Output: List<Product>
Giải pháp kỹ thuật: Specification

So sánh Method Query và @Query
Method Query
Ưu điểm: Nhanh, không cần viết SQL, tự sinh code dựa trên tên hàm.
Nhược điểm: Tên hàm bị dài và khó đọc nếu có nhiều điều kiện.

@Query
Ưu điểm: Tối ưu được câu lệnh, xử lý được các Join phức tạp, dễ đọc khi query dài.
Nhược điểm: Dễ sai cú pháp (vì là chuỗi), cần bảo trì nếu đổi tên field.

Quy trình chặn bẫy dữ liệu (Logic Validation)
Chặn lỗi giá: minPrice > maxPrice -> Tự động hoán đổi giá trị hoặc ném Exception thông báo "Giá bắt đầu không được lớn hơn giá kết thúc".
Chặn lỗi phân trang: page < 0 -> Gán mặc định page = 0 tại tầng Service.