package kotlin.jvm.internal;

import X.C1651970syu;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftGroupViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GroupViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftGroupViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVIGroupViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes39.dex */
public class ALambdaS73S0301000_43 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS73S0301000_43 aLambdaS73S0301000_43) {
        ((GiftGroupViewModel) aLambdaS73S0301000_43.l2).LJJIL((C1651970syu) aLambdaS73S0301000_43.l1, (GroupViewState) aLambdaS73S0301000_43.l0, aLambdaS73S0301000_43.i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS73S0301000_43 aLambdaS73S0301000_43) {
        ((GiftGroupViewModel) aLambdaS73S0301000_43.l2).LJJIL((C1651970syu) aLambdaS73S0301000_43.l1, (GroupViewState) aLambdaS73S0301000_43.l0, aLambdaS73S0301000_43.i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS73S0301000_43 aLambdaS73S0301000_43) {
        ((GiftMVIGroupViewModel) aLambdaS73S0301000_43.l2).LJJIL((C1651970syu) aLambdaS73S0301000_43.l1, (GiftGroupViewState) aLambdaS73S0301000_43.l0, aLambdaS73S0301000_43.i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS73S0301000_43 aLambdaS73S0301000_43) {
        ((GiftMVIGroupViewModel) aLambdaS73S0301000_43.l2).LJJIL((C1651970syu) aLambdaS73S0301000_43.l1, (GiftGroupViewState) aLambdaS73S0301000_43.l0, aLambdaS73S0301000_43.i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS73S0301000_43(GiftGroupViewModel giftGroupViewModel, GiftGroupViewModel giftGroupViewModel2, C1651970syu<GroupViewState> c1651970syu, GroupViewState groupViewState, int i) {
        super(0);
        this.$t = i;
        this.l2 = giftGroupViewModel;
        this.l1 = giftGroupViewModel2;
        this.l0 = c1651970syu;
        this.i3 = groupViewState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS73S0301000_43(GiftMVIGroupViewModel giftMVIGroupViewModel, GiftMVIGroupViewModel giftMVIGroupViewModel2, C1651970syu<GiftGroupViewState> c1651970syu, GiftGroupViewState giftGroupViewState, int i) {
        super(0);
        this.$t = i;
        this.l2 = giftMVIGroupViewModel;
        this.l1 = giftMVIGroupViewModel2;
        this.l0 = c1651970syu;
        this.i3 = giftGroupViewState;
    }
}
