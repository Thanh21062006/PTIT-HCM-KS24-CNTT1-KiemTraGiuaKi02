package re.ss10.model;

import jakarta.validation.constraints.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Order {
    Long id;

    @NotBlank(message = "Mã đơn hàng không được để trống")
    @Size(min = 6, max = 20, message = "Mã đơn từ 6-20 ký tự")
    @Pattern(regexp = "^[a-zA-Z0-9]+$", message = "Chỉ được chứa chữ và số")
    String orderCode;

    @NotBlank(message = "Tên khách hàng không được để trống")
    @Size(min = 5, max = 100, message = "Tên từ 5-100 ký tự")
    String customerName;

    @NotNull(message = "Ngày đặt không được để trống")
    @PastOrPresent(message = "Ngày đặt không được lớn hơn hiện tại")
    LocalDate orderDate;

    @NotNull(message = "Tổng tiền không được để trống")
    @DecimalMin(value = "0.01", message = "Phải > 0")
    @DecimalMax(value = "1000000000", message = "≤ 1 tỷ")
    Double totalAmount;

    @NotBlank(message = "Trạng thái không được để trống")
    @Pattern(
            regexp = "Chờ xử lý|Đang giao|Hoàn thành|Đã hủy",
            message = "Trạng thái không hợp lệ"
    )
    String status;

    @Size(max = 300, message = "Ghi chú tối đa 300 ký tự")
    String note;
}
