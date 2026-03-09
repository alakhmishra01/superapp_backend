package com.hyperlocal.core.controller;

import com.hyperlocal.core.entity.Vendor;
import com.hyperlocal.core.service.VendorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vendors")
public class VendorController {

    private final VendorService vendorService;

    public VendorController(VendorService vendorService) {
        this.vendorService = vendorService;
    }

    @PostMapping
    public ResponseEntity<Vendor> createVendor(@RequestBody Vendor vendor) {
        return ResponseEntity.ok(vendorService.createVendor(vendor));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vendor> getVendorById(@PathVariable Long id) {
        return vendorService.getVendorById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<Vendor>> getAllVendors(@RequestParam(required = false) String businessType) {
        if (businessType != null) {
            return ResponseEntity.ok(vendorService.getVendorsByBusinessType(businessType));
        }
        return ResponseEntity.ok(vendorService.getAllVendors());
    }
}
