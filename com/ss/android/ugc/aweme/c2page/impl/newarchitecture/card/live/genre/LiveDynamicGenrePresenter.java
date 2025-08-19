package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.live.genre;

import X.C2204811BAu;
import X.InterpolatorC836940Wld;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.LinearLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes42.dex */
public final class LiveDynamicGenrePresenter extends LiveGenrePresenter {
    public static final InterpolatorC836940Wld h = new InterpolatorC836940Wld(0.46f, 0.0f, 0.18f, 1.0f);
    public final int e = R.layout.__res_0x7f0d111c;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 208));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 209));

    @Override // com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.live.genre.LiveGenrePresenter, X.AbstractC2204631BAc
    public final int LIZ() {
        return this.e;
    }

    public final LottieAnimationView LJ() {
        return (LottieAnimationView) this.f.getValue();
    }

    @Override // X.AbstractC2204171B8i
    public final void onViewDetached() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate3;
        LottieAnimationView lottieAnimationViewLJ = LJ();
        if (lottieAnimationViewLJ != null && (viewPropertyAnimatorAnimate3 = lottieAnimationViewLJ.animate()) != null) {
            viewPropertyAnimatorAnimate3.cancel();
        }
        View view = (View) this.g.getValue();
        if (view != null && (viewPropertyAnimatorAnimate2 = view.animate()) != null) {
            viewPropertyAnimatorAnimate2.cancel();
        }
        LinearLayout linearLayoutLIZLLL = LIZLLL();
        if (linearLayoutLIZLLL != null && (viewPropertyAnimatorAnimate = linearLayoutLIZLLL.animate()) != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
    }

    @Override // X.AbstractC2204631BAc, X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCardViewCreated(itemView);
        getCardContext().LJIIIZ(Reflection.getOrCreateKotlinClass(C2204811BAu.class), new ALambdaS930S0100000_46(this, 92));
    }
}
