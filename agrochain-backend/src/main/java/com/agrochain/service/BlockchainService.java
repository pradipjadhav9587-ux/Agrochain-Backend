package com.agrochain.service;

import com.agrochain.model.Block;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BlockchainService {

    private List<Block> chain = new ArrayList<>();

    public BlockchainService() {
        chain.add(new Block(0, "Genesis Block", "0"));
    }

    public Block addBlock(String data) {
        Block previousBlock = chain.get(chain.size() - 1);
        Block newBlock = new Block(chain.size(), data, previousBlock.getHash());
        chain.add(newBlock);
        return newBlock;
    }

    public List<Block> getAllBlocks() {
        return chain;
    }

    public boolean isChainValid() {
        for (int i = 1; i < chain.size(); i++) {
            Block current = chain.get(i);
            Block previous = chain.get(i - 1);

            if (!current.getHash().equals(current.calculateHash())) return false;
            if (!current.getPreviousHash().equals(previous.getHash())) return false;
        }
        return true;
    }
}
