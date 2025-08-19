package com.ss.android.ugc.aweme.sidebar;

import X.C0XJU;
import X.C0XJV;
import X.C0XJZ;
import X.C0XNL;
import android.content.Context;
import android.graphics.Point;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.widget.NestedScrollView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SideBarNestedScrollView extends NestedScrollView {
    public C0XJU a;
    public int b;
    public boolean c;
    public boolean d;
    public final int e;
    public boolean f;
    public boolean g;
    public float h;
    public float i;
    public final Lazy j;
    public C0XJV k;

    public final CountDownTimer getScrollCountTimer() {
        return (CountDownTimer) this.j.getValue();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.k = new C0XJV(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.k = null;
        getScrollCountTimer().cancel();
    }

    public final void setScrollStateChangedListener(C0XJU listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
    }

    public final void setScrollSate(int i) {
        this.b = i;
        C0XJU c0xju = this.a;
        if (c0xju != null) {
            c0xju.onStateChanged(i);
        }
    }

    public final void LJFF(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Point point = new Point();
        ViewParent parent = view.getParent();
        Intrinsics.checkNotNullExpressionValue(parent, "getParent(...)");
        LJ(this, parent, view, point);
        smoothScrollTo(0, point.y);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action == 0) {
            this.f = false;
            this.g = true;
            this.h = ev.getX();
            this.i = ev.getY();
        } else if (action == 2) {
            if ((!this.f && Math.abs(ev.getX() - this.h) > this.e) || Math.abs(ev.getY() - this.i) > this.e) {
                this.f = true;
                this.g = false;
            }
        } else if (action == 3) {
            this.g = false;
            this.f = false;
        } else if (action == 1) {
            if (C0XJZ.LIZ != 1 && this.g && C0XJZ.LIZ(ev, this)) {
                C0XJZ.LIZ = 1;
            }
            if (C0XJZ.LIZIZ != 1 && this.f) {
                C0XJZ.LIZIZ = 1;
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent ev) {
        C0XJV c0xjv;
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action != 0 && action != 2) {
            if ((action == 1 || action == 3) && (c0xjv = this.k) != null) {
                c0xjv.LIZ(false);
            }
        } else {
            C0XJV c0xjv2 = this.k;
            if (c0xjv2 != null) {
                c0xjv2.LIZ(true);
            }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.SideBarNestedScrollView", "com_ss_android_ugc_aweme_sidebar_SideBarNestedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SideBarNestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SideBarNestedScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = 2;
        this.e = ViewConfiguration.get(context).getScaledTouchSlop();
        this.j = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS851S0100000_20(this, 711));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJ(ViewGroup viewGroup, ViewParent viewParent, View view, Point point) {
        Intrinsics.checkNotNull(viewParent, "null cannot be cast to non-null type android.view.ViewGroup");
        View view2 = (View) viewParent;
        point.x += view.getLeft();
        point.y += view.getTop();
        if (view2.equals(viewGroup)) {
            return;
        }
        ViewParent parent = view2.getParent();
        Intrinsics.checkNotNullExpressionValue(parent, "getParent(...)");
        LJ(viewGroup, parent, view2, point);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        C0XJV c0xjv = this.k;
        if (c0xjv != null) {
            SideBarNestedScrollView sideBarNestedScrollView = c0xjv.LIZ;
            if (!sideBarNestedScrollView.d) {
                sideBarNestedScrollView.getScrollCountTimer().cancel();
                SideBarNestedScrollView sideBarNestedScrollView2 = c0xjv.LIZ;
                if (sideBarNestedScrollView2.b != 1) {
                    sideBarNestedScrollView2.setScrollSate(1);
                }
                CountDownTimer scrollCountTimer = c0xjv.LIZ.getScrollCountTimer();
                if (scrollCountTimer != null) {
                    CallbackContextCarrier.captureAndSet(scrollCountTimer);
                }
                scrollCountTimer.start();
            }
        }
    }
}
