package lotto.view.output;

import java.util.List;
import lotto.domain.Lotto;

public class OutputView {
    private static final String PURCHASE_COUNT_MESSAGE = "%n%d개를 구매했습니다.\n";

    public void printPurchaseCount(int count) {
        System.out.printf(PURCHASE_COUNT_MESSAGE, count);
    }

    public void printLotto(List<Lotto> lottos) {
        lottos.forEach(lotto -> {
            List<Integer> numbers = lotto.getNumbers();
            System.out.println(numbers.toString());
        });
    }

    public void printErrorMessage(String message) {
        System.out.println(message);
    }
}
