package com.bytedance.android.window.shop.home.presenter;

import X.AbstractC609590Noo;
import X.ChoreographerFrameCallbackC611890NsW;
import X.InterpolatorC291810BPc;
import Y.AUListenerS164S0300000_14;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.bytedance.android.ec.window.base.widget.ECWindowOverScrollExpandBehavior;
import com.bytedance.android.ec.window.base.widget.WindowControllableAppBarSnapBehavior;
import com.bytedance.android.window.shop.home.presenter.ECWindowRootPresenter;
import com.bytedance.commerce.base.view.ViewKt;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS133S0400000_14;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECWindowRootPresenter extends AbstractC609590Noo {
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 141));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 674));
    public boolean j = true;
    public View k;

    public final void n0() {
        WindowControllableAppBarSnapBehavior windowControllableAppBarSnapBehavior;
        CoordinatorLayout.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = getQuery().find(R.id.g24).view().getLayoutParams();
        CoordinatorLayout.Behavior behavior = null;
        if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
            behavior = layoutParams.getBehavior();
        }
        if ((behavior instanceof WindowControllableAppBarSnapBehavior) && (windowControllableAppBarSnapBehavior = (WindowControllableAppBarSnapBehavior) behavior) != null) {
            int height = getQuery().find(R.id.g38).view().getHeight();
            ViewGroup.LayoutParams layoutParams3 = getQuery().find(R.id.g6k).view().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            windowControllableAppBarSnapBehavior.setSnapIntermediately(height + ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin);
        }
    }

    /* JADX WARN: Type inference failed for: r13v0, types: [com.bytedance.android.window.shop.home.presenter.ECWindowRootPresenter$doAdjustWithAnim$finallyAction$1] */
    public final void k0() {
        boolean zYk1;
        boolean z;
        CoordinatorLayout.Behavior behavior;
        int iIntValue;
        ECWindowOverScrollExpandBehavior eCWindowOverScrollExpandBehavior;
        ECWindowOverScrollExpandBehavior eCWindowOverScrollExpandBehavior2;
        CoordinatorLayout.LayoutParams layoutParams;
        final CoordinatorLayout coordinatorLayout = (CoordinatorLayout) getQuery().find(R.id.g3f).view();
        final AppBarLayout appBarLayout = (AppBarLayout) getQuery().find(R.id.g24).view();
        final View view = getQuery().find(R.id.g5d).view();
        if (this.j) {
            zYk1 = a0().Yk1();
        } else {
            zYk1 = false;
        }
        if (i0(getQuery().find(R.id.g38).view().getHeight()) >= 1.0f) {
            z = true;
        } else {
            z = false;
        }
        ViewGroup.LayoutParams layoutParams2 = appBarLayout.getLayoutParams();
        if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
            behavior = layoutParams.getBehavior();
        } else {
            behavior = null;
        }
        int i = -getQuery().find(R.id.g38).view().getHeight();
        final int iZ = Z();
        boolean z2 = behavior instanceof ECWindowOverScrollExpandBehavior;
        if (z2 && (eCWindowOverScrollExpandBehavior2 = (ECWindowOverScrollExpandBehavior) behavior) != null) {
            eCWindowOverScrollExpandBehavior2.refreshTargetOriginHeight(Integer.valueOf(iZ));
        }
        final CoordinatorLayout.Behavior behavior2 = behavior;
        final ?? r13 = new Runnable() { // from class: com.bytedance.android.window.shop.home.presenter.ECWindowRootPresenter$doAdjustWithAnim$finallyAction$1
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r3v0, types: [X.0NsS] */
            @Override // java.lang.Runnable
            public final void run() {
                ECWindowOverScrollExpandBehavior eCWindowOverScrollExpandBehavior3;
                final ECWindowRootPresenter eCWindowRootPresenter = this;
                final CoordinatorLayout coordinatorLayout2 = coordinatorLayout;
                final ?? r3 = new Runnable() { // from class: X.0NsS
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ECWindowRootPresenter eCWindowRootPresenter2 = eCWindowRootPresenter;
                        eCWindowRootPresenter2.m0(coordinatorLayout2, eCWindowRootPresenter2.Z());
                    }
                };
                ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                if (layoutParams3 != null) {
                    layoutParams3.height = iZ;
                }
                CoordinatorLayout.Behavior behavior3 = behavior2;
                if ((behavior3 instanceof ECWindowOverScrollExpandBehavior) && (eCWindowOverScrollExpandBehavior3 = (ECWindowOverScrollExpandBehavior) behavior3) != null) {
                    eCWindowOverScrollExpandBehavior3.refreshTargetOriginHeight(Integer.valueOf(iZ));
                }
                final View view2 = view;
                final int i2 = iZ;
                final CoordinatorLayout.Behavior behavior4 = behavior2;
                final ECWindowRootPresenter eCWindowRootPresenter2 = this;
                final AppBarLayout appBarLayout2 = appBarLayout;
                view2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.bytedance.android.window.shop.home.presenter.ECWindowRootPresenter$doAdjustWithAnim$finallyAction$1.1
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view3, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                        WindowControllableAppBarSnapBehavior windowControllableAppBarSnapBehavior;
                        ECWindowOverScrollExpandBehavior eCWindowOverScrollExpandBehavior4;
                        if (view2.getHeight() == i2) {
                            r3.run();
                            CoordinatorLayout.Behavior behavior5 = behavior4;
                            if ((behavior5 instanceof WindowControllableAppBarSnapBehavior) && (windowControllableAppBarSnapBehavior = (WindowControllableAppBarSnapBehavior) behavior5) != null) {
                                ECWindowRootPresenter eCWindowRootPresenter3 = eCWindowRootPresenter2;
                                AppBarLayout appBarLayout3 = appBarLayout2;
                                Runnable runnable = r3;
                                if ((behavior5 instanceof ECWindowOverScrollExpandBehavior) && (eCWindowOverScrollExpandBehavior4 = (ECWindowOverScrollExpandBehavior) behavior5) != null) {
                                    eCWindowOverScrollExpandBehavior4.setExpandEnable(true);
                                }
                                ALambdaS133S0400000_14 aLambdaS133S0400000_14 = new ALambdaS133S0400000_14(windowControllableAppBarSnapBehavior, appBarLayout3, eCWindowRootPresenter3, runnable, 10);
                                eCWindowRootPresenter3.getClass();
                                Choreographer.getInstance().postFrameCallback(new ChoreographerFrameCallbackC611890NsW(aLambdaS133S0400000_14));
                            }
                            eCWindowRootPresenter2.j = false;
                            view2.removeOnLayoutChangeListener(this);
                        }
                    }
                });
                view.requestLayout();
            }
        };
        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: X.0NsU
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                r13.run();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                r13.run();
            }
        };
        if (this.j) {
            if (z2 && (eCWindowOverScrollExpandBehavior = (ECWindowOverScrollExpandBehavior) behavior2) != null) {
                eCWindowOverScrollExpandBehavior.setExpandEnable(false);
            }
            r13.run();
            return;
        }
        if ((!zYk1) && !z) {
            if (!(behavior2 instanceof WindowControllableAppBarSnapBehavior)) {
                r13.run();
                return;
            }
            int[] iArr = new int[2];
            Pair<Integer, Integer> value = a0().w.getValue();
            if (value != null) {
                iIntValue = value.getFirst().intValue();
            } else {
                iIntValue = 0;
            }
            iArr[0] = iIntValue;
            iArr[1] = i;
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
            valueAnimatorOfInt.setDuration(300L);
            valueAnimatorOfInt.setInterpolator(new InterpolatorC291810BPc(0.42f, 0.0f, 1.0f));
            valueAnimatorOfInt.addUpdateListener(new AUListenerS164S0300000_14(behavior2, coordinatorLayout, appBarLayout, 1));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, animatorListener);
            valueAnimatorOfInt.start();
            return;
        }
        r13.run();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0197 A[PHI: r1
      0x0197: PHI (r1v21 androidx.fragment.app.FragmentActivity) = (r1v19 androidx.fragment.app.FragmentActivity), (r1v16 androidx.fragment.app.FragmentActivity) binds: [B:36:0x0195, B:31:0x0188] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r11) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.window.shop.home.presenter.ECWindowRootPresenter.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }

    public final void m0(CoordinatorLayout coordinatorLayout, int i) {
        KeyEvent.Callback callback = null;
        for (KeyEvent.Callback callback2 : ViewKt.getChildren(coordinatorLayout)) {
            if (callback2 instanceof AppBarLayout) {
                callback = callback2;
            }
        }
        ViewGroup viewGroup = (ViewGroup) callback;
        if (viewGroup != null) {
            viewGroup.setMinimumHeight(i);
            View childAt = viewGroup.getChildAt(0);
            if ((childAt instanceof CollapsingToolbarLayout) && childAt != null) {
                childAt.setMinimumHeight(i);
            }
        }
    }
}
