package com.ss.android.ugc.aweme.c2recommend.helper;

import X.C0XNL;
import X.InterfaceC1327140kWz;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PinchEntranceConfigExp;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class C2RecommendGestureFrameLayout extends FrameLayout {
    public InterfaceC1327140kWz a;
    public float b;
    public boolean c;
    public Function0<Unit> d;
    public boolean e;
    public final Lazy f;

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
    }

    private final ScaleGestureDetector getMScaleGesture() {
        return (ScaleGestureDetector) this.f.getValue();
    }

    public final void setOnPinchListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d = listener;
    }

    public final void setPinchActionListener(InterfaceC1327140kWz listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ViewGroup viewGroup;
        if (motionEvent != null && motionEvent.getActionMasked() == 5) {
            this.c = true;
            ViewParent parent = getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                viewGroup.requestDisallowInterceptTouchEvent(true);
            }
            getMScaleGesture().onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(this.c);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2r.h.C2RecommendGestureFrameLayout", "com_ss_android_ugc_aweme_c2recommend_helper_C2RecommendGestureFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Function0<Unit> function0;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(event, "event");
        getMScaleGesture().onTouchEvent(event);
        if (event.getActionMasked() == 1 || event.getActionMasked() == 3) {
            this.c = false;
            ViewParent parent = getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                viewGroup.requestDisallowInterceptTouchEvent(false);
            }
            if (this.b > C2PinchEntranceConfigExp.LJFF() && (function0 = this.d) != null) {
                function0.invoke();
            }
            if (this.e) {
                InterfaceC1327140kWz interfaceC1327140kWz = this.a;
                if (interfaceC1327140kWz != null) {
                    interfaceC1327140kWz.LIZ();
                }
                this.e = false;
            }
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(true, event, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2r.h.C2RecommendGestureFrameLayout", "com_ss_android_ugc_aweme_c2recommend_helper_C2RecommendGestureFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2RecommendGestureFrameLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.b = 1.0f;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS553S0200000_28(context, this, 16));
    }
}
