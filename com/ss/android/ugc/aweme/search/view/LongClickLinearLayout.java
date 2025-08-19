package com.ss.android.ugc.aweme.search.view;

import X.C0BRG;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class LongClickLinearLayout extends LinearLayout {
    public static final Lazy<Long> h = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(351));
    public static final Lazy<Long> i = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(352));
    public final Lazy a;
    public long b;
    public float c;
    public float d;
    public boolean e;
    public boolean f;
    public final C0BRG g;

    private final int getTouchSlop() {
        return ((Number) this.a.getValue()).intValue();
    }

    @Override // android.view.View
    public final boolean performLongClick() {
        boolean z;
        if (!this.e && !super.performLongClick()) {
            z = false;
        } else {
            z = true;
        }
        this.e = z;
        return z;
    }

    public final boolean LIZ() {
        if (this.f && System.nanoTime() - this.b > i.getValue().longValue()) {
            performLongClick();
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        if (motionEvent != null) {
            int actionMasked = motionEvent.getActionMasked();
            zOnTouchEvent = false;
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    TimonTransmit.android_view_View_removeCallbacks(this, this.g);
                }
            } else {
                this.f = false;
            }
            if (this.e || super.onTouchEvent(motionEvent)) {
                zOnTouchEvent = true;
            }
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.v.LongClickLinearLayout", "com_ss_android_ugc_aweme_search_view_LongClickLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zLIZ;
        boolean z = true;
        if (!super.onInterceptTouchEvent(motionEvent)) {
            if (motionEvent != null) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 0) {
                    if (actionMasked != 1) {
                        if (actionMasked != 2) {
                            if (actionMasked == 3) {
                                TimonTransmit.android_view_View_removeCallbacks(this, this.g);
                            }
                        } else {
                            if (Math.abs(motionEvent.getX() - this.c) > getTouchSlop() || Math.abs(motionEvent.getY() - this.d) > getTouchSlop()) {
                                this.f = false;
                            }
                            if (!this.e) {
                                zLIZ = LIZ();
                                if (!zLIZ) {
                                }
                            }
                        }
                    } else {
                        TimonTransmit.android_view_View_removeCallbacks(this, this.g);
                        if (!this.e) {
                            zLIZ = LIZ();
                            if (!zLIZ) {
                            }
                        }
                    }
                } else {
                    this.b = System.nanoTime();
                    this.c = motionEvent.getX();
                    this.d = motionEvent.getY();
                    this.e = false;
                    boolean zIsLongClickable = isLongClickable();
                    this.f = zIsLongClickable;
                    if (zIsLongClickable) {
                        TimonTransmit.android_view_View_postDelayed(this, this.g, h.getValue().longValue());
                    }
                }
                z = false;
            } else {
                z = false;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.v.LongClickLinearLayout", "com_ss_android_ugc_aweme_search_view_LongClickLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0BRG] */
    public LongClickLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 326));
        this.f = true;
        this.g = new Runnable() { // from class: X.0BRG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.performLongClick();
            }
        };
    }
}
