package com.example.assetpulse_backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.assetpulse_backend.entity.Asset;
import com.example.assetpulse_backend.repository.AssetRepository;

@Service
public class AssetService {

    @Autowired
    private AssetRepository repository;

    // Get All Assets
    public List<Asset> getAllAssets() {
        return repository.findAll();
    }

    // Get Asset By Id
    public Asset getAssetById(Long id) {
        Optional<Asset> asset = repository.findById(id);
        return asset.orElse(null);
    }

    // Save Asset
    public Asset saveAsset(Asset asset) {
        return repository.save(asset);
    }

    // Update Asset
    public Asset updateAsset(Long id, Asset asset) {

        Asset existing = repository.findById(id).orElse(null);

        if (existing != null) {
            existing.setAssetName(asset.getAssetName());
            existing.setCategory(asset.getCategory());
            existing.setSerialNumber(asset.getSerialNumber());
            existing.setStatus(asset.getStatus());

            return repository.save(existing);
        }

        return null;
    }

    // Delete Asset
    public void deleteAsset(Long id) {
        repository.deleteById(id);
    }
}