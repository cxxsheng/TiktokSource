package com.ss.android.ugc.aweme.common.widget.nestscroll;

import X.C1IQ0;
import X.C1IQ3;
import X.C2310451FPc;
import X.C2387031IPq;
import X.C2387041IPr;
import X.C2387061IPt;
import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.view.animation.DecelerateInterpolator;
import com.ss.android.ugc.aweme.common.widget.nestscroll.interal.ParentViewScrollStateContext;
import com.ss.android.ugc.aweme.common.widget.nestscroll.view.ChildNestScrollLayout;
import com.ss.android.ugc.aweme.common.widget.nestscroll.view.HeadContainerLayout;
import com.ss.android.ugc.aweme.common.widget.nestscroll.view.ParentPullDownView;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes49.dex */
public final class NestedScrollOperationPanel {
    public final C2387041IPr LIZ;
    public final HeadContainerLayout LIZIZ;
    public final ChildNestScrollLayout LIZJ;
    public final ParentPullDownView LIZLLL;

    public final boolean LIZ() {
        ParentViewScrollStateContext sContext$profile_release = this.LIZ.getSContext$profile_release();
        if (Math.abs(sContext$profile_release.LJIIL - sContext$profile_release.LJIIIIZZ) > sContext$profile_release.LIZ) {
            return true;
        }
        return false;
    }

    public final void LIZIZ(boolean z) {
        C1IQ3 nestedScrollProvider$profile_release;
        int iN8;
        if (this.LIZ.getSContext$profile_release().LJIIZILJ >= 0 && (nestedScrollProvider$profile_release = this.LIZ.getNestedScrollProvider$profile_release()) != null && (iN8 = nestedScrollProvider$profile_release.N8()) > 0) {
            C2387041IPr c2387041IPr = this.LIZ;
            C2387061IPt c2387061IPt = c2387041IPr.f;
            if (c2387061IPt != null) {
                c2387061IPt.LIZIZ();
            }
            C2387031IPq c2387031IPq = c2387041IPr.d;
            if (c2387031IPq != null) {
                ParentPullDownView parentPullDownView = c2387031IPq.LJFF.LIZIZ;
                parentPullDownView.a.abortAnimation();
                TimonTransmit.android_view_View_removeCallbacks(parentPullDownView, parentPullDownView.h);
                C1IQ0 c1iq0 = c2387031IPq.LJ;
                ValueAnimator valueAnimator = c1iq0.LJ;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                c1iq0.LJ = null;
                c1iq0.LIZLLL.LJIJJ = false;
            }
            if (z) {
                ValueAnimator valueAnimator2 = C2310451FPc.LIZ;
                int i = this.LIZ.getSContext$profile_release().LJIIZILJ;
                ALambdaS936S0100000_52 aLambdaS936S0100000_52 = new ALambdaS936S0100000_52(this, 124);
                ValueAnimator valueAnimator3 = C2310451FPc.LIZ;
                valueAnimator3.removeAllUpdateListeners();
                valueAnimator3.cancel();
                valueAnimator3.setIntValues(i, iN8);
                valueAnimator3.setDuration(200L);
                valueAnimator3.addUpdateListener(new AUListenerS189S0100000_1(aLambdaS936S0100000_52, 354));
                valueAnimator3.setInterpolator(new DecelerateInterpolator());
                valueAnimator3.start();
                Intrinsics.checkNotNull(valueAnimator3);
                return;
            }
            this.LIZ.scrollTo(0, iN8);
        }
    }

    public NestedScrollOperationPanel(C2387041IPr parentNestedScrollView, HeadContainerLayout headerContainerLayout, ChildNestScrollLayout childNestScrollLayout, ParentPullDownView pullDownView) {
        Intrinsics.checkNotNullParameter(parentNestedScrollView, "parentNestedScrollView");
        Intrinsics.checkNotNullParameter(headerContainerLayout, "headerContainerLayout");
        Intrinsics.checkNotNullParameter(childNestScrollLayout, "childNestScrollLayout");
        Intrinsics.checkNotNullParameter(pullDownView, "pullDownView");
        this.LIZ = parentNestedScrollView;
        this.LIZIZ = headerContainerLayout;
        this.LIZJ = childNestScrollLayout;
        this.LIZLLL = pullDownView;
    }
}
