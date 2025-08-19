package kotlin.jvm.internal;

import X.C04CE;
import X.C04CH;
import X.InterfaceC1032403u3;
import android.view.View;
import com.ss.android.ugc.campaign.api.coin.alienation.BusinessUICreatorConstants$CenterBackType;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.coin.alienation.large_amount_open.LargeAmountOpenNormalUIHandler;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes12.dex */
public class ALambdaS82S0400000_1 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS82S0400000_1 aLambdaS82S0400000_1, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((CoinPendantView) aLambdaS82S0400000_1.l3).LJJIJLIJ((View) aLambdaS82S0400000_1.l2, (C04CH) aLambdaS82S0400000_1.l0);
        } else {
            ((CoinPendantView) aLambdaS82S0400000_1.l3).LJJ((View.OnClickListener) aLambdaS82S0400000_1.l1, (View) aLambdaS82S0400000_1.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS82S0400000_1 aLambdaS82S0400000_1, Object obj) {
        ((Boolean) obj).booleanValue();
        C04CE c04ce = C04CE.LIZIZ;
        c04ce.extendAnimationHelper().LIZJ((View) aLambdaS82S0400000_1.l0, true);
        InterfaceC1032403u3 interfaceC1032403u3PendantUIHelper = c04ce.pendantUIHelper();
        if (interfaceC1032403u3PendantUIHelper != null) {
            interfaceC1032403u3PendantUIHelper.LIZLLL((View) aLambdaS82S0400000_1.l0, BusinessUICreatorConstants$CenterBackType.BLACK_WITH_STROKE);
        }
        InterfaceC1032403u3 interfaceC1032403u3PendantUIHelper2 = c04ce.pendantUIHelper();
        if (interfaceC1032403u3PendantUIHelper2 != null) {
            interfaceC1032403u3PendantUIHelper2.LIZ((View) aLambdaS82S0400000_1.l0, true);
        }
        ((LargeAmountOpenNormalUIHandler) aLambdaS82S0400000_1.l3).LJFF((View) aLambdaS82S0400000_1.l1, (CoinPendantConf) aLambdaS82S0400000_1.l2, false);
        ((LargeAmountOpenNormalUIHandler) aLambdaS82S0400000_1.l3).LIZIZ = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0400000_1(CoinPendantView coinPendantView, View view, C04CH c04ch, View.OnClickListener onClickListener, int i) {
        super(1);
        this.$t = i;
        this.l3 = coinPendantView;
        this.l2 = view;
        this.l0 = c04ch;
        this.l1 = onClickListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0400000_1(View view, LargeAmountOpenNormalUIHandler largeAmountOpenNormalUIHandler, View view2, CoinPendantConf coinPendantConf, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
        this.l3 = largeAmountOpenNormalUIHandler;
        this.l1 = view2;
        this.l2 = coinPendantConf;
    }
}
