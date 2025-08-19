package com.ss.android.ugc.aweme.commercialize.views;

import X.C0XNL;
import X.C195Z;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdHalfWebPageMaskLayer extends FrameLayout implements View.OnTouchListener {
    public C195Z a;
    public long b;
    public float c;
    public float d;
    public boolean e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdHalfWebPageMaskLayer(Context context) {
        this(context, null, 6);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdHalfWebPageMaskLayer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final C195Z getCallback() {
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LIZ(true);
    }

    public final void LIZIZ() {
        setVisibility(8);
        setAlpha(0.0f);
        this.e = false;
        this.a = null;
    }

    public final void LIZJ() {
        animate().alpha(0.8f).withStartAction(new Runnable() { // from class: X.195X
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setVisibility(0);
            }
        }).setDuration(100L).start();
        C195Z c195z = this.a;
        if (c195z != null) {
            c195z.onShow();
        }
        this.e = true;
    }

    public final void setCallback(C195Z c195z) {
        this.a = c195z;
    }

    public final void setShowing(boolean z) {
        this.e = z;
    }

    public final void LIZ(boolean z) {
        animate().alpha(0.0f).withEndAction(new Runnable() { // from class: X.195W
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setVisibility(8);
            }
        }).setDuration(100L).start();
        C195Z c195z = this.a;
        if (c195z != null) {
            c195z.onDismiss(z);
        }
        this.e = false;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        requestDisallowInterceptTouchEvent(true);
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(true, event, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.AdHalfWebPageMaskLayer", "com_ss_android_ugc_aweme_commercialize_views_AdHalfWebPageMaskLayer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v, MotionEvent event) {
        C195Z c195z;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action == 1) {
                float x = event.getX();
                float y = event.getY();
                if (System.currentTimeMillis() - this.b <= 100) {
                    float f = this.c;
                    float f2 = this.d;
                    float fAbs = Math.abs(f - x);
                    float fAbs2 = Math.abs(f2 - y);
                    if (fAbs <= 50.0f && fAbs2 <= 50.0f && (c195z = this.a) != null) {
                        c195z.onClick();
                    }
                }
            }
            return false;
        }
        this.b = System.currentTimeMillis();
        this.c = event.getX();
        this.d = event.getY();
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AdHalfWebPageMaskLayer(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, this);
        LIZIZ();
        setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.12X4
            @Override // android.view.View.AccessibilityDelegate
            public final void sendAccessibilityEvent(View host, int i2) {
                Intrinsics.checkNotNullParameter(host, "host");
                if (i2 != 128) {
                    super.sendAccessibilityEvent(host, i2);
                }
            }
        });
    }
}
