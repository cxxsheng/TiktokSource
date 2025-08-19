package com.ss.android.ugc.aweme.feed.anchor.framework.util.animation;

import X.AbstractC21640019fn;
import X.C21640219fp;
import X.C21641119fy;
import X.C21641219fz;
import Y.AUListenerS20S0101000_1;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.anchor.framework.exp.TemplateAnchorLineHeightAdapt;
import com.ss.android.ugc.aweme.feed.anchor.framework.util.animation.AnchorModuleAnimation;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.AnchorTextStyle;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class AnchorModuleAnimation extends AbstractC21640019fn {
    public final ModuleTypeEnum LJ = ModuleTypeEnum.Anchor;
    public final long LJFF = 320;
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS342S0000000_44.get$arr$(483));

    @Override // X.AbstractC21640019fn
    public final long LIZIZ() {
        return this.LJFF;
    }

    @Override // X.AbstractC21640019fn
    public final ModuleTypeEnum LIZJ() {
        return this.LJ;
    }

    @Override // X.AbstractC21640019fn
    public final void LIZLLL(View view, View... views) {
        Intrinsics.checkNotNullParameter(views, "views");
        C21641119fy c21641119fy = this.LIZ;
        if (c21641119fy != null && c21641119fy.LIZIZ && c21641119fy.LIZJ != StrategyTypeEnum.NUll && view != null) {
            C21641219fz.LIZ("AnchorModule feedAnchorView gone");
            C21640219fp.LIZJ(8, view);
        }
    }

    @Override // X.AbstractC21640019fn
    public final void LJ(final View view, final View view2, long j, final View... views) {
        Intrinsics.checkNotNullParameter(views, "views");
        if (view != null && view2 != null) {
            this.LIZIZ = new Runnable() { // from class: X.19fm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    View view3;
                    int dpInt;
                    if (view.getVisibility() == 0) {
                        C21641219fz.LJ("AnchorModule feedAnchorView.isVisible return");
                        return;
                    }
                    final AnchorModuleAnimation anchorModuleAnimation = this;
                    final View rootView = view;
                    View childModuleView = view2;
                    View[] viewArr = views;
                    View[] views2 = (View[]) Arrays.copyOf(viewArr, viewArr.length);
                    anchorModuleAnimation.getClass();
                    Intrinsics.checkNotNullParameter(rootView, "rootView");
                    Intrinsics.checkNotNullParameter(childModuleView, "childModuleView");
                    Intrinsics.checkNotNullParameter(views2, "views");
                    if (views2.length == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Integer numValueOf = null;
                    if (!z) {
                        view3 = views2[0];
                    } else {
                        view3 = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("subDescView = ");
                    if (view3 != null) {
                        numValueOf = Integer.valueOf(view3.getVisibility());
                    }
                    sb.append(numValueOf);
                    C21641219fz.LIZIZ("FeedAnchorModule", StringBuilderCache.release(sb));
                    if (view3 != null && view3.getVisibility() == 0) {
                        int dpInt2 = UtilityKotlinExtentionsKt.getDpInt(4);
                        Lazy lazy = TemplateAnchorLineHeightAdapt.LIZ;
                        dpInt = dpInt2 + UtilityKotlinExtentionsKt.getDpInt(TemplateAnchorLineHeightAdapt.LIZIZ((InterfaceC987230bgk) anchorModuleAnimation.LJI.getValue()));
                    } else {
                        dpInt = 0;
                    }
                    AnchorTextStyle anchorTextStyle = C21640119fo.LIZ;
                    int iLIZIZ = C21640119fo.LIZIZ((InterfaceC987230bgk) anchorModuleAnimation.LJI.getValue());
                    Lazy lazy2 = TemplateAnchorLineHeightAdapt.LIZ;
                    int dpInt3 = iLIZIZ + (UtilityKotlinExtentionsKt.getDpInt(TemplateAnchorLineHeightAdapt.LIZ((InterfaceC987230bgk) anchorModuleAnimation.LJI.getValue())) * 2) + dpInt;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("heightDis = ");
                    sb2.append(dpInt3);
                    C21641219fz.LIZIZ("FeedAnchorModule", StringBuilderCache.release(sb2));
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.5f, 1.0f);
                    valueAnimatorOfFloat.setDuration(anchorModuleAnimation.LJFF);
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS20S0101000_1(dpInt3, rootView, 27));
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(childModuleView, "translationY", TypedValue.applyDimension(1, -2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), 0.0f);
                    objectAnimatorOfFloat.setDuration(anchorModuleAnimation.LJFF);
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(childModuleView, "alpha", 0.0f, 1.0f);
                    objectAnimatorOfFloat2.setDuration(anchorModuleAnimation.LJFF);
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(valueAnimatorOfFloat, objectAnimatorOfFloat, objectAnimatorOfFloat2);
                    TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.19g1
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            View view4 = rootView;
                            view4.getLayoutParams().height = -2;
                            view4.requestLayout();
                            anchorModuleAnimation.LJII(animation);
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            C21640219fp.LIZJ(0, rootView);
                            anchorModuleAnimation.LJIIIIZZ(animation);
                        }
                    });
                    anchorModuleAnimation.LIZJ = animatorSet;
                    Animator animator = this.LIZJ;
                    if (animator != null) {
                        animator.start();
                    }
                }
            };
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AnchorModule start delay ");
            sb.append(j);
            sb.append(" @");
            sb.append(this.LIZIZ);
            sb.append('}');
            C21641219fz.LIZ(StringBuilderCache.release(sb));
            TimonTransmit.android_view_View_postDelayed(view, this.LIZIZ, j);
        }
    }
}
