package kotlin.jvm.internal;

import X.C1030803tn;
import X.C1034103uK;
import android.view.View;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.share_fission.feed.quick.root.pendant.bottom.PendantBottomPresenter;
import com.ss.android.ugc.aweme.share_fission.model.PendantAwardData;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantCenterText;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfCenterLottie;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfCenterPicture;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfNextAction;
import com.ss.android.ugc.campaign.coin.alienation.common_pendant.CommonPendantUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.new_pendant_style.NewPendantStyleUIHandler;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes12.dex */
public class ALambdaS4S0600000_1 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S0600000_1 aLambdaS4S0600000_1) {
        View view;
        PendantAwardData pendantAwardData = (PendantAwardData) aLambdaS4S0600000_1.l0;
        if (pendantAwardData.LIZ == PendantAwardData.TaskStatus.DONE) {
            ((PendantBottomPresenter) aLambdaS4S0600000_1.l5).U();
            view = (DuxTextView) aLambdaS4S0600000_1.l3;
        } else {
            ((PendantBottomPresenter) aLambdaS4S0600000_1.l5).V(pendantAwardData);
            view = (View) aLambdaS4S0600000_1.l4;
        }
        PendantBottomPresenter pendantBottomPresenter = (PendantBottomPresenter) aLambdaS4S0600000_1.l5;
        DuxTextView duxTextView = (DuxTextView) aLambdaS4S0600000_1.l1;
        ALambdaS276S0300000_1 aLambdaS276S0300000_1 = new ALambdaS276S0300000_1(pendantBottomPresenter, (PendantBottomPresenter) view, (View) aLambdaS4S0600000_1.l2, (Function0<Unit>) 10);
        pendantBottomPresenter.getClass();
        PendantBottomPresenter.W(duxTextView, view, aLambdaS276S0300000_1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S0600000_1 aLambdaS4S0600000_1) {
        CoinPendantConfNextAction nextAction;
        boolean z;
        CoinPendantConfBubble bubble;
        CoinPendantConf coinPendantConf = (CoinPendantConf) aLambdaS4S0600000_1.l0;
        CoinPendantConfCenterLottie centerLottie = null;
        if (coinPendantConf != null && (nextAction = coinPendantConf.getNextAction()) != null && nextAction.getBubble() != null) {
            CommonPendantUIHandler commonPendantUIHandler = (CommonPendantUIHandler) aLambdaS4S0600000_1.l5;
            CoinPendantConfNextAction nextAction2 = ((CoinPendantConf) aLambdaS4S0600000_1.l0).getNextAction();
            if (nextAction2 != null && nextAction2.getCenterLottie() != null) {
                z = true;
            } else {
                z = false;
            }
            commonPendantUIHandler.LIZLLL = z;
            CommonPendantUIHandler commonPendantUIHandler2 = (CommonPendantUIHandler) aLambdaS4S0600000_1.l5;
            View view = (View) aLambdaS4S0600000_1.l3;
            View view2 = (View) aLambdaS4S0600000_1.l1;
            C1030803tn c1030803tn = (C1030803tn) aLambdaS4S0600000_1.l4;
            C1034103uK c1034103uK = (C1034103uK) aLambdaS4S0600000_1.l2;
            CoinPendantConfNextAction nextAction3 = ((CoinPendantConf) aLambdaS4S0600000_1.l0).getNextAction();
            if (nextAction3 != null) {
                bubble = nextAction3.getBubble();
            } else {
                bubble = null;
            }
            CoinPendantConfNextAction nextAction4 = ((CoinPendantConf) aLambdaS4S0600000_1.l0).getNextAction();
            if (nextAction4 != null) {
                centerLottie = nextAction4.getCenterLottie();
            }
            commonPendantUIHandler2.LJ(view, view2, c1030803tn, c1034103uK, new CoinPendantConf(null, null, centerLottie, bubble, null, null, null, null, null, null, null, null, null, false, null, null, ((CoinPendantConf) aLambdaS4S0600000_1.l0).getLogExtra(), null, null, null, null, false, ""), new ALambdaS126S0400000_1((CoinPendantConf) aLambdaS4S0600000_1.l0, (CommonPendantUIHandler) aLambdaS4S0600000_1.l5, (View) aLambdaS4S0600000_1.l3, (View) aLambdaS4S0600000_1.l1, 0));
        } else {
            CoinPendantConf coinPendantConf2 = (CoinPendantConf) aLambdaS4S0600000_1.l0;
            if (coinPendantConf2 != null && coinPendantConf2.getPendantCommonCapsule() != null) {
                ((CommonPendantUIHandler) aLambdaS4S0600000_1.l5).LJIIIIZZ((View) aLambdaS4S0600000_1.l3, ((CoinPendantConf) aLambdaS4S0600000_1.l0).getPendantCommonCapsule());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS4S0600000_1 aLambdaS4S0600000_1) {
        CoinPendantConfBubble bubble;
        CoinPendantConfCenterLottie centerLottie;
        CoinPendantCenterText centerText;
        CoinPendantConfCenterPicture centerPicture;
        CoinPendantConf coinPendantConf = (CoinPendantConf) aLambdaS4S0600000_1.l0;
        Map<String, Object> logExtra = null;
        if (coinPendantConf != null && coinPendantConf.getNextAction() != null && ((CoinPendantConf) aLambdaS4S0600000_1.l0).getCountVideoTask() != null) {
            NewPendantStyleUIHandler newPendantStyleUIHandler = (NewPendantStyleUIHandler) aLambdaS4S0600000_1.l5;
            View view = (View) aLambdaS4S0600000_1.l4;
            View view2 = (View) aLambdaS4S0600000_1.l1;
            C1030803tn c1030803tn = (C1030803tn) aLambdaS4S0600000_1.l3;
            C1034103uK c1034103uK = (C1034103uK) aLambdaS4S0600000_1.l2;
            CoinPendantConfNextAction nextAction = ((CoinPendantConf) aLambdaS4S0600000_1.l0).getNextAction();
            if (nextAction != null) {
                bubble = nextAction.getBubble();
            } else {
                bubble = null;
            }
            CoinPendantConfNextAction nextAction2 = ((CoinPendantConf) aLambdaS4S0600000_1.l0).getNextAction();
            if (nextAction2 != null) {
                centerLottie = nextAction2.getCenterLottie();
            } else {
                centerLottie = null;
            }
            CoinPendantConfNextAction nextAction3 = ((CoinPendantConf) aLambdaS4S0600000_1.l0).getNextAction();
            if (nextAction3 != null) {
                centerText = nextAction3.getCenterText();
            } else {
                centerText = null;
            }
            CoinPendantConfNextAction nextAction4 = ((CoinPendantConf) aLambdaS4S0600000_1.l0).getNextAction();
            if (nextAction4 != null) {
                centerPicture = nextAction4.getCenterPicture();
            } else {
                centerPicture = null;
            }
            CoinPendantConfNextAction nextAction5 = ((CoinPendantConf) aLambdaS4S0600000_1.l0).getNextAction();
            if (nextAction5 != null) {
                logExtra = nextAction5.getLogExtra();
            }
            newPendantStyleUIHandler.LJ(view, view2, c1030803tn, c1034103uK, new CoinPendantConf(((CoinPendantConf) aLambdaS4S0600000_1.l0).getAnimationType(), centerPicture, centerLottie, bubble, null, null, centerText, null, null, null, null, null, null, false, null, null, logExtra, null, null, null, null, false, ""), new ALambdaS126S0400000_1((CoinPendantConf) aLambdaS4S0600000_1.l0, (NewPendantStyleUIHandler) aLambdaS4S0600000_1.l5, (View) aLambdaS4S0600000_1.l4, (View) aLambdaS4S0600000_1.l1, 2));
        } else {
            CoinPendantConf coinPendantConf2 = (CoinPendantConf) aLambdaS4S0600000_1.l0;
            if (coinPendantConf2 != null && coinPendantConf2.getPendantCommonCapsule() != null) {
                ((NewPendantStyleUIHandler) aLambdaS4S0600000_1.l5).LJIIL((View) aLambdaS4S0600000_1.l4, ((CoinPendantConf) aLambdaS4S0600000_1.l0).getPendantCommonCapsule());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S0600000_1(PendantAwardData pendantAwardData, PendantAwardData pendantAwardData2, PendantBottomPresenter pendantBottomPresenter, DuxTextView duxTextView, View view, DuxTextView duxTextView2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l0 = pendantAwardData;
        this.l5 = pendantAwardData2;
        this.l3 = pendantBottomPresenter;
        this.l4 = duxTextView;
        this.l1 = view;
        this.l2 = duxTextView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S0600000_1(CoinPendantConf coinPendantConf, NewPendantStyleUIHandler newPendantStyleUIHandler, View view, View view2, C1030803tn c1030803tn, C1034103uK c1034103uK, int i) {
        super(0);
        this.$t = i;
        this.l0 = coinPendantConf;
        this.l5 = newPendantStyleUIHandler;
        this.l4 = view;
        this.l1 = view2;
        this.l3 = c1030803tn;
        this.l2 = c1034103uK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S0600000_1(CoinPendantConf coinPendantConf, CommonPendantUIHandler commonPendantUIHandler, View view, View view2, C1030803tn c1030803tn, C1034103uK c1034103uK, int i) {
        super(0);
        this.$t = i;
        this.l0 = coinPendantConf;
        this.l5 = commonPendantUIHandler;
        this.l3 = view;
        this.l1 = view2;
        this.l4 = c1030803tn;
        this.l2 = c1034103uK;
    }
}
