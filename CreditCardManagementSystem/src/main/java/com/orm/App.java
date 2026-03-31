package com.orm;

import java.sql.Date;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.orm.dao.BillDao;
import com.orm.dao.CreditCardDao;
import com.orm.dao.CustomerDao;
import com.orm.dao.PaymentDao;
import com.orm.dao.TransactionDao;
import com.orm.entity.Bill;
import com.orm.entity.CreditCard;
import com.orm.entity.Customer;
import com.orm.entity.Payment;
import com.orm.entity.Transaction;

public class App {

	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");

		CustomerDao customerDao = context.getBean("customerDao", CustomerDao.class);
		CreditCardDao creditCardDao = context.getBean("creditCardDao", CreditCardDao.class);
		TransactionDao transactionDao = context.getBean("transactionDao", TransactionDao.class);
		BillDao billDao = context.getBean("billDao", BillDao.class);
		PaymentDao paymentDao = context.getBean("paymentDao", PaymentDao.class);

		Scanner sc = new Scanner(System.in);

		while (true) {

			System.out.println("\n===== CREDIT CARD MANAGEMENT SYSTEM =====");
			System.out.println("1. Register Customer");
			System.out.println("2. Apply for Credit Card");
			System.out.println("3. View Credit Card Details");
			System.out.println("4. Make Transaction");
			System.out.println("5. View Transactions");
			System.out.println("6. Generate Bill");
			System.out.println("7. Pay Bill");
			System.out.println("8. Exit");

			System.out.print("Enter your choice: ");
			int choice = sc.nextInt();

			switch (choice) {

			// 1 Register Customer
			case 1:

			    sc.nextLine(); // clear buffer

			    Customer customer = new Customer();

			    System.out.print("Enter Name: ");
			    customer.setName(sc.nextLine());

			    System.out.print("Enter Email: ");
			    customer.setEmail(sc.nextLine());

			    System.out.print("Enter Mobile: ");
			    customer.setMobile(sc.nextLine());

			    System.out.print("Enter Address: ");
			    customer.setAddress(sc.nextLine());

			    int cid = customerDao.saveCustomer(customer);

			    System.out.println("Customer Registered with ID: " + cid);

			break;

			// 2 Apply Credit Card
			case 2:

				CreditCard card = new CreditCard();

				System.out.print("Enter Customer ID: ");
				int customerId = sc.nextInt();

				System.out.print("Enter Credit Limit: ");
				double limit = sc.nextDouble();

				// auto card number
				String cardNumber = "4532" + (10000000 + new Random().nextInt(90000000));

				card.setCardNumber(cardNumber);
				card.setCreditLimit(limit);
				card.setAvailableLimit(limit);
				card.setCustomerId(customerId);

				int cardId = creditCardDao.saveCard(card);

				System.out.println("Credit Card Created!");
				System.out.println("Card ID: " + cardId);
				System.out.println("Card Number: " + cardNumber);

				break;

			// 3 View Credit Card
			case 3:

				System.out.print("Enter Card ID: ");
				int viewId = sc.nextInt();

				CreditCard c = creditCardDao.getCard(viewId);

				if (c != null) {

					System.out.println("Card Number: " + c.getCardNumber());
					System.out.println("Credit Limit: " + c.getCreditLimit());
					System.out.println("Available Limit: " + c.getAvailableLimit());
					System.out.println("Customer ID: " + c.getCustomerId());

				} else {
					System.out.println("Card not found!");
				}

				break;

			// 4 Make Transaction
			case 4:

				System.out.print("Enter Card ID: ");
				int tcard = sc.nextInt();

				CreditCard card1 = creditCardDao.getCard(tcard);

				if (card1 == null) {
					System.out.println("Card not found!");
					break;
				}

				System.out.print("Enter Amount: ");
				double amount = sc.nextDouble();

				if (amount > card1.getAvailableLimit()) {
					System.out.println("Transaction declined! Insufficient credit limit.");
					break;
				}

				System.out.print("Enter Merchant: ");
				String merchant = sc.next();

				Transaction transaction = new Transaction();

				transaction.setCardId(tcard);
				transaction.setAmount(amount);
				transaction.setMerchant(merchant);
				transaction.setDate(new Date(System.currentTimeMillis()));

				transactionDao.saveTransaction(transaction);

				// update available limit
				card1.setAvailableLimit(card1.getAvailableLimit() - amount);
				creditCardDao.updateCard(card1);

				System.out.println("Transaction Successful!");

				break;

			// 5 View Transactions
			case 5:

				System.out.print("Enter Card ID: ");
				int cid1 = sc.nextInt();

				List<Transaction> list = transactionDao.getAllTransactions();

				for (Transaction t : list) {

					if (t.getCardId() == cid1) {

						System.out.println("-----------------------");
						System.out.println("Transaction ID: " + t.getTransactionId());
						System.out.println("Amount: " + t.getAmount());
						System.out.println("Merchant: " + t.getMerchant());
						System.out.println("Date: " + t.getDate());
					}
				}

				break;

			// 6 Generate Bill
			case 6:

				Bill bill = new Bill();

				System.out.print("Enter Card ID: ");
				int billCard = sc.nextInt();

				System.out.print("Enter Bill Amount: ");
				double total = sc.nextDouble();

				bill.setCardId(billCard);
				bill.setTotalAmount(total);
				bill.setBillDate(new Date(System.currentTimeMillis()));
				bill.setDueDate(new Date(System.currentTimeMillis()));

				int billId = billDao.saveBill(bill);

				System.out.println("Bill Generated with ID: " + billId);

				break;

			// 7 Pay Bill
			case 7:

				System.out.print("Enter Bill ID: ");
				int billid = sc.nextInt();

				Bill bill1 = billDao.getBill(billid);

				if (bill1 == null) {
					System.out.println("Bill not found!");
					break;
				}

				System.out.print("Enter Payment Amount: ");
				double payAmount = sc.nextDouble();

				Payment payment = new Payment();

				payment.setBillId(billid);
				payment.setAmount(payAmount);
				payment.setPaymentDate(new Date(System.currentTimeMillis()));

				paymentDao.savePayment(payment);

				// restore credit limit
				CreditCard card2 = creditCardDao.getCard(bill1.getCardId());

				card2.setAvailableLimit(card2.getAvailableLimit() + payAmount);

				creditCardDao.updateCard(card2);

				System.out.println("Payment Successful!");

				break;

			case 8:
				System.out.println("Thank you!");
				System.exit(0);

			default:
				System.out.println("Invalid choice!");
			}
		}
	}
}