package kotlin.jvm.internal;

import X.C04C3;
import X.C04CE;
import X.InterfaceC1107590eos;
import android.view.View;
import com.ss.android.ugc.campaign.coin.manager.BaseCoinManager;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantView;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes12.dex */
public class ALambdaS27S0100001_1 extends Lambda implements Function0 {
    public final int $t;
    public float f1;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS27S0100001_1 aLambdaS27S0100001_1) {
        C04C3 expandProgressView = ((CoinPendantView) aLambdaS27S0100001_1.l0).getExpandProgressView();
        if (expandProgressView != null) {
            expandProgressView.setProgress(aLambdaS27S0100001_1.f1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS27S0100001_1 aLambdaS27S0100001_1) {
        List<View> list = (List) aLambdaS27S0100001_1.l0;
        if (list != null) {
            float f = aLambdaS27S0100001_1.f1;
            for (View view : list) {
                if (view != null && view.getVisibility() == 0) {
                    if (view.getScaleX() != f) {
                        view.setScaleX(f);
                    }
                    if (view.getScaleY() != f) {
                        view.setScaleY(f);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS27S0100001_1 aLambdaS27S0100001_1) {
        InterfaceC1107590eos interfaceC1107590eosInvoke;
        if (aLambdaS27S0100001_1.f1 >= 0.0f) {
            Function0<? extends InterfaceC1107590eos> function0 = ((BaseCoinManager) aLambdaS27S0100001_1.l0).f;
            if (function0 != null && (interfaceC1107590eosInvoke = function0.invoke()) != null) {
                interfaceC1107590eosInvoke.setProgress(aLambdaS27S0100001_1.f1);
            }
            C04CE.LIZIZ.progressChange(aLambdaS27S0100001_1.f1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S0100001_1(CoinPendantView coinPendantView, float f, int i) {
        super(0);
        this.$t = i;
        this.l0 = coinPendantView;
        this.f1 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS27S0100001_1(List list, List<? extends View> list2, float f) {
        super(0);
        this.$t = f;
        this.l0 = list;
        this.f1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S0100001_1(float f, BaseCoinManager baseCoinManager, int i) {
        super(0);
        this.$t = i;
        this.f1 = f;
        this.l0 = baseCoinManager;
    }
}
