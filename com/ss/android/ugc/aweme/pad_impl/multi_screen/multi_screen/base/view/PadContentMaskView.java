package com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view;

import X.C0XNL;
import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PadContentMaskView extends View {
    public boolean a;
    public final Lazy b;
    public float c;
    public float d;
    public MotionEvent e;
    public long f;
    public boolean g;

    public final boolean getEnableScroll() {
        return this.a;
    }

    private final View getOutRootView() {
        return (View) this.b.getValue();
    }

    public final void setEnableScroll(boolean z) {
        if (this.a != z) {
            if (this.g) {
                MotionEvent motionEventObtain = MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0);
                Intrinsics.checkNotNullExpressionValue(motionEventObtain, "obtain(...)");
                View outRootView = getOutRootView();
                if (outRootView != null) {
                    outRootView.dispatchTouchEvent(motionEventObtain);
                }
            }
            this.c = 0.0f;
            this.d = 0.0f;
            this.g = false;
            this.f = 0L;
        }
        this.a = z;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        Integer numValueOf;
        if (!this.a) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else {
            if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getActionMasked())) != null) {
                if (numValueOf.intValue() == 0) {
                    this.c = motionEvent.getX();
                    this.d = motionEvent.getY();
                    motionEvent.getX();
                    motionEvent.getY();
                    this.g = false;
                    this.f = SystemClock.uptimeMillis();
                    this.e = MotionEvent.obtain(motionEvent);
                } else if (numValueOf.intValue() == 2) {
                    if (this.g) {
                        LIZ(motionEvent, false);
                    } else {
                        float fAbs = Math.abs(motionEvent.getX() - this.c);
                        float fAbs2 = Math.abs(motionEvent.getY() - this.d);
                        if (fAbs2 > fAbs * 2 && fAbs2 > ViewConfiguration.get(getContext()).getScaledTouchSlop()) {
                            this.g = true;
                            LIZ(motionEvent, true);
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        motionEvent.getX();
                        motionEvent.getY();
                    }
                } else if (numValueOf.intValue() == 3 || numValueOf.intValue() == 1) {
                    if (this.g) {
                        View outRootView = getOutRootView();
                        if (outRootView != null) {
                            outRootView.dispatchTouchEvent(motionEvent);
                        }
                    } else {
                        performClick();
                    }
                    this.c = 0.0f;
                    this.d = 0.0f;
                    this.g = false;
                    this.f = 0L;
                }
            }
            zOnTouchEvent = true;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.mul2.mul2.ba.v.PadContentMaskView", "com_ss_android_ugc_aweme_pad_impl_multi_screen_multi_screen_base_view_PadContentMaskView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadContentMaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(557));
    }

    public final void LIZ(MotionEvent motionEvent, boolean z) {
        MotionEvent motionEvent2;
        View outRootView;
        if (z && (motionEvent2 = this.e) != null && (outRootView = getOutRootView()) != null) {
            outRootView.dispatchTouchEvent(motionEvent2);
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(this.f, SystemClock.uptimeMillis(), 2, this.c, motionEvent.getY(), 0);
        Intrinsics.checkNotNull(motionEventObtain);
        View outRootView2 = getOutRootView();
        if (outRootView2 != null) {
            outRootView2.dispatchTouchEvent(motionEventObtain);
        }
    }
}
