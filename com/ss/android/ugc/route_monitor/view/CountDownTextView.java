package com.ss.android.ugc.route_monitor.view;

import X.C0XNL;
import X.C305600Brf;
import X.C305610Brg;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class CountDownTextView extends TextView {
    public volatile C305610Brg a;
    public volatile long b;

    @Override // android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.route_monitor.v.CountDownTextView", "com_ss_android_ugc_route_monitor_view_CountDownTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(final C305610Brg c305610Brg) {
        String str;
        if (this.b <= 0) {
            synchronized (this) {
                this.a = null;
                this.b = 0L;
                c305610Brg.LIZIZ.invoke(c305610Brg);
            }
            return;
        }
        long j = this.b / 1000;
        try {
            str = String.format(c305610Brg.LIZ, Arrays.copyOf(new Object[]{Long.valueOf(j)}, 1));
            Intrinsics.checkExpressionValueIsNotNull(str, "java.lang.String.format(this, *args)");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.v.CountDownTextView", "doStartCountdown", "java/lang/Throwable", ProfileManager.VERSION);
            str = String.format("返回(%ds)", Arrays.copyOf(new Object[]{Long.valueOf(j)}, 1));
            Intrinsics.checkExpressionValueIsNotNull(str, "java.lang.String.format(this, *args)");
        }
        setText(str);
        TransmitHandler transmitHandler = C305600Brf.LIZ;
        C305600Brf.LIZ(new Runnable() { // from class: X.0Bre
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.b -= 1000;
                this.a.LIZ(c305610Brg);
            }
        }, c305610Brg.LIZJ);
    }

    public CountDownTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
