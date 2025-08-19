package kotlin.jvm.internal;

import X.C1651970syu;
import X.C17MI;
import X.C17SY;
import X.C21074317Sg;
import X.C21118917dw;
import com.bytedance.android.live.profit.redpacket.RedPacketHybridService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftSearchViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVISearchViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIVerticalListViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes39.dex */
public class ALambdaS317S0300000_43 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS317S0300000_43 aLambdaS317S0300000_43) {
        ((C21118917dw) aLambdaS317S0300000_43.l2).j = true;
        ((C21118917dw) aLambdaS317S0300000_43.l2).LJIIJ((Function0) aLambdaS317S0300000_43.l1, false);
        ((C21118917dw) aLambdaS317S0300000_43.l2).j = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS317S0300000_43 aLambdaS317S0300000_43) {
        ((GiftMVISearchViewModel) aLambdaS317S0300000_43.l2).LJJIJL((C1651970syu) aLambdaS317S0300000_43.l1, (GiftSearchViewState) aLambdaS317S0300000_43.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS317S0300000_43 aLambdaS317S0300000_43) {
        ((GiftMVIVerticalListViewModel) aLambdaS317S0300000_43.l2).LJJIL((C1651970syu) aLambdaS317S0300000_43.l1, (GiftVerticalState) aLambdaS317S0300000_43.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS317S0300000_43 aLambdaS317S0300000_43) {
        String str;
        C21074317Sg c21074317Sg = (C21074317Sg) aLambdaS317S0300000_43.l1;
        C17MI c17mi = c21074317Sg.LIZ;
        if (c17mi != null) {
            c17mi.dispose();
        }
        c21074317Sg.LIZJ.dispose();
        List<String> list = ((RedPacketHybridService) aLambdaS317S0300000_43.l2).d;
        C17SY c17sy = (C17SY) aLambdaS317S0300000_43.l0;
        if (c17sy != null) {
            str = c17sy.LIZ;
        } else {
            str = null;
        }
        TypeIntrinsics.asMutableCollection(list).remove(str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS317S0300000_43(GiftMVIVerticalListViewModel giftMVIVerticalListViewModel, GiftMVIVerticalListViewModel giftMVIVerticalListViewModel2, C1651970syu<GiftVerticalState> c1651970syu, GiftVerticalState giftVerticalState) {
        super(0);
        this.$t = giftVerticalState;
        this.l2 = giftMVIVerticalListViewModel;
        this.l1 = giftMVIVerticalListViewModel2;
        this.l0 = c1651970syu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS317S0300000_43(C21074317Sg c21074317Sg, RedPacketHybridService redPacketHybridService, C17SY c17sy, int i) {
        super(0);
        this.$t = i;
        this.l1 = c21074317Sg;
        this.l2 = redPacketHybridService;
        this.l0 = c17sy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS317S0300000_43(GiftMVISearchViewModel giftMVISearchViewModel, GiftMVISearchViewModel giftMVISearchViewModel2, C1651970syu<GiftSearchViewState> c1651970syu, GiftSearchViewState giftSearchViewState) {
        super(0);
        this.$t = giftSearchViewState;
        this.l2 = giftMVISearchViewModel;
        this.l1 = giftMVISearchViewModel2;
        this.l0 = c1651970syu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS317S0300000_43(C21118917dw c21118917dw, List list, Function0 function0, int i) {
        super(0);
        this.$t = i;
        this.l2 = c21118917dw;
        this.l0 = list;
        this.l1 = function0;
    }
}
