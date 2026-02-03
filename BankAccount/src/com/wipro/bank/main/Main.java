package com.wipro.bank.main;

import com.wipro.bank.bean.TransferBean;
import com.wipro.bank.service.BankService;

public class Main {

    public static void main(String[] args) {

        BankService bankService = new BankService();

        System.out.println(bankService.checkBalance("A104"));

        TransferBean transferBean = new TransferBean();
        transferBean.setFromAccountNumber("A104");
        transferBean.setToAccountNumber("A101");
        transferBean.setAmount(100);
        transferBean.setDateOfTransaction(new java.util.Date());

        System.out.println(bankService.transfer(transferBean));
    }
}
