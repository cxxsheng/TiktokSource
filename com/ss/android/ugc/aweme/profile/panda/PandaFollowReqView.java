package com.ss.android.ugc.aweme.profile.panda;

import X.C08CP;
import X.C098S;
import X.C10TV;
import X.C19335210dv;
import X.C19348710g6;
import X.C556160Lkp;
import X.InterpolatorC699100RNp;
import Y.AObjectS175S0100000_38;
import Y.AObjectS91S0200000_38;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class PandaFollowReqView extends C10TV {
    public final String d = "PandaFollowReqView";
    public boolean e;
    public C19335210dv f;
    public ViewGroup g;

    @Override // X.C10TV
    public final void LJJIIZI() {
        this.e = false;
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // X.C10TV
    public final String LJJIJIL() {
        return this.d;
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        ViewGroup viewGroup = this.g;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFollowReqViewContainer");
            return null;
        }
        return viewGroup;
    }

    @Override // X.C10TV
    public final void LJJJZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        LJJLJLI(user);
    }

    public final void LJJLJ(final boolean z) {
        Boolean boolValueOf;
        ObjectAnimator objectAnimatorOfFloat;
        C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
        ViewGroup viewGroup = null;
        if (c19348710g6LJJJJLL != null) {
            boolValueOf = Boolean.valueOf(c19348710g6LJJJJLL.LJLIIL);
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            return;
        }
        final int iDip2Px = (int) UIUtils.dip2Px(LJJIJIIJI(), 88.0f);
        if (z) {
            ViewGroup viewGroup2 = this.g;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFollowReqViewContainer");
            } else {
                viewGroup = viewGroup2;
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "translationY", iDip2Px, 0.0f);
        } else {
            ViewGroup viewGroup3 = this.g;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFollowReqViewContainer");
            } else {
                viewGroup = viewGroup3;
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "translationY", 0.0f, iDip2Px);
        }
        objectAnimatorOfFloat.setInterpolator(new InterpolatorC699100RNp(0.15d, 0.12d, 0.0d, 1.0d));
        objectAnimatorOfFloat.setDuration(400L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.10du
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                if (!z) {
                    ViewGroup viewGroup4 = this.a.g;
                    ViewGroup viewGroup5 = null;
                    if (viewGroup4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mFollowReqViewContainer");
                        viewGroup4 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup4);
                    ViewGroup viewGroup6 = this.a.g;
                    if (viewGroup6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mFollowReqViewContainer");
                    } else {
                        viewGroup5 = viewGroup6;
                    }
                    ViewUtils.LJ(viewGroup5);
                }
                C19348710g6 c19348710g6LJJJJLL2 = this.a.LJJJJLL();
                if (c19348710g6LJJJJLL2 != null) {
                    c19348710g6LJJJJLL2.LJLIIL = false;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                C19348710g6 c19348710g6LJJJJLL2 = this.a.LJJJJLL();
                if (c19348710g6LJJJJLL2 != null) {
                    c19348710g6LJJJJLL2.LJLIIL = true;
                }
                if (z) {
                    ViewGroup viewGroup4 = this.a.g;
                    ViewGroup viewGroup5 = null;
                    if (viewGroup4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mFollowReqViewContainer");
                        viewGroup4 = null;
                    }
                    viewGroup4.setTranslationY(iDip2Px);
                    ViewGroup viewGroup6 = this.a.g;
                    if (viewGroup6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mFollowReqViewContainer");
                    } else {
                        viewGroup5 = viewGroup6;
                    }
                    ViewUtils.LJIILLIIL(viewGroup5);
                }
            }
        });
        objectAnimatorOfFloat.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0024  */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r0v28, types: [X.10dv] */
    /* JADX WARN: Type inference failed for: r1v13, types: [T, X.10dw, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLJLI(com.ss.android.ugc.aweme.profile.model.User r10) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.PandaFollowReqView.LJJLJLI(com.ss.android.ugc.aweme.profile.model.User):void");
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.e = false;
        Intrinsics.checkNotNull(viewGroup);
        this.g = viewGroup;
        LJJLIIJ(new AObjectS175S0100000_38(this, 132));
        C556160Lkp.LIZ.LJIJI(C08CP.LIZ(new ALambdaS922S0100000_38(this, 695)), new AObjectS91S0200000_38(this, activity, 2));
        ViewGroup viewGroup2 = this.g;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFollowReqViewContainer");
            return null;
        }
        return viewGroup2;
    }
}
