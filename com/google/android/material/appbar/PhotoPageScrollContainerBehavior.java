package com.google.android.material.appbar;

import X.AbstractC1074670dxm;
import X.C552300Leb;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class PhotoPageScrollContainerBehavior extends AppBarLayout.ScrollingViewBehavior {
    public View commentRootView;
    public final Lazy extraUpScroll$delegate;
    public boolean isAppBarExpanded;
    public AbstractC1074670dxm<Integer> viewPagerIndexLiveData;

    public final AbstractC1074670dxm<Integer> getViewPagerIndexLiveData() {
        return this.viewPagerIndexLiveData;
    }

    private final float getContainerTransY() {
        View view = this.commentRootView;
        if (view != null) {
            return view.getTranslationY();
        }
        return 0.0f;
    }

    public final float getExtraUpScroll() {
        return ((Number) this.extraUpScroll$delegate.getValue()).floatValue();
    }

    public PhotoPageScrollContainerBehavior() {
        this.extraUpScroll$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 104));
        this.isAppBarExpanded = true;
    }

    public final void animatePostFlingScroll() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(getContainerTransY(), -getExtraUpScroll());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.PhotoPageScrollContainerBehavior$animatePostFlingScroll$1$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator value) {
                Intrinsics.checkNotNullParameter(value, "value");
                PhotoPageScrollContainerBehavior photoPageScrollContainerBehavior = this.this$0;
                Object animatedValue = value.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                photoPageScrollContainerBehavior.setContainerTransY(((Float) animatedValue).floatValue());
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: com.google.android.material.appbar.PhotoPageScrollContainerBehavior$animatePostFlingScroll$1$2
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                PhotoPageScrollContainerBehavior photoPageScrollContainerBehavior = this.this$0;
                photoPageScrollContainerBehavior.setContainerTransY(-photoPageScrollContainerBehavior.getExtraUpScroll());
            }
        });
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.start();
    }

    public final void setViewPagerIndexLiveData(AbstractC1074670dxm<Integer> abstractC1074670dxm) {
        this.viewPagerIndexLiveData = abstractC1074670dxm;
    }

    public final void setContainerTransY(float f) {
        View view = this.commentRootView;
        if (view != null) {
            view.setTranslationY(f);
        }
    }

    private final void initCommentRootView(CoordinatorLayout coordinatorLayout) {
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        if (this.commentRootView != null) {
            return;
        }
        this.commentRootView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(coordinatorLayout, R.id._4ty_res_0x7f0ac7cd);
        Object parent = coordinatorLayout.getParent();
        if (!(parent instanceof ViewGroup) || (view = (View) parent) == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.syk)) == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(coordinatorLayout, R.id.iac)) == null) {
            return;
        }
        Object parent2 = coordinatorLayout.getParent();
        if ((parent2 instanceof ViewGroup) && (view2 = (View) parent2) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.s___res_0x7f0a7f28)) != null) {
            int height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getHeight() + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getHeight();
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = null;
            }
            int i2 = 0;
            if (marginLayoutParams != null) {
                i = marginLayoutParams.topMargin;
            } else {
                i = 0;
            }
            int i3 = height + i;
            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                i2 = marginLayoutParams2.bottomMargin;
            }
            C552300Leb.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, (i3 + i2) - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoPageScrollContainerBehavior(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.extraUpScroll$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 104));
        this.isAppBarExpanded = true;
    }

    private final AppBarLayout findAppBarLayout(CoordinatorLayout coordinatorLayout, View view) {
        Object next;
        List<View> dependencies = coordinatorLayout.getDependencies(view);
        Intrinsics.checkNotNullExpressionValue(dependencies, "getDependencies(...)");
        Iterator<T> it = dependencies.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof AppBarLayout) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof AppBarLayout)) {
            return null;
        }
        return (AppBarLayout) next;
    }

    private final void startFlingTracker(final AppBarLayout appBarLayout, float f) {
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = f;
        final float f2 = 0.95f;
        final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(PageSessionHandleDelay.DEFAULT);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.PhotoPageScrollContainerBehavior$startFlingTracker$1$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (Math.abs(appBarLayout.getY()) >= appBarLayout.getTotalScrollRange() && floatRef.element > 100.0f) {
                    valueAnimatorOfFloat.cancel();
                    this.animatePostFlingScroll();
                }
                floatRef.element *= f2;
            }
        });
        valueAnimatorOfFloat.start();
    }

    @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onDependentViewChanged(CoordinatorLayout parent, View child, View dependency) {
        Integer value;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(dependency, "dependency");
        AbstractC1074670dxm<Integer> abstractC1074670dxm = this.viewPagerIndexLiveData;
        if (abstractC1074670dxm != null && (value = abstractC1074670dxm.getValue()) != null && value.intValue() == 1) {
            return super.onDependentViewChanged(parent, child, dependency);
        }
        if (!(dependency instanceof AppBarLayout)) {
            return super.onDependentViewChanged(parent, child, dependency);
        }
        initCommentRootView(parent);
        AppBarLayout appBarLayout = (AppBarLayout) dependency;
        int totalScrollRange = appBarLayout.getTotalScrollRange();
        float fAbs = Math.abs(appBarLayout.getY());
        float containerTransY = getContainerTransY();
        float f = totalScrollRange;
        if (fAbs >= f) {
            if (containerTransY == 0.0f) {
                setContainerTransY(RangesKt___RangesKt.coerceIn(f - fAbs, -getExtraUpScroll(), 0.0f));
                this.isAppBarExpanded = false;
                return super.onDependentViewChanged(parent, child, dependency);
            }
            return super.onDependentViewChanged(parent, child, dependency);
        }
        if (this.isAppBarExpanded) {
            return super.onDependentViewChanged(parent, child, dependency);
        }
        if (containerTransY == 0.0f) {
            this.isAppBarExpanded = true;
            return super.onDependentViewChanged(parent, child, dependency);
        }
        float fCoerceIn = RangesKt___RangesKt.coerceIn(((-getExtraUpScroll()) + f) - fAbs, -getExtraUpScroll(), 0.0f);
        if (containerTransY == fCoerceIn) {
            return super.onDependentViewChanged(parent, child, dependency);
        }
        if (Math.abs(fCoerceIn) > Math.abs(containerTransY)) {
            return super.onDependentViewChanged(parent, child, dependency);
        }
        setContainerTransY(fCoerceIn);
        return super.onDependentViewChanged(parent, child, dependency);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onNestedFling(CoordinatorLayout coordinatorLayout, View child, View target, float f, float f2, boolean z) {
        AppBarLayout appBarLayoutFindAppBarLayout;
        Integer value;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        AbstractC1074670dxm<Integer> abstractC1074670dxm = this.viewPagerIndexLiveData;
        if (abstractC1074670dxm != null && (value = abstractC1074670dxm.getValue()) != null && value.intValue() == 1) {
            return super.onNestedFling(coordinatorLayout, child, target, f, f2, z);
        }
        initCommentRootView(coordinatorLayout);
        if (f2 > 0.0f && (-getContainerTransY()) < getExtraUpScroll() && (appBarLayoutFindAppBarLayout = findAppBarLayout(coordinatorLayout, child)) != null) {
            startFlingTracker(appBarLayoutFindAppBarLayout, f2);
            return true;
        }
        return super.onNestedFling(coordinatorLayout, child, target, f, f2, z);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View child, View directTargetChild, View target, int i, int i2) {
        Integer value;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(directTargetChild, "directTargetChild");
        Intrinsics.checkNotNullParameter(target, "target");
        AbstractC1074670dxm<Integer> abstractC1074670dxm = this.viewPagerIndexLiveData;
        if (abstractC1074670dxm != null && (value = abstractC1074670dxm.getValue()) != null && value.intValue() == 1) {
            return super.onStartNestedScroll(coordinatorLayout, child, directTargetChild, target, i, i2);
        }
        initCommentRootView(coordinatorLayout);
        if (this.isAppBarExpanded || (-getContainerTransY()) <= getExtraUpScroll()) {
            return true;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, View child, View target, int i, int i2, int[] consumed, int i3) {
        Integer value;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        AbstractC1074670dxm<Integer> abstractC1074670dxm = this.viewPagerIndexLiveData;
        if (abstractC1074670dxm != null && (value = abstractC1074670dxm.getValue()) != null && value.intValue() == 1) {
            super.onNestedPreScroll(coordinatorLayout, child, target, i, i2, consumed, i3);
            return;
        }
        initCommentRootView(coordinatorLayout);
        if (this.isAppBarExpanded) {
            return;
        }
        float containerTransY = getContainerTransY();
        if (i2 > 0) {
            if (containerTransY == (-getExtraUpScroll())) {
                return;
            }
            float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(containerTransY - i2, -getExtraUpScroll());
            setContainerTransY(fCoerceAtLeast);
            consumed[1] = (int) (containerTransY - fCoerceAtLeast);
            return;
        }
        if (i2 < 0 && containerTransY != (-getExtraUpScroll()) && containerTransY < 0.0f) {
            float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(containerTransY - i2, 0.0f);
            setContainerTransY(fCoerceAtMost);
            consumed[1] = (int) (containerTransY - fCoerceAtMost);
        }
    }
}
