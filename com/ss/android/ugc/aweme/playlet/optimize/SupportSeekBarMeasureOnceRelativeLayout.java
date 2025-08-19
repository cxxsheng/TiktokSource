package com.ss.android.ugc.aweme.playlet.optimize;

import X.C0XNL;
import X.C285520B0x;
import X.InterfaceC285530B0y;
import X.InterfaceC285540B0z;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.highperformanceview.layout.MeasureOnceRelativeLayout2;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.exp.PlayletPerfExp;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class SupportSeekBarMeasureOnceRelativeLayout extends MeasureOnceRelativeLayout2 implements InterfaceC285530B0y {

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC285540B0z f11635t;
    public InterfaceC285540B0z u;

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // X.InterfaceC285530B0y
    public InterfaceC285540B0z getSeekBarTouchDelegate() {
        return this.f11635t;
    }

    @Override // X.InterfaceC285530B0y
    public InterfaceC285540B0z getViewPagerTouchDelegate() {
        return this.u;
    }

    @Override // X.InterfaceC285530B0y
    public void setSeekBarTouchDelegate(InterfaceC285540B0z interfaceC285540B0z) {
        this.f11635t = interfaceC285540B0z;
    }

    @Override // X.InterfaceC285530B0y
    public void setViewPagerTouchDelegate(InterfaceC285540B0z interfaceC285540B0z) {
        this.u = interfaceC285540B0z;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        boolean zOnInterceptTouchEvent;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (C285520B0x.LIZ(this, ev)) {
            zOnInterceptTouchEvent = true;
            requestDisallowInterceptTouchEvent(true);
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(ev);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.opt.SupportSeekBarMeasureOnceRelativeLayout", "com_ss_android_ugc_aweme_playlet_optimize_SupportSeekBarMeasureOnceRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.highperformanceview.layout.MeasureOnceRelativeLayout2, X.C2234511CRa, X.C285500B0v, android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        boolean zOnTouchEvent;
        Intrinsics.checkNotNullParameter(event, "event");
        if (C285520B0x.LIZIZ(this, event)) {
            zOnTouchEvent = true;
        } else {
            zOnTouchEvent = super.onTouchEvent(event);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.opt.SupportSeekBarMeasureOnceRelativeLayout", "com_ss_android_ugc_aweme_playlet_optimize_SupportSeekBarMeasureOnceRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupportSeekBarMeasureOnceRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        setEnableOptimize(PlayletPerfExp.LIZ().LJIIIZ());
    }
}
