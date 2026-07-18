package com.example.assetpulse_backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.assetpulse_backend.entity.Asset;
import com.example.assetpulse_backend.service.AssetService;

@RestController
@RequestMapping("/api/assets")
@CrossOrigin(origins = "*")
public class AssetController {

    @Autowired
    private AssetService service;

    // Get All Assets
    @GetMapping
    public List<Asset> getAllAssets() {
        return service.getAllAssets();
    }

    // Get Asset By Id
    @GetMapping("/{id}")
    public Asset getAssetById(@PathVariable Long id) {
        return service.getAssetById(id);
    }

    // Add Asset
    @PostMapping
    public Asset addAsset(@RequestBody Asset asset) {
        return service.saveAsset(asset);
    }

    // Update Asset
    @PutMapping("/{id}")
    public Asset updateAsset(@PathVariable Long id,
                             @RequestBody Asset asset) {
        return service.updateAsset(id, asset);
    }

    // Delete Asset
    @DeleteMapping("/{id}")
    public String deleteAsset(@PathVariable Long id) {
        service.deleteAsset(id);
        return "Asset Deleted Successfully";
    }
}