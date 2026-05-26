# Phần 1 - Phân tích logic

Có 2 lỗi logic chính trong phương thức `updateStock`.

---

## 1. Chưa cập nhật dữ liệu vào database

Sau khi thay đổi tồn kho:

```java id="n2q7w1"
product.setStockQuantity(newStock);
```

code lại quên gọi:

```java id="v5k3m8"
productRepository.save(product);
```

nên dữ liệu chỉ thay đổi trong object tạm thời, không lưu vào database.

Điều này làm tồn kho thực tế không được cập nhật.

---

## 2. Xử lý sai loại exception cho lỗi nghiệp vụ

Khi tồn kho bị âm:

```java id="f8p1x4"
throw new IllegalStateException(...)
```

Trong khi đây là lỗi dữ liệu đầu vào không hợp lệ theo nghiệp vụ.

Nên dùng:

```java id="m4t9r2"
IllegalArgumentException
```

để phù hợp với logic nghiệp vụ.
