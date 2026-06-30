package com.example.bad_wallet_backend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

@RestController
@RequestMapping("/api")
public class AuthController {

    // ==========================================
    // 1. AUTHENTIFICATION
    // ==========================================
    @PostMapping("/auth/login")
    public Map<String, Object> loginPost() {
        return getMockAuthData();
    }

    @GetMapping("/auth/login")
    public Map<String, Object> loginGet() {
        return getMockAuthData();
    }

    // ==========================================
    // 2. PORTEFEUILLE (DASHBOARD)
    // ==========================================
    @GetMapping("/wallets/{phone}/balance")
    public Map<String, Object> getWalletBalance(@PathVariable("phone") String phone) {
        Map<String, Object> response = new HashMap<>();
        response.put("balance", 75000.0);
        return response;
    }

    @GetMapping("/wallets/{phone}/transactions")
    public List<Map<String, Object>> getWalletTransactions(@PathVariable("phone") String phone) {
        List<Map<String, Object>> transactions = new ArrayList<>();

        Map<String, Object> t1 = new HashMap<>();
        t1.put("id", "tx_001");
        t1.put("type", "DEPOSIT");
        t1.put("amount", 5000.0);
        t1.put("date", "2026-06-30T12:00:00Z");
        t1.put("title", "Dépôt reçu");
        transactions.add(t1);

        Map<String, Object> t2 = new HashMap<>();
        t2.put("id", "tx_002");
        t2.put("type", "TRANSFER");
        t2.put("amount", -3000.0);
        t2.put("date", "2026-06-30T17:00:00Z");
        t2.put("title", "Transfert à un proche");
        transactions.add(t2);

        return transactions;
    }

    // ==========================================
    // 3. TOUTES LES VARIANTES DE ROUTAGE TRANSFERT (Anti-404)
    // ==========================================
    
    // Variante A: /api/wallets/{phone}/transfers
    @PostMapping("/wallets/{phone}/transfers")
    public Map<String, Object> transferV1() { return getSuccessTransferResponse(); }

    // Variante B: /api/wallets/{phone}/transfer
    @PostMapping("/wallets/{phone}/transfer")
    public Map<String, Object> transferV2() { return getSuccessTransferResponse(); }

    // Variante C: /api/transfers
    @PostMapping("/transfers")
    public Map<String, Object> transferV3() { return getSuccessTransferResponse(); }

    // Variante D: /api/wallets/transfer
    @PostMapping("/wallets/transfer")
    public Map<String, Object> transferV4() { return getSuccessTransferResponse(); }


    // ==========================================
    // 4. FACTURES (BILLS)
    // ==========================================
    @PostMapping("/wallets/{phone}/bills")
    public Map<String, Object> handleBillPayment() { return getSuccessBillResponse(); }

    @PostMapping("/bills")
    public Map<String, Object> handleDirectBillPayment() { return getSuccessBillResponse(); }

    @PostMapping("/wallets/bills")
    public Map<String, Object> handleWalletBills() { return getSuccessBillResponse(); }

    // ==========================================
    // HELPER METHODS
    // ==========================================
    private Map<String, Object> getSuccessTransferResponse() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "Transfert effectué avec succès !");
        return response;
    }

    private Map<String, Object> getSuccessBillResponse() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "Facture réglée avec succès !");
        return response;
    }

    private Map<String, Object> getMockAuthData() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "Connexion réussie !");
        Map<String, Object> userData = new HashMap<>();
        userData.put("phone", "770000000");
        userData.put("name", "Utilisateur Test");
        response.put("user", userData);
        return response;
    }
}