package lab9;

import lab9.dip.EmailSender;
import lab9.dip.MessageSender;
import lab9.dip.NotificationService;
import lab9.dip.SmsSender;
import lab9.isp.OldPrinter;
import lab9.isp.Printer;
import lab9.lsp.Bird;
import lab9.lsp.Flyable;
import lab9.lsp.Penguin;
import lab9.lsp.Sparrow;
import lab9.ocp.*;
import lab9.srp.ReportManager;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        System.out.println("--- SRP ---");
        ReportManager manager = new ReportManager();
        manager.generateReport(List.of(5, 10, 15, 20));


        System.out.println("\n--- OCP ---");
        DiscountCalculator calculator = new DiscountCalculator();
        System.out.println("Regular: " + calculator.calculateDiscount(1000, new RegularDiscount()));
        System.out.println("VIP: " + calculator.calculateDiscount(1000, new VipDiscount()));
        System.out.println("Super VIP: " + calculator.calculateDiscount(1000, new SuperVipDiscount()));


        System.out.println("\n--- LSP ---");
        displayBird(new Sparrow());
        displayBird(new Penguin()); // Теперь работает без исключений!


        System.out.println("\n--- ISP ---");
        Printer printer = new OldPrinter();
        printer.print("Отчёт за неделю");


        System.out.println("\n--- DIP ---");

        MessageSender emailSender = new EmailSender();
        NotificationService emailService = new NotificationService(emailSender);
        emailService.send("Ваш заказ готов к выдаче!");


        MessageSender smsSender = new SmsSender();
        NotificationService smsService = new NotificationService(smsSender);
        smsService.send("Ваш заказ готов к выдаче (SMS)!");
    }

    public static void displayBird(Bird bird) {
        bird.eat();
        if (bird instanceof Flyable flyableBird) {
            flyableBird.fly();
        }
    }
}