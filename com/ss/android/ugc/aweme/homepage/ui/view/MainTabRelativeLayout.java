package com.ss.android.ugc.aweme.homepage.ui.view;

import X.C0XNL;
import X.C1BPZ;
import X.InterfaceC1313410kAq;
import X.InterfaceC1313420kAr;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.highperformanceview.layout.MeasureOnceRelativeLayout2;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.MainTitleMeasureOnceOpt;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MainTabRelativeLayout extends MeasureOnceRelativeLayout2 implements C1BPZ {

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC1313420kAr f10402t;
    public InterfaceC1313410kAq u;

    @Override // X.C1BPZ
    public void setDispatchDelegate(InterfaceC1313420kAr interfaceC1313420kAr) {
        this.f10402t = interfaceC1313420kAr;
    }

    @Override // X.C1BPZ
    public void setOnDispatchTouchEventListener(InterfaceC1313410kAq interfaceC1313410kAq) {
        this.u = interfaceC1313410kAq;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf;
        InterfaceC1313420kAr interfaceC1313420kAr = this.f10402t;
        boolean zDispatchTouchEvent = true;
        if (interfaceC1313420kAr != null && interfaceC1313420kAr.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        InterfaceC1313410kAq interfaceC1313410kAq = this.u;
        if (interfaceC1313410kAq != null) {
            boolValueOf = Boolean.valueOf(interfaceC1313410kAq.LIZIZ(motionEvent));
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            if (motionEvent != null) {
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                motionEventObtain.setAction(3);
                super.dispatchTouchEvent(motionEventObtain);
            }
        } else {
            zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            InterfaceC1313410kAq interfaceC1313410kAq2 = this.u;
            if (interfaceC1313410kAq2 != null) {
                interfaceC1313410kAq2.LIZ(motionEvent, zDispatchTouchEvent);
                return zDispatchTouchEvent;
            }
        }
        return zDispatchTouchEvent;
    }

    @Override // com.bytedance.highperformanceview.layout.MeasureOnceRelativeLayout2, X.C2234511CRa, X.C285500B0v, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.ui.v.MainTabRelativeLayout", "com_ss_android_ugc_aweme_homepage_ui_view_MainTabRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainTabRelativeLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        setEnableOptimize(((Boolean) MainTitleMeasureOnceOpt.LIZ.getValue()).booleanValue());
    }
}
