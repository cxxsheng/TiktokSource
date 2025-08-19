package com.ss.android.ugc.aweme.sidebar.ui;

import X.C0XNL;
import X.C0XQ5;
import X.C0XQ6;
import X.C2380109Ee;
import android.content.Context;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.MotionEvent;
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
public final class ProfileSideBarStretchScrollView extends C2380109Ee {
    public C0XQ5 d;
    public int e;
    public boolean f;
    public boolean g;
    public final Lazy h;
    public C0XQ6 i;

    public final CountDownTimer getScrollCountTimer() {
        return (CountDownTimer) this.h.getValue();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.i = new C0XQ6(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.i = null;
        getScrollCountTimer().cancel();
    }

    public void setScrollStateChangeListener(C0XQ5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d = listener;
    }

    public final void setScrollSate(int i) {
        this.e = i;
        C0XQ5 c0xq5 = this.d;
        if (c0xq5 != null) {
            c0xq5.onStateChanged(i);
        }
    }

    @Override // X.C2380109Ee, androidx.core.widget.NestedScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent ev) {
        C0XQ6 c0xq6;
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action != 0 && action != 2) {
            if ((action == 1 || action == 3) && (c0xq6 = this.i) != null) {
                c0xq6.LIZ(false);
            }
        } else {
            C0XQ6 c0xq62 = this.i;
            if (c0xq62 != null) {
                c0xq62.LIZ(true);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.ui.ProfileSideBarStretchScrollView", "com_ss_android_ugc_aweme_sidebar_ui_ProfileSideBarStretchScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProfileSideBarStretchScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileSideBarStretchScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = 2;
        this.h = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS851S0100000_20(this, 795));
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        C0XQ6 c0xq6 = this.i;
        if (c0xq6 != null) {
            ProfileSideBarStretchScrollView profileSideBarStretchScrollView = c0xq6.LIZ;
            if (!profileSideBarStretchScrollView.g) {
                profileSideBarStretchScrollView.getScrollCountTimer().cancel();
                ProfileSideBarStretchScrollView profileSideBarStretchScrollView2 = c0xq6.LIZ;
                if (profileSideBarStretchScrollView2.e != 1) {
                    profileSideBarStretchScrollView2.setScrollSate(1);
                }
                CountDownTimer scrollCountTimer = c0xq6.LIZ.getScrollCountTimer();
                if (scrollCountTimer != null) {
                    CallbackContextCarrier.captureAndSet(scrollCountTimer);
                }
                scrollCountTimer.start();
            }
        }
    }
}
