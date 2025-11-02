package lotto.controller;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoGenerator;
import lotto.view.input.InputView;
import lotto.view.output.OutputView;

public class LottoController {
    private final InputView input = new InputView();
    private final OutputView output = new OutputView();
    private final LottoGenerator lottoGenerator = new LottoGenerator();

    public void run(){
        Integer purchase = readPurchaseAmount();
        List<Lotto> purchasedLotto = lottoGenerator.generateLotto(purchase);

        output.printPurchaseCount(purchasedLotto.size());
        output.printLotto(purchasedLotto);

        Lotto winningLotto = readWinningLotto();

        readBonusNumber(winningLotto);
    }

    private Integer readPurchaseAmount(){
        while(true){
            try{
                return input.readInputPurchase();
            } catch (IllegalArgumentException e){
                output.printErrorMessage(e.getMessage());
            }
        }
    }

    private Lotto readWinningLotto(){
        while(true){
            try{
                return input.readInputLotto();
            } catch (IllegalArgumentException e){
                output.printErrorMessage(e.getMessage());
            }
        }
    }

    private void readBonusNumber(Lotto lotto){
        while(true){
            try{
                input.readInputBonus(lotto);
                return;
            } catch (IllegalArgumentException e){
                output.printErrorMessage(e.getMessage());
            }
        }
    }
}
