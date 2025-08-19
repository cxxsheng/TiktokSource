package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.live.genre;

import X.AbstractC2204631BAc;
import android.widget.LinearLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class LiveGenrePresenter extends AbstractC2204631BAc {
    public final int b = R.layout.__res_0x7f0d111b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 211));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 210));

    @Override // X.AbstractC2204631BAc
    public int LIZ() {
        return this.b;
    }

    public final LinearLayout LIZLLL() {
        return (LinearLayout) this.c.getValue();
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardDisplay(CardContextState contextState) {
        LottieAnimationView lottieAnimationView;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        LinearLayout linearLayoutLIZLLL = LIZLLL();
        if (linearLayoutLIZLLL != null && ViewExtensionsKt.isVisibile(linearLayoutLIZLLL) && (lottieAnimationView = (LottieAnimationView) this.d.getValue()) != null) {
            lottieAnimationView.resumeAnimation();
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardGone(CardContextState contextState) {
        LottieAnimationView lottieAnimationView;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardGone(contextState);
        LinearLayout linearLayoutLIZLLL = LIZLLL();
        if (linearLayoutLIZLLL != null && ViewExtensionsKt.isVisibile(linearLayoutLIZLLL) && (lottieAnimationView = (LottieAnimationView) this.d.getValue()) != null) {
            lottieAnimationView.pauseAnimation();
        }
    }
}
