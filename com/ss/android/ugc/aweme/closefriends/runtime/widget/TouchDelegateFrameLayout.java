package com.ss.android.ugc.aweme.closefriends.runtime.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TouchDelegateFrameLayout extends FrameLayout {
    public Function1<? super Function0<Boolean>, Boolean> a;
    public Function1<? super Function0<Boolean>, Boolean> b;

    public final Function1<Function0<Boolean>, Boolean> getOnDispatchTouchDelegate() {
        return this.a;
    }

    public final Function1<Function0<Boolean>, Boolean> getOnInterceptTouchDelegate() {
        return this.b;
    }

    public final void setOnDispatchTouchDelegate(Function1<? super Function0<Boolean>, Boolean> function1) {
        this.a = function1;
    }

    public final void setOnInterceptTouchDelegate(Function1<? super Function0<Boolean>, Boolean> function1) {
        this.b = function1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        Function1<? super Function0<Boolean>, Boolean> function1 = this.a;
        if (function1 != null) {
            return function1.invoke(new ALambdaS529S0200000_4(this, ev, 22)).booleanValue();
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.ru.w.TouchDelegateFrameLayout", "com_ss_android_ugc_aweme_closefriends_runtime_widget_TouchDelegateFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        Function1<? super Function0<Boolean>, Boolean> function1 = this.b;
        if (function1 != null) {
            zOnInterceptTouchEvent = function1.invoke(new ALambdaS529S0200000_4(this, motionEvent, 23)).booleanValue();
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.ru.w.TouchDelegateFrameLayout", "com_ss_android_ugc_aweme_closefriends_runtime_widget_TouchDelegateFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TouchDelegateFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
