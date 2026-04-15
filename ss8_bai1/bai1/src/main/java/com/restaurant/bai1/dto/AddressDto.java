package com.restaurant.bai1.dto;

public class AddressDto {

    @NotBlank(message = "Tên người nhận không được để trống")
    private String receiverName;

    @NotBlank(message = "Địa chỉ chi tiết không được để trống")
    private String detailedAddress;

    // getters, setters...
}
