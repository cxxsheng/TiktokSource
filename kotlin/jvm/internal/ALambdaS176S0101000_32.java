package kotlin.jvm.internal;

import X.C1652050sz2;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ClickGiftPanelIcon;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.LongClickGiftPanelIcon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes27.dex */
public class ALambdaS176S0101000_32 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS176S0101000_32 aLambdaS176S0101000_32) {
        return Integer.valueOf(RangesKt___RangesKt.coerceIn(aLambdaS176S0101000_32.i1, 0, ((Ref.IntRef) aLambdaS176S0101000_32.l0).element));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS176S0101000_32 aLambdaS176S0101000_32) {
        C1652050sz2 c1652050sz2 = (C1652050sz2) aLambdaS176S0101000_32.l0;
        int iLJIILL = c1652050sz2.LJIILL();
        int i = aLambdaS176S0101000_32.i1;
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(((C1652050sz2) aLambdaS176S0101000_32.l0).LJIIIZ, iArr);
        int i2 = iArr[0];
        int[] iArr2 = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(((C1652050sz2) aLambdaS176S0101000_32.l0).LJIIIZ, iArr2);
        c1652050sz2.LJIILJJIL(new ClickGiftPanelIcon(iLJIILL, i, i2, iArr2[1], ((C1652050sz2) aLambdaS176S0101000_32.l0).LJJJLZIJ.invoke().intValue(), -1, ((C1652050sz2) aLambdaS176S0101000_32.l0).LJJJJJL, false));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS176S0101000_32 aLambdaS176S0101000_32) {
        C1652050sz2 c1652050sz2 = (C1652050sz2) aLambdaS176S0101000_32.l0;
        int iLJIILL = c1652050sz2.LJIILL();
        int i = aLambdaS176S0101000_32.i1;
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(((C1652050sz2) aLambdaS176S0101000_32.l0).LJIIIZ, iArr);
        int i2 = iArr[0];
        int[] iArr2 = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(((C1652050sz2) aLambdaS176S0101000_32.l0).LJIIIZ, iArr2);
        c1652050sz2.LJIILJJIL(new LongClickGiftPanelIcon(iLJIILL, i, i2, iArr2[1], ((C1652050sz2) aLambdaS176S0101000_32.l0).LJJJLZIJ.invoke().intValue(), -1, ((C1652050sz2) aLambdaS176S0101000_32.l0).LJJJJJL, false));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS176S0101000_32(C1652050sz2 c1652050sz2, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = c1652050sz2;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS176S0101000_32(int i, Ref.IntRef intRef, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = intRef;
    }
}
