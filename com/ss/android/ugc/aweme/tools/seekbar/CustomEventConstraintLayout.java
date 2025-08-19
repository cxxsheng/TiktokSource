package com.ss.android.ugc.aweme.tools.seekbar;

import X.C0XNL;
import X.C1373440ljf;
import X.InterfaceC1019500cWn;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.EnableChangeEditPageContainer;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class CustomEventConstraintLayout extends ConstraintLayout implements InterfaceC1019500cWn {
    public C1373440ljf a;

    @Override // android.view.View, X.InterfaceC1019500cWn
    public C1373440ljf getTouchDelegate() {
        return this.a;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        if (EnableChangeEditPageContainer.getEnable()) {
            return true;
        }
        return super.shouldDelayChildPressedState();
    }

    public void setTouchDelegate(C1373440ljf c1373440ljf) {
        this.a = c1373440ljf;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        boolean zOnInterceptTouchEvent;
        C1373440ljf touchDelegate;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (EnableChangeEditPageContainer.getEnable() && (touchDelegate = getTouchDelegate()) != null && touchDelegate.LIZ(ev)) {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.see.CustomEventConstraintLayout", "com_ss_android_ugc_aweme_tools_seekbar_CustomEventConstraintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        boolean zOnTouchEvent;
        C1373440ljf touchDelegate;
        Intrinsics.checkNotNullParameter(event, "event");
        if (EnableChangeEditPageContainer.getEnable() && (touchDelegate = getTouchDelegate()) != null && touchDelegate.LIZ(event)) {
            zOnTouchEvent = true;
        } else {
            zOnTouchEvent = super.onTouchEvent(event);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.see.CustomEventConstraintLayout", "com_ss_android_ugc_aweme_tools_seekbar_CustomEventConstraintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomEventConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
