package com.ss.android.ugc.aweme.feed.ui.comps;

import X.C2209551BTa;
import X.InterfaceC1659530tB6;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FamiliarCompOpDismissTitle extends FamiliarAbsComp {
    public View o;
    public View p;
    public AnimatorSet q;

    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp
    public final boolean LJLJI() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FamiliarCompOpDismissTitle";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarCompOpDismissTitle(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0040  */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDismissTitleTabEvent(X.C2209551BTa r5) {
        /*
            r4 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper.LIZ()
            r1 = 0
            if (r0 != 0) goto L1d
            X.15iR r0 = X.C20637215iR.LIZ
            X.15iX r0 = r0.LIZ()
            if (r0 == 0) goto L1d
            android.view.ViewGroup r0 = r0.getLayout()
        L18:
            r4.o = r0
            if (r0 != 0) goto L1f
            return
        L1d:
            r0 = r1
            goto L18
        L1f:
            int r0 = r0.getVisibility()
            r3 = 1
            if (r0 != 0) goto L40
            android.view.View r0 = r4.o
            if (r0 == 0) goto L32
            float r0 = r0.getAlpha()
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
        L32:
            r0 = 1065353216(0x3f800000, float:1.0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L40
            r1 = 1
        L3b:
            boolean r0 = r5.LIZ
            if (r1 != r0) goto L42
            return
        L40:
            r1 = 0
            goto L3b
        L42:
            if (r0 == 0) goto L55
            com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService r2 = com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService.INSTANCE
            androidx.fragment.app.FragmentActivity r1 = r4.LJJLIIJ()
            java.lang.String r0 = r4.getEventType()
            boolean r0 = r2.isPinchStableView(r1, r0)
            if (r0 == 0) goto L55
            return
        L55:
            android.animation.AnimatorSet r0 = r4.q
            if (r0 == 0) goto L66
            boolean r0 = r0.isRunning()
            if (r0 != r3) goto L66
            android.animation.AnimatorSet r0 = r4.q
            if (r0 == 0) goto L66
            r0.cancel()
        L66:
            android.animation.AnimatorSet r0 = new android.animation.AnimatorSet
            r0.<init>()
            r4.q = r0
            android.view.View r0 = r4.o
            if (r0 == 0) goto L9e
            android.animation.ObjectAnimator r3 = LJLJJLL(r5, r0)
            int r0 = r5.LIZIZ
            if (r0 != 0) goto Lae
            android.animation.AnimatorSet r2 = r4.q
            if (r2 == 0) goto L82
            r0 = 300(0x12c, double:1.48E-321)
            r2.setDuration(r0)
        L82:
            android.view.View r0 = r4.p
            if (r0 == 0) goto L9f
            android.animation.ObjectAnimator r1 = LJLJJLL(r5, r0)
            android.animation.AnimatorSet r0 = r4.q
            if (r0 == 0) goto L97
            android.animation.AnimatorSet$Builder r0 = r0.play(r3)
            if (r0 == 0) goto L97
            r0.with(r1)
        L97:
            android.animation.AnimatorSet r0 = r4.q
            if (r0 == 0) goto L9e
            r0.start()
        L9e:
            return
        L9f:
            android.animation.AnimatorSet r0 = r4.q
            if (r0 == 0) goto La6
            r0.play(r3)
        La6:
            android.animation.AnimatorSet r0 = r4.q
            if (r0 == 0) goto L9e
            r0.start()
            return
        Lae:
            android.animation.AnimatorSet r2 = r4.q
            if (r2 == 0) goto L82
            r0 = 150(0x96, double:7.4E-322)
            r2.setDuration(r0)
            goto L82
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.comps.FamiliarCompOpDismissTitle.onDismissTitleTabEvent(X.1BTa):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super.onViewCreated(view, bundle);
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h_t);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public static ObjectAnimator LJLJJLL(C2209551BTa c2209551BTa, View view) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        if (!c2209551BTa.LIZ) {
            if (c2209551BTa.LIZIZ == 0) {
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationY", view.getTranslationY(), -view.getHeight());
            } else {
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
            }
            Intrinsics.checkNotNull(objectAnimatorOfFloat2);
            return objectAnimatorOfFloat2;
        }
        view.setVisibility(0);
        if (c2209551BTa.LIZIZ == 0) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", view.getTranslationY(), 0.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        }
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }
}
