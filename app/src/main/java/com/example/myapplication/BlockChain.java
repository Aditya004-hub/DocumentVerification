package com.example.myapplication;

import java.util.ArrayList;

public class BlockChain {

    public static ArrayList<Block> blockchain = new ArrayList<>();

    public static void addBlock(Block newBlock) {
        blockchain.add(newBlock);
    }

    public static String getLastHash() {

        if (blockchain.size() == 0) {
            return "0";
        }

        return blockchain.get(blockchain.size() - 1).hash;
    }

    // VERIFY CERTIFICATE
    public static boolean verifyDocument(String hash) {

        for (Block block : blockchain) {
            if (block.data.equals(hash)) {
                return true;
            }
        }

        return false;
    }
}
