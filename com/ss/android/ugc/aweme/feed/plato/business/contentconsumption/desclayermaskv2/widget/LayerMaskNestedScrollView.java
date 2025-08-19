package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LayerMaskNestedScrollView extends NestedScrollView {
    public int a;
    public int b;
    public boolean c;
    public Function5<? super View, ? super Integer, ? super Integer, ? super int[], ? super Integer, Unit> d;
    public final Lazy e;
    public boolean f;

    public final Function5<View, Integer, Integer, int[], Integer, Unit> getOnNestedPreScrollListener() {
        return this.d;
    }

    public final boolean getStopScroll() {
        return this.f;
    }

    public final RecyclerView getRecyclerView() {
        return (RecyclerView) this.e.getValue();
    }

    public final void setOnNestedPreScrollListener(Function5<? super View, ? super Integer, ? super Integer, ? super int[], ? super Integer, Unit> function5) {
        this.d = function5;
    }

    public final void setStopScroll(boolean z) {
        this.f = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action == 2) {
            float y = ev.getY();
            float f = y - this.b;
            if (f > 8.0f) {
                this.b = (int) y;
                getParent().requestDisallowInterceptTouchEvent(true);
            } else if (f < -8.0f) {
                this.b = (int) y;
                if (this.a >= 0 && this.c && !canScrollVertically(1)) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                } else {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            }
        } else if (action == 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
            this.b = (int) ev.getY();
        } else if (action == 6 || action == 1 || action == 3) {
            getParent().requestDisallowInterceptTouchEvent(false);
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent ev) {
        boolean zOnTouchEvent;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.f) {
            zOnTouchEvent = true;
        } else {
            zOnTouchEvent = super.onTouchEvent(ev);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.des6.w.LayerMaskNestedScrollView", "com_ss_android_ugc_aweme_feed_plato_business_contentconsumption_desclayermaskv2_widget_LayerMaskNestedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LayerMaskNestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LayerMaskNestedScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 225));
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        if (getRecyclerView() != null) {
            RecyclerView recyclerView = getRecyclerView();
            if (recyclerView != null) {
                recyclerView.fling(0, (int) f2);
                return true;
            }
            return true;
        }
        return super.dispatchNestedFling(f, f2, z);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        this.a = i2;
        this.c = z2;
        super.onOverScrolled(i, i2, z, z2);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedFling(View target, float f, float f2, boolean z) {
        Intrinsics.checkNotNullParameter(target, "target");
        return super.onNestedFling(target, f, f2, z);
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed, int i3) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        Function5<? super View, ? super Integer, ? super Integer, ? super int[], ? super Integer, Unit> function5 = this.d;
        if (function5 != null) {
            function5.invoke(target, Integer.valueOf(i), Integer.valueOf(i2), consumed, Integer.valueOf(i3));
        }
        if (this.f) {
            consumed[1] = i2;
        } else {
            if (i2 > 0) {
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                scrollBy(0, i2);
                consumed[1] = consumed[1] + (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                return;
            }
            super.onNestedPreScroll(target, i, i2, consumed, i3);
        }
    }
}
