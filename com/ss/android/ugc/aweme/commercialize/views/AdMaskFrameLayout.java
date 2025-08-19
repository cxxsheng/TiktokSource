package com.ss.android.ugc.aweme.commercialize.views;

import X.C0XNL;
import X.InterfaceC2141308Ki;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class AdMaskFrameLayout extends FrameLayout {
    public InterfaceC2141308Ki a;

    public final InterfaceC2141308Ki getOnMaskTouchListener() {
        return this.a;
    }

    public final void setOnMaskTouchListener(InterfaceC2141308Ki interfaceC2141308Ki) {
        this.a = interfaceC2141308Ki;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdMaskFrameLayout(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        InterfaceC2141308Ki interfaceC2141308Ki = this.a;
        if (interfaceC2141308Ki != null) {
            interfaceC2141308Ki.onMaskTouchEvent(ev);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.AdMaskFrameLayout", "com_ss_android_ugc_aweme_commercialize_views_AdMaskFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdMaskFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
