package kotlin.jvm.internal;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes12.dex */
public class ALambdaS2S0312000_1 extends Lambda implements Function0 {
    public final int $t;
    public int i4;
    public int i5;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S0312000_1 aLambdaS2S0312000_1) {
        ViewGroup.LayoutParams layoutParams;
        CoinPendantView coinPendantView;
        Object animatedValue = ((ValueAnimator) aLambdaS2S0312000_1.l2).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        View view = (View) aLambdaS2S0312000_1.l0;
        if (view != null) {
            layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = iIntValue;
            }
        } else {
            layoutParams = null;
        }
        View view2 = (View) aLambdaS2S0312000_1.l0;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        }
        if (!aLambdaS2S0312000_1.z3 && (coinPendantView = (CoinPendantView) aLambdaS2S0312000_1.l1) != null) {
            coinPendantView.setTranslationX(aLambdaS2S0312000_1.i4 - (iIntValue - aLambdaS2S0312000_1.i5));
        }
        CoinPendantView coinPendantView2 = (CoinPendantView) aLambdaS2S0312000_1.l1;
        if (coinPendantView2 != null) {
            coinPendantView2.requestLayout();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S0312000_1 aLambdaS2S0312000_1) {
        ViewGroup.LayoutParams layoutParams;
        CoinPendantView coinPendantView;
        Object animatedValue = ((ValueAnimator) aLambdaS2S0312000_1.l2).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        View view = (View) aLambdaS2S0312000_1.l0;
        if (view != null) {
            layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = iIntValue;
            }
        } else {
            layoutParams = null;
        }
        View view2 = (View) aLambdaS2S0312000_1.l0;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        }
        if (!aLambdaS2S0312000_1.z3 && (coinPendantView = (CoinPendantView) aLambdaS2S0312000_1.l1) != null) {
            coinPendantView.setTranslationX(aLambdaS2S0312000_1.i4 - (iIntValue - aLambdaS2S0312000_1.i5));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0312000_1(ValueAnimator valueAnimator, View view, boolean z, CoinPendantView coinPendantView, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l2 = valueAnimator;
        this.l0 = view;
        this.z3 = z;
        this.l1 = coinPendantView;
        this.i4 = i;
        this.i5 = i2;
    }
}
