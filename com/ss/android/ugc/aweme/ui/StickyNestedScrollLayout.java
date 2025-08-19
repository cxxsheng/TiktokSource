package com.ss.android.ugc.aweme.ui;

import X.C092D;
import X.C0XNL;
import X.C2037507rm;
import X.C818160VwR;
import X.C845640Wzf;
import X.InterfaceC845670Wzi;
import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.vm.RelatedVideoViewModel;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class StickyNestedScrollLayout extends FrameLayout {
    public final LinearLayout a;
    public final C845640Wzf b;
    public final int c;
    public Animator d;
    public float e;
    public float f;
    public boolean g;
    public VelocityTracker h;
    public ScrollState i;
    public final List<InterfaceC845670Wzi> j;
    public ViewPager k;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StickyNestedScrollLayout(Context context) {
        this(context, null, 6);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StickyNestedScrollLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final float getCurrentScrollDy() {
        return this.f;
    }

    public final int getHeightPixels() {
        return this.c;
    }

    public final float getMInitialY() {
        return this.e;
    }

    public final Animator getMScrollingAnimator() {
        return this.d;
    }

    public final C845640Wzf getScrollView() {
        return this.b;
    }

    public final LinearLayout getStickyParent() {
        return this.b.getInnerLinearLayout();
    }

    public final int getStickyTop() {
        return this.b.LJFF(0);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ScrollState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ScrollState[] $VALUES;
        public static final ScrollState SCROLL_STATE_DRAGGING;
        public static final ScrollState SCROLL_STATE_IDLE;
        public static final ScrollState SCROLL_STATE_SETTLING;

        public static EnumEntries<ScrollState> getEntries() {
            return $ENTRIES;
        }

        public static ScrollState[] values() {
            return (ScrollState[]) $VALUES.clone();
        }

        static {
            ScrollState scrollState = new ScrollState("SCROLL_STATE_IDLE", 0);
            SCROLL_STATE_IDLE = scrollState;
            ScrollState scrollState2 = new ScrollState("SCROLL_STATE_DRAGGING", 1);
            SCROLL_STATE_DRAGGING = scrollState2;
            ScrollState scrollState3 = new ScrollState("SCROLL_STATE_SETTLING", 2);
            SCROLL_STATE_SETTLING = scrollState3;
            ScrollState[] scrollStateArr = {scrollState, scrollState2, scrollState3};
            $VALUES = scrollStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(scrollStateArr);
        }

        public static ScrollState valueOf(String str) {
            return (ScrollState) Enum.valueOf(ScrollState.class, str);
        }

        public ScrollState(String str, int i) {
        }
    }

    private final ViewPager getViewPager() {
        if (this.k == null) {
            this.k = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fyg);
        }
        return this.k;
    }

    public final void LIZ() {
        FragmentActivity fragmentActivity;
        Context context = getContext();
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null || fragmentActivity.isFinishing()) {
            return;
        }
        ViewModelProviders.of(fragmentActivity).get(RelatedVideoViewModel.class).getClass();
    }

    public final boolean LIZIZ() {
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C2037507rm.LIZ((FragmentActivity) context).getClass();
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        Intrinsics.areEqual(C092D.LIZIZ((FragmentActivity) context2).b.getValue(), Boolean.TRUE);
        return false;
    }

    public final boolean LIZJ() {
        boolean z = !this.b.canScrollVertically(-1);
        if (z && getViewPager() != null) {
            ViewPager viewPager = getViewPager();
            Intrinsics.checkNotNull(viewPager);
            if (viewPager.getCurrentItem() == 0) {
                ViewPager viewPager2 = getViewPager();
                Intrinsics.checkNotNull(viewPager2);
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewPager2, 0) != null) {
                    return !r0.canScrollVertically(-1);
                }
                return z;
            }
            return z;
        }
        return z;
    }

    public final void setCurrentScrollDy(float f) {
        this.f = f;
    }

    public final void setMInitialY(float f) {
        this.e = f;
    }

    public final void setMScrollingAnimator(Animator animator) {
        this.d = animator;
    }

    public final void setOnStickyScrollChangedListener(Function3<? super Integer, ? super Integer, ? super Integer, Unit> function3) {
        this.b.setListener(function3);
    }

    public final void setOnChangedListener(NestedScrollView.OnScrollChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b.getScrollListener().add(listener);
    }

    public final void setOnScrollStateListener(InterfaceC845670Wzi listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.j).add(listener);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.width == -2) {
            params.width = -1;
        }
        if (params.height == -2) {
            params.height = -1;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            synchronized (C818160VwR.g) {
                super.setLayoutParams(params);
            }
            return;
        }
        super.setLayoutParams(params);
    }

    public final void setState(ScrollState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (this.i == state) {
            return;
        }
        this.i = state;
        Iterator it = ((ArrayList) this.j).iterator();
        while (it.hasNext()) {
            ((InterfaceC845670Wzi) it.next()).LIZ();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Activity activity;
        Intrinsics.checkNotNullParameter(ev, "ev");
        Animator animator = this.d;
        if (animator != null) {
            animator.cancel();
        }
        int action = ev.getAction();
        if (action == 0) {
            ev.getRawX();
            this.e = ev.getRawY();
            setState(ScrollState.SCROLL_STATE_SETTLING);
            C092D.LIZ(getContext()).getClass();
            Context context = getContext();
            if ((context instanceof FragmentActivity) && (activity = (Activity) context) != null && activity.findViewById(R.id.head_view) != null) {
                this.g = true;
            }
            this.f = 0.0f;
        } else if (action == 2) {
            float rawY = ev.getRawY() - this.e;
            this.f = rawY;
            if (rawY != 0.0f) {
                setState(ScrollState.SCROLL_STATE_DRAGGING);
            }
            if (LIZJ() && this.g) {
                LIZ();
            }
        } else if (action == 3 || action == 1) {
            setState(ScrollState.SCROLL_STATE_IDLE);
            LIZIZ();
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 2 && LIZJ()) {
            LIZIZ();
        }
        Boolean boolValueOf = Boolean.valueOf(super.onInterceptTouchEvent(ev));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ui.StickyNestedScrollLayout", "com_ss_android_ugc_aweme_ui_StickyNestedScrollLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.h == null) {
            this.h = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.h;
        if (velocityTracker != null) {
            velocityTracker.addMovement(ev);
        }
        int action = ev.getAction();
        if (action != 0) {
            if (action == 1 || action == 2 || action == 3) {
                LIZIZ();
            }
        } else {
            ev.getPointerId(0);
        }
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(ev));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ui.StickyNestedScrollLayout", "com_ss_android_ugc_aweme_ui_StickyNestedScrollLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i2) != 1073741824) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(this.c, View.MeasureSpec.getSize(i2)), 1073741824);
        }
        super.onMeasure(i, i2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public StickyNestedScrollLayout(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        this.a = linearLayout;
        C845640Wzf c845640Wzf = new C845640Wzf(linearLayout);
        c845640Wzf.setFillViewport(true);
        this.b = c845640Wzf;
        this.c = getResources().getDisplayMetrics().heightPixels;
        this.i = ScrollState.SCROLL_STATE_IDLE;
        this.j = new ArrayList();
    }

    @Override // android.view.ViewGroup
    public final void addView(View child, int i, ViewGroup.LayoutParams params) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(params, "params");
        if (getChildCount() <= 0) {
            this.b.setClipChildren(getClipChildren());
            this.a.setClipChildren(getClipChildren());
            this.b.addView(child, i, params);
            super.addView(this.b, -1, new FrameLayout.LayoutParams(-1, -1));
            super.addView(this.b.getInnerLinearLayout(), -1, new FrameLayout.LayoutParams(-1, -2));
            return;
        }
        throw new RuntimeException("只允许添加一个子类");
    }
}
