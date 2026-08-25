# BÀI 1: CẤU HÌNH HẠ TẦNG GIÁM SÁT TRACING & PHÒNG THỦ CHỐNG NGHẼN

## 📌 1. Phân Tích Kỹ Thuật Cơ Chế Phòng Thủ Drop Span (Non-Blocking Tracing)

Trong hệ thống tài chính có lượng truy vấn cực lớn như **RikkeiPay**, việc đẩy log Tracing đồng bộ (Synchronous Export) sẽ gây ra **Thread Blocking**, dẫn đến tăng nguy cơ sập toàn bộ hệ thống giao dịch.

### Nguyên lý hoạt động của OTel BatchSpanProcessor:
1. **Hàng đợi bất đồng bộ (In-Memory Queue)**: Tất cả Span sinh ra từ giao dịch sẽ được nạp vào hàng đợi bộ nhớ tạm có dung lượng tối đa `max-queue-size: 2048`.
2. **Cơ chế Drop Span khi đệm đầy**: Khi số lượng Span chưa được export vượt quá 2048 (ví dụ do sự cố mạng giữa App Server và Langfuse Server), OpenTelemetry SDK sẽ **chủ động hủy (Drop) các Span mới sinh ra**.
3. **Ý nghĩa thiết kế**: 
   - Giúp bảo vệ bộ nhớ RAM không bị hiện tượng Out-Of-Memory (OOM).
   - Đảm bảo ứng dụng ngân hàng cốt lõi **vẫn xử lý giao dịch tài chính bình thường 100%**, không bị treo luồng dù hạ tầng giám sát Tracing gặp sự cố ngắt kết nối.

---

## 📌 2. Giải Thích Các Tham Số Cấu Hình Trong `application.yml`

```yaml
management:
  opentelemetry:
    tracing:
      exporter:
        otlp:
          endpoint: http://localhost:4318/v1/traces
          protocol: http/protobuf
          timeout: 3000ms
      processor:
        batch:
          max-queue-size: 2048          # Giới hạn tối đa 2048 span trong bộ nhớ
          schedule-delay: 5000ms        # Chu kỳ 5 giây đẩy 1 batch sang Langfuse
          max-export-batch-size: 512    # Gửi tối đa 512 span trong một HTTP payload
          export-timeout: 3000ms        # Hủy kết nối nếu quá 3s không phản hồi
```
