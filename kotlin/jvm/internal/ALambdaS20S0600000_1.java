package kotlin.jvm.internal;

import X.C1030803tn;
import X.C1034103uK;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.coin.alienation.common_pendant.CommonPendantUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.new_pendant_style.NewPendantStyleUIHandler;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes12.dex */
public class ALambdaS20S0600000_1 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS20S0600000_1 aLambdaS20S0600000_1, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lottie resource download success ");
        sb.append(zBooleanValue);
        campaignLogger.i("CommonPendantUIHandler", StringBuilderCache.release(sb));
        ((CommonPendantUIHandler) aLambdaS20S0600000_1.l5).LJFF((View) aLambdaS20S0600000_1.l3, (View) aLambdaS20S0600000_1.l1, (C1030803tn) aLambdaS20S0600000_1.l4, (C1034103uK) aLambdaS20S0600000_1.l2, (CoinPendantConf) aLambdaS20S0600000_1.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS20S0600000_1 aLambdaS20S0600000_1, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("1lottie resource download success ");
        sb.append(zBooleanValue);
        campaignLogger.i("CommonPendantUIHandler", StringBuilderCache.release(sb));
        ((NewPendantStyleUIHandler) aLambdaS20S0600000_1.l5).LJIIIZ((View) aLambdaS20S0600000_1.l4, (View) aLambdaS20S0600000_1.l1, (C1030803tn) aLambdaS20S0600000_1.l3, (C1034103uK) aLambdaS20S0600000_1.l2, (CoinPendantConf) aLambdaS20S0600000_1.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S0600000_1(CommonPendantUIHandler commonPendantUIHandler, View view, View view2, C1030803tn c1030803tn, C1034103uK c1034103uK, CoinPendantConf coinPendantConf, int i) {
        super(1);
        this.$t = i;
        this.l5 = commonPendantUIHandler;
        this.l3 = view;
        this.l1 = view2;
        this.l4 = c1030803tn;
        this.l2 = c1034103uK;
        this.l0 = coinPendantConf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S0600000_1(NewPendantStyleUIHandler newPendantStyleUIHandler, View view, View view2, C1030803tn c1030803tn, C1034103uK c1034103uK, CoinPendantConf coinPendantConf, int i) {
        super(1);
        this.$t = i;
        this.l5 = newPendantStyleUIHandler;
        this.l4 = view;
        this.l1 = view2;
        this.l3 = c1030803tn;
        this.l2 = c1034103uK;
        this.l0 = coinPendantConf;
    }
}
