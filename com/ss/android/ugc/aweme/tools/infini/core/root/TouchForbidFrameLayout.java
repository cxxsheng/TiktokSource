package com.ss.android.ugc.aweme.tools.infini.core.root;

import X.C0XNL;
import X.InterfaceC2141408Kj;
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
public final class TouchForbidFrameLayout extends FrameLayout {
    public boolean a;
    public String b;
    public InterfaceC2141408Kj c;

    public final InterfaceC2141408Kj getOnTouchEventListener() {
        return this.c;
    }

    public final String getSetForbidFrom() {
        return this.b;
    }

    public final void setForbid(boolean z) {
        this.a = z;
    }

    public final void setOnTouchEventListener(InterfaceC2141408Kj interfaceC2141408Kj) {
        this.c = interfaceC2141408Kj;
    }

    public final void setSetForbidFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.b = str;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        InterfaceC2141408Kj interfaceC2141408Kj;
        boolean zOnInterceptTouchEvent = true;
        if (!this.a) {
            if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
                if (numValueOf.intValue() == 0) {
                    InterfaceC2141408Kj interfaceC2141408Kj2 = this.c;
                    if (interfaceC2141408Kj2 != null) {
                        interfaceC2141408Kj2.onDown(motionEvent);
                    }
                } else if (numValueOf.intValue() == 1 && (interfaceC2141408Kj = this.c) != null) {
                    interfaceC2141408Kj.onUp(motionEvent);
                }
            }
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.co.roo.TouchForbidFrameLayout", "com_ss_android_ugc_aweme_tools_infini_core_root_TouchForbidFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent ev) {
        boolean zOnTouchEvent;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.a) {
            zOnTouchEvent = true;
        } else {
            zOnTouchEvent = super.onTouchEvent(ev);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.co.roo.TouchForbidFrameLayout", "com_ss_android_ugc_aweme_tools_infini_core_root_TouchForbidFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TouchForbidFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = "";
    }
}
