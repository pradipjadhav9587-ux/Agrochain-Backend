package com.agrochain.controller;

import com.agrochain.model.Block;
import com.agrochain.service.BlockchainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")

public class ProductController {
	
	@Autowired
    private BlockchainService blockchain;

    @PostMapping("/add")
    public Block addTransaction(@RequestBody String data) {
        return blockchain.addBlock(data);
    }

    @GetMapping("/all")
    public List<Block> getAll() {
        return blockchain.getAllBlocks();
    }

    @GetMapping("/validate")
    public boolean isValid() {
        return blockchain.isChainValid();
    }

}
