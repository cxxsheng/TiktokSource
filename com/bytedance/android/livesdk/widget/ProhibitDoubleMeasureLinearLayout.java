package com.bytedance.android.livesdk.widget;

import X.C04MI;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Deprecated;

/* loaded from: classes12.dex */
public final class ProhibitDoubleMeasureLinearLayout extends LinearLayout {
    public final Boolean a;

    @Override // android.view.View, android.view.ViewParent
    @Deprecated(message = "Deprecated in Java")
    public final void requestFitSystemWindows() {
        if (this.a.booleanValue()) {
            return;
        }
        super.requestFitSystemWindows();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.ProhibitDoubleMeasureLinearLayout", "com_bytedance_android_livesdk_widget_ProhibitDoubleMeasureLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ProhibitDoubleMeasureLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = C04MI.LIZ.getValue();
    }
}
