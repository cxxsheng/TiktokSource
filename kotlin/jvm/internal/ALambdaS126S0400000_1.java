package kotlin.jvm.internal;

import X.C1030803tn;
import X.C1034103uK;
import X.InterfaceC1033303uC;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.coin.alienation.common_pendant.CommonPendantUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.core.business.BusinessStateHandler;
import com.ss.android.ugc.campaign.coin.alienation.core.business.BusinessStateManager;
import com.ss.android.ugc.campaign.coin.alienation.core.business.BusinessUIProxy;
import com.ss.android.ugc.campaign.coin.alienation.new_pendant_style.NewPendantStyleUIHandler;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantView;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes12.dex */
public class ALambdaS126S0400000_1 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS126S0400000_1 aLambdaS126S0400000_1) {
        if (((CoinPendantConf) aLambdaS126S0400000_1.l0).getPendantCommonCapsule() != null) {
            ((CommonPendantUIHandler) aLambdaS126S0400000_1.l3).LJIIIIZZ((View) aLambdaS126S0400000_1.l2, ((CoinPendantConf) aLambdaS126S0400000_1.l0).getPendantCommonCapsule());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS126S0400000_1 aLambdaS126S0400000_1) {
        if (((CoinPendantConf) aLambdaS126S0400000_1.l0).getPendantCommonCapsule() != null) {
            ((NewPendantStyleUIHandler) aLambdaS126S0400000_1.l3).LJIIL((View) aLambdaS126S0400000_1.l2, ((CoinPendantConf) aLambdaS126S0400000_1.l0).getPendantCommonCapsule());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS126S0400000_1 aLambdaS126S0400000_1) {
        BusinessStateManager businessStateManager = ((BusinessStateHandler) aLambdaS126S0400000_1.l3).a;
        InterfaceC1033303uC curOwner = (InterfaceC1033303uC) aLambdaS126S0400000_1.l2;
        CoinPendantView pendantView = (CoinPendantView) aLambdaS126S0400000_1.l0;
        C1030803tn reason = (C1030803tn) aLambdaS126S0400000_1.l1;
        businessStateManager.getClass();
        Intrinsics.checkNotNullParameter(curOwner, "curOwner");
        Intrinsics.checkNotNullParameter(pendantView, "pendantView");
        Intrinsics.checkNotNullParameter(reason, "reason");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleAppEnterBackground curOwner:");
        sb.append(curOwner);
        campaignLogger.i("BusinessStateManager", StringBuilderCache.release(sb));
        BusinessUIProxy businessUIProxyLIZLLL = businessStateManager.LIZLLL();
        businessUIProxyLIZLLL.getClass();
        campaignLogger.i("BusinessUIProxy", "handleAppEnterBackground");
        View viewLJ = BusinessUIProxy.LJ(pendantView, BusinessUIProxy.LJIIIIZZ(curOwner));
        View viewLJII = BusinessUIProxy.LJII(pendantView, BusinessUIProxy.LJIIJJI(curOwner));
        View viewLJI = BusinessUIProxy.LJI(pendantView, BusinessUIProxy.LJIIIZ(curOwner));
        C1034103uK c1034103uKLJIL = pendantView.LJIL();
        if (!curOwner.LIZLLL().LIZLLL()) {
            businessUIProxyLIZLLL.LJIIJ().LIZLLL(pendantView, false, true, true);
        }
        curOwner.LJIIIIZZ().LIZIZ(viewLJ, viewLJII, viewLJI, reason, c1034103uKLJIL);
        businessUIProxyLIZLLL.LIZ = null;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS126S0400000_1(CoinPendantConf coinPendantConf, NewPendantStyleUIHandler newPendantStyleUIHandler, View view, View view2, int i) {
        super(0);
        this.$t = i;
        this.l0 = coinPendantConf;
        this.l3 = newPendantStyleUIHandler;
        this.l2 = view;
        this.l1 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS126S0400000_1(CoinPendantConf coinPendantConf, CommonPendantUIHandler commonPendantUIHandler, View view, View view2, int i) {
        super(0);
        this.$t = i;
        this.l0 = coinPendantConf;
        this.l3 = commonPendantUIHandler;
        this.l2 = view;
        this.l1 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS126S0400000_1(BusinessStateHandler businessStateHandler, InterfaceC1033303uC interfaceC1033303uC, CoinPendantView coinPendantView, C1030803tn c1030803tn, int i) {
        super(0);
        this.$t = i;
        this.l3 = businessStateHandler;
        this.l2 = interfaceC1033303uC;
        this.l0 = coinPendantView;
        this.l1 = c1030803tn;
    }
}
