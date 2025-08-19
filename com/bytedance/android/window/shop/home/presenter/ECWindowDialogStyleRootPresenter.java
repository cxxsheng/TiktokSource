package com.bytedance.android.window.shop.home.presenter;

import X.C301300Bkj;
import X.C337470D4s;
import X.C597630NPi;
import X.C606500Njp;
import X.C606560Njv;
import X.C606570Njw;
import X.ChoreographerFrameCallbackC611880NsV;
import Y.AObjectS152S0100000_14;
import Y.AObjectS71S0200000_14;
import Y.AUListenerS164S0300000_14;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.ColorUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.window.base.status.WindowLazyStatusView;
import com.bytedance.android.ec.window.base.widget.ECWindowOverScrollExpandBehavior;
import com.bytedance.android.ec.window.base.widget.ECWindowOverScrollExpandCoordinatorLayout;
import com.bytedance.android.ec.window.base.widget.WindowControllableAppBarSnapBehavior;
import com.bytedance.android.window.shop.home.ECWindowParam;
import com.bytedance.android.window.shop.home.presenter.AbsECWindowPresenter;
import com.bytedance.android.window.shop.home.presenter.ECWindowDialogStyleRootPresenter;
import com.bytedance.commerce.base.view.ViewKt;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS133S0400000_14;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECWindowDialogStyleRootPresenter extends AbsECWindowPresenter {
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 139));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 654));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 655));
    public boolean k = true;
    public View l;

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

    /* JADX WARN: Type inference failed for: r7v0, types: [com.bytedance.android.window.shop.home.presenter.ECWindowDialogStyleRootPresenter$doAdjustWithAnim$finallyAction$1] */
    public final void k0() {
        boolean z;
        int height;
        int iIntValue;
        ECWindowOverScrollExpandBehavior eCWindowOverScrollExpandBehavior;
        ECWindowOverScrollExpandBehavior eCWindowOverScrollExpandBehavior2;
        CoordinatorLayout.LayoutParams layoutParams;
        final CoordinatorLayout coordinatorLayout = (CoordinatorLayout) getQuery().find(R.id.g3f).view();
        final AppBarLayout appBarLayout = (AppBarLayout) getQuery().find(R.id.g24).view();
        final View view = getQuery().find(R.id.g5d).view();
        final boolean z2 = this.k;
        if (i0(((View) this.j.getValue()).getHeight()) >= 1.0f) {
            z = true;
        } else {
            z = false;
        }
        ViewGroup.LayoutParams layoutParams2 = appBarLayout.getLayoutParams();
        final CoordinatorLayout.Behavior behavior = null;
        if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
            behavior = layoutParams.getBehavior();
        }
        boolean z3 = behavior instanceof ECWindowOverScrollExpandBehavior;
        if (z3 && (eCWindowOverScrollExpandBehavior2 = (ECWindowOverScrollExpandBehavior) behavior) != null) {
            eCWindowOverScrollExpandBehavior2.refreshTargetOriginHeight(Integer.valueOf(Y()));
        }
        final int i = -getQuery().find(R.id.g38).view().getHeight();
        CoordinatorLayout.Behavior behavior2 = behavior;
        final ?? r7 = new Runnable() { // from class: com.bytedance.android.window.shop.home.presenter.ECWindowDialogStyleRootPresenter$doAdjustWithAnim$finallyAction$1
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r3v0, types: [X.0NsR] */
            @Override // java.lang.Runnable
            public final void run() {
                ECWindowOverScrollExpandBehavior eCWindowOverScrollExpandBehavior3;
                final ECWindowDialogStyleRootPresenter eCWindowDialogStyleRootPresenter = this;
                final CoordinatorLayout coordinatorLayout2 = coordinatorLayout;
                final ?? r3 = new Runnable() { // from class: X.0NsR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ECWindowDialogStyleRootPresenter eCWindowDialogStyleRootPresenter2 = eCWindowDialogStyleRootPresenter;
                        eCWindowDialogStyleRootPresenter2.m0(coordinatorLayout2, eCWindowDialogStyleRootPresenter2.Z());
                    }
                };
                ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                if (layoutParams3 != null) {
                    layoutParams3.height = this.Y();
                }
                CoordinatorLayout.Behavior behavior3 = behavior;
                if ((behavior3 instanceof ECWindowOverScrollExpandBehavior) && (eCWindowOverScrollExpandBehavior3 = (ECWindowOverScrollExpandBehavior) behavior3) != null) {
                    eCWindowOverScrollExpandBehavior3.refreshTargetOriginHeight(Integer.valueOf(this.Y()));
                }
                final View view2 = view;
                final ECWindowDialogStyleRootPresenter eCWindowDialogStyleRootPresenter2 = this;
                final CoordinatorLayout.Behavior behavior4 = behavior;
                final boolean z4 = z2;
                final int i2 = i;
                final CoordinatorLayout coordinatorLayout3 = coordinatorLayout;
                final AppBarLayout appBarLayout2 = appBarLayout;
                view2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.bytedance.android.window.shop.home.presenter.ECWindowDialogStyleRootPresenter$doAdjustWithAnim$finallyAction$1.1
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view3, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) throws NoSuchMethodException, SecurityException {
                        ECWindowOverScrollExpandBehavior eCWindowOverScrollExpandBehavior4;
                        if (view2.getHeight() == eCWindowDialogStyleRootPresenter2.Y()) {
                            r3.run();
                            CoordinatorLayout.Behavior behavior5 = behavior4;
                            WindowControllableAppBarSnapBehavior windowControllableAppBarSnapBehavior = null;
                            if (behavior5 instanceof WindowControllableAppBarSnapBehavior) {
                                windowControllableAppBarSnapBehavior = (WindowControllableAppBarSnapBehavior) behavior5;
                            }
                            if (windowControllableAppBarSnapBehavior != null) {
                                ECWindowDialogStyleRootPresenter eCWindowDialogStyleRootPresenter3 = eCWindowDialogStyleRootPresenter2;
                                boolean z5 = z4;
                                int i11 = i2;
                                CoordinatorLayout coordinatorLayout4 = coordinatorLayout3;
                                AppBarLayout appBarLayout3 = appBarLayout2;
                                Runnable runnable = r3;
                                if ((behavior5 instanceof ECWindowOverScrollExpandBehavior) && (eCWindowOverScrollExpandBehavior4 = (ECWindowOverScrollExpandBehavior) behavior5) != null) {
                                    eCWindowOverScrollExpandBehavior4.setExpandEnable(true);
                                }
                                if (eCWindowDialogStyleRootPresenter3.k && !z5) {
                                    windowControllableAppBarSnapBehavior.snapTo(i11, coordinatorLayout4, appBarLayout3);
                                }
                                windowControllableAppBarSnapBehavior.setOffsetDownEnable(true, Integer.valueOf(i11));
                                Choreographer.getInstance().postFrameCallback(new ChoreographerFrameCallbackC611880NsV(new ALambdaS133S0400000_14(windowControllableAppBarSnapBehavior, appBarLayout3, eCWindowDialogStyleRootPresenter3, runnable, 9)));
                            }
                            eCWindowDialogStyleRootPresenter2.k = false;
                            view2.removeOnLayoutChangeListener(this);
                            ((ECWindowOverScrollExpandCoordinatorLayout) eCWindowDialogStyleRootPresenter2.getQuery().find(R.id.g3f).view()).g = true;
                        }
                    }
                });
                view.requestLayout();
            }
        };
        if (this.k) {
            if (z3 && (eCWindowOverScrollExpandBehavior = (ECWindowOverScrollExpandBehavior) behavior) != null) {
                eCWindowOverScrollExpandBehavior.setExpandEnable(false);
            }
            this.k = false;
            appBarLayout.setExpanded(true);
            r7.run();
            return;
        }
        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: X.0NsT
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
                r7.run();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                r7.run();
            }
        };
        if ((!z2) && !z) {
            if (!(behavior instanceof WindowControllableAppBarSnapBehavior)) {
                r7.run();
                return;
            }
            if (a0().jl1()) {
                int height2 = getQuery().find(R.id.g24).view().getHeight() - getQuery().find(R.id.g6v).view().getHeight();
                ViewGroup.LayoutParams layoutParams3 = getQuery().find(R.id.g6k).view().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                height = height2 + ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin;
            } else {
                height = getQuery().find(R.id.g38).view().getHeight();
            }
            int i2 = -height;
            int[] iArr = new int[2];
            Pair<Integer, Integer> value = a0().w.getValue();
            if (value != null) {
                iIntValue = value.getFirst().intValue();
            } else {
                iIntValue = 0;
            }
            iArr[0] = iIntValue;
            iArr[1] = i2;
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
            valueAnimatorOfInt.setDuration(300L);
            valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfInt.addUpdateListener(new AUListenerS164S0300000_14(behavior2, coordinatorLayout, appBarLayout, 0));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, animatorListener);
            valueAnimatorOfInt.start();
            return;
        }
        r7.run();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C301300Bkj c301300Bkj;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        getView().setBackgroundColor(0);
        View view = getQuery().find(R.id.g6f).view();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, W(), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        } else {
            marginLayoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        C337470D4s.LJI(view, true, 12.0f, 12.0f, 0.0f, 0.0f);
        WindowLazyStatusView windowLazyStatusView = (WindowLazyStatusView) getQuery().find(R.id.g6e).view();
        C606570Njw c606570Njw = C606570Njw.LIZ;
        windowLazyStatusView.setCreators(MapsKt__MapsKt.mapOf(TuplesKt.to(c606570Njw, new C606500Njp(new ALambdaS833S0100000_2(this, 140), null, null)), TuplesKt.to(C606560Njv.LIZ, new C606500Njp(new ALambdaS539S0200000_14(this, windowLazyStatusView, NitaOptAB.OPEN_ALL), null, null))));
        windowLazyStatusView.LIZIZ(c606570Njw);
        a0().j.LIZIZ(d0(), new AObjectS71S0200000_14(windowLazyStatusView, view, 22), false);
        if (this.l == null) {
            this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.g6j);
        }
        if (C597630NPi.LIZIZ() == 1) {
            View view2 = this.l;
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.hcz)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
            }
            View view3 = this.l;
            if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.hcy)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
        } else {
            View view4 = this.l;
            if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.hcz)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            View view5 = this.l;
            if (view5 != null && (c301300Bkj = (C301300Bkj) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.hcy)) != null) {
                c301300Bkj.setVisibility(0);
                c301300Bkj.setVisibility(0);
                c301300Bkj.setECStatus(0);
            }
        }
        LifecycleOwner lifecycleOwnerD0 = d0();
        a0().g.LJ.LIZIZ(lifecycleOwnerD0, new AObjectS71S0200000_14(this, lifecycleOwnerD0, 23), false);
        final AppBarLayout appBarLayout = (AppBarLayout) getQuery().find(R.id.g24).view();
        appBarLayout.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: X.0NsP
            @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
            public final void onOffsetChanged(AppBarLayout appBarLayout2, int i) {
                Pair<Integer, Integer> pair = new Pair<>(Integer.valueOf(i), Integer.valueOf(appBarLayout.getTotalScrollRange()));
                ECWindowParam eCWindowParam = this.a0().i;
                ECWindowDialogStyleRootPresenter eCWindowDialogStyleRootPresenter = this;
                float fIntValue = pair.getFirst().intValue();
                float fIntValue2 = pair.getSecond().intValue();
                eCWindowDialogStyleRootPresenter.getClass();
                eCWindowParam.setTopMode(AbsECWindowPresenter.c0(fIntValue, fIntValue2));
                Pair<Integer, Integer> value = this.a0().w.getValue();
                if (value == null || value.getFirst().intValue() != pair.getFirst().intValue() || value.getSecond().intValue() != pair.getSecond().intValue()) {
                    this.a0().w.setValue(pair);
                    this.a0().x.setValue(Float.valueOf(this.U()));
                    MutableLiveData<Float> mutableLiveData = this.a0().y;
                    ECWindowDialogStyleRootPresenter eCWindowDialogStyleRootPresenter2 = this;
                    mutableLiveData.setValue(Float.valueOf(eCWindowDialogStyleRootPresenter2.i0(((View) eCWindowDialogStyleRootPresenter2.j.getValue()).getHeight())));
                    ECWindowDialogStyleRootPresenter eCWindowDialogStyleRootPresenter3 = this;
                    eCWindowDialogStyleRootPresenter3.getClass();
                    Choreographer.getInstance().postFrameCallback(new ChoreographerFrameCallbackC611880NsV(new ALambdaS845S0100000_14(eCWindowDialogStyleRootPresenter3, 656)));
                    if (Math.abs(pair.getFirst().intValue()) == 0 || Math.abs(pair.getFirst().intValue()) == Math.abs(pair.getSecond().intValue())) {
                        this.n0();
                    }
                }
                this.getView().setBackgroundColor(ColorUtils.blendARGB(((Number) this.h.getValue()).intValue(), ((Number) this.i.getValue()).intValue(), 1 + (i / appBarLayout.getTotalScrollRange())));
            }
        });
        a0().i.setHasHeaderLive(false);
        getQuery().find(R.id.g5c).view().setVisibility(8);
        k0();
        ((ECWindowOverScrollExpandCoordinatorLayout) getQuery().find(R.id.g3f).view()).g = false;
        a0().I.LIZIZ(d0(), new AObjectS152S0100000_14(this, 293), false);
        a0().A.LIZIZ(d0(), new AObjectS152S0100000_14(this, 294), false);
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
            View childAt = viewGroup.getChildAt(0);
            if ((childAt instanceof CollapsingToolbarLayout) && childAt != null) {
                childAt.setMinimumHeight(i);
            }
        }
    }
}
