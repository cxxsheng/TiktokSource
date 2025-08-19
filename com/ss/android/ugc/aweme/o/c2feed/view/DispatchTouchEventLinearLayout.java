package com.ss.android.ugc.aweme.o.c2feed.view;

import X.C0XNL;
import X.InterfaceC1063603z5;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DispatchTouchEventLinearLayout extends LinearLayout {
    public InterfaceC1063603z5 a;

    public final void setOnDispatchTouchEventListener(InterfaceC1063603z5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        boolean zDispatchTouchEvent;
        Intrinsics.checkNotNullParameter(ev, "ev");
        try {
            zDispatchTouchEvent = super.dispatchTouchEvent(ev);
        } catch (IllegalArgumentException e) {
            e = e;
            zDispatchTouchEvent = false;
        }
        try {
            InterfaceC1063603z5 interfaceC1063603z5 = this.a;
            if (interfaceC1063603z5 != null) {
                interfaceC1063603z5.onDispatchTouchEvent(ev);
                return zDispatchTouchEvent;
            }
        } catch (IllegalArgumentException e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.c2.v.dis40", "dis2toe", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return zDispatchTouchEvent;
        }
        return zDispatchTouchEvent;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.c2.v.dis40", "com_ss_android_ugc_aweme_o_c2feed_view_DispatchTouchEventLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DispatchTouchEventLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
