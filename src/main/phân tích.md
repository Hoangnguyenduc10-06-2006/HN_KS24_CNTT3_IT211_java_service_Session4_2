post
    dùng để thêm mới 1 dữ liệu 
    ko có tính Idempotent vì khi ta ấn nhiều lần thif sẽ luôn tạo ra nhiều dữ liệu mới

put
    dùng để cập nhật 1 dữ liệu đã tồn tại 
    có tính Idempotent vì khi ta ấn nhiều lần thì sẽ luôn cập nhật dữ liệu đó chứ ko tạo ra dữ liệu mới