## 1. Thiết kế luồng xử lý

### Controller Layer

* Nhận HTTP Request từ client.
* Gọi Service xử lý nghiệp vụ.
* Không chứa logic kiểm tra dữ liệu hoặc xử lý lỗi.

### AOP Layer

* Ghi log giao dịch.
* Kiểm tra dữ liệu đầu vào:

    * Số tiền phải > 0.
    * Địa chỉ ví nhận phải có độ dài ≥ 5 ký tự.
* Chặn giao dịch có giá trị > 10.000 USD.
* Ném các Custom Exception phù hợp.
* Tách hoàn toàn logic kiểm tra khỏi Service.

### Service Layer

* Chỉ chứa nghiệp vụ cốt lõi.
* Không ghi log.
* Không validate dữ liệu.
* Không xử lý ngoại lệ.

### Global Exception Handler

* Bắt toàn bộ ngoại lệ phát sinh.
* Chuyển đổi thành JSON thống nhất.
* Trả HTTP 400 cho client.
* Không để lộ StackTrace.


## Sơ đồ luồng

```text
Client
   │
   ▼
Controller
   │
   ▼
TransactionAspect (@Around)
   │
   ├── Kiểm tra số tiền âm
   ├── Kiểm tra địa chỉ ví
   ├── Kiểm tra giao dịch > 10000 USD
   ├── Ghi log
   │
   ▼
TransactionService
   │
   ▼
Kết quả

Exception
   │
   ▼
GlobalExceptionHandler
   │
   ▼
JSON Error Response
```