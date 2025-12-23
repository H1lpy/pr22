package z3;

import java.util.Optional;

public class Practicum {
    public static void main(String[] args) {
        // Доработайте данный метод, чтобы на экран выводилось
        // сообщение в соответствии с заданием

        SearchService searchService = new SearchService();

        Optional<Candy> candyOptional = searchService.search("Африка");

        if(candyOptional.isPresent()){
            Candy candy = candyOptional.get();
            System.out.println("Товар \"" + candy.name + "\" доступен в количестве " + candy.amount + " кг по цене " + candy.price + " руб за кг");
        } else {
            System.out.println("Товар не найден!");
        }
    }
}