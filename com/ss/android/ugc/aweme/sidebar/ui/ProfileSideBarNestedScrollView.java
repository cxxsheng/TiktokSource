package com.ss.android.ugc.aweme.sidebar.ui;

import X.C0XNL;
import X.C0XQ3;
import X.C0XQ5;
import android.content.Context;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.MotionEvent;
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
public final class ProfileSideBarNestedScrollView extends NestedScrollView {
    public C0XQ5 a;
    public int b;
    public boolean c;
    public boolean d;
    public final Lazy e;
    public C0XQ3 f;

    public final CountDownTimer getScrollCountTimer() {
        return (CountDownTimer) this.e.getValue();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f = new C0XQ3(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f = null;
        getScrollCountTimer().cancel();
    }

    public void setScrollStateChangeListener(C0XQ5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
    }

    public final void setScrollSate(int i) {
        this.b = i;
        C0XQ5 c0xq5 = this.a;
        if (c0xq5 != null) {
            c0xq5.onStateChanged(i);
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent ev) {
        C0XQ3 c0xq3;
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action != 0 && action != 2) {
            if ((action == 1 || action == 3) && (c0xq3 = this.f) != null) {
                c0xq3.LIZ(false);
            }
        } else {
            C0XQ3 c0xq32 = this.f;
            if (c0xq32 != null) {
                c0xq32.LIZ(true);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.ui.ProfileSideBarNestedScrollView", "com_ss_android_ugc_aweme_sidebar_ui_ProfileSideBarNestedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProfileSideBarNestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileSideBarNestedScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = 2;
        this.e = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS851S0100000_20(this, 794));
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        C0XQ3 c0xq3 = this.f;
        if (c0xq3 != null) {
            ProfileSideBarNestedScrollView profileSideBarNestedScrollView = c0xq3.LIZ;
            if (!profileSideBarNestedScrollView.d) {
                profileSideBarNestedScrollView.getScrollCountTimer().cancel();
                ProfileSideBarNestedScrollView profileSideBarNestedScrollView2 = c0xq3.LIZ;
                if (profileSideBarNestedScrollView2.b != 1) {
                    profileSideBarNestedScrollView2.setScrollSate(1);
                }
                CountDownTimer scrollCountTimer = c0xq3.LIZ.getScrollCountTimer();
                if (scrollCountTimer != null) {
                    CallbackContextCarrier.captureAndSet(scrollCountTimer);
                }
                scrollCountTimer.start();
            }
        }
    }
}
