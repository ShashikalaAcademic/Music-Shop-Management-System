package Model;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class test {

    public static void main(String[] args) {
        Date date = new Date();
        SimpleDateFormat DateFor = new SimpleDateFormat("MM/dd/yyyy");
        String stringDate = DateFor.format(date);
        System.out.println("Date Format with MM/dd/yyyy : " + stringDate);
        DateFor = new SimpleDateFormat("dd-M-yyyy hh:mm:ss");
        stringDate = DateFor.format(date);
        System.out.println("Date Format with dd-M-yyyy hh:mm:ss : " + stringDate);
        DateFor = new SimpleDateFormat("dd MMMM yyyy");
        stringDate = DateFor.format(date);
        System.out.println("Date Format with dd MMMM yyyy : " + stringDate);
        DateFor = new SimpleDateFormat("dd MMMM yyyy zzzz");
        stringDate = DateFor.format(date);
        System.out.println("Date Format with dd MMMM yyyy zzzz : " + stringDate);
        DateFor = new SimpleDateFormat("E, dd MMM yyyy HH:mm:ss z");
        stringDate = DateFor.format(date);
        System.out.println("Date Format with E, dd MMM yyyy HH:mm:ss z :" + stringDate);
    }
}
