package com.restaurant.bai1.controller;

@RestController
@RequestMapping("/api/address")
public class UserController {

    @PostMapping("/update")
    public ResponseEntity<String> updateAddress(@Valid @RequestBody AddressDto addressDto) {
        return ResponseEntity.ok("Cập nhật địa chỉ thành công!");
    }
}
