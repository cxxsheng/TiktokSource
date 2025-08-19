package com.ss.android.ugc.aweme.commercialize.views;

import X.C0XNL;
import X.InterfaceC2222408gV;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.highperformanceview.layout.MeasureOnceRelativeLayout2;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class BDLongClickContainerRelativeView extends MeasureOnceRelativeLayout2 {

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC2222408gV f9214t;

    public final InterfaceC2222408gV getMTouchDelegate() {
        return this.f9214t;
    }

    public final void setMTouchDelegate(InterfaceC2222408gV interfaceC2222408gV) {
        this.f9214t = interfaceC2222408gV;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return super.dispatchTouchEvent(ev);
    }

    @Override // com.bytedance.highperformanceview.layout.MeasureOnceRelativeLayout2, X.C2234511CRa, X.C285500B0v, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        InterfaceC2222408gV interfaceC2222408gV = this.f9214t;
        if (interfaceC2222408gV != null) {
            zOnTouchEvent = interfaceC2222408gV.dispatchTouch(motionEvent);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.BDLongClickContainerRelativeView", "com_ss_android_ugc_aweme_commercialize_views_BDLongClickContainerRelativeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BDLongClickContainerRelativeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setWillNotDraw(false);
    }
}
