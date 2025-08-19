package com.ss.android.ugc.aweme.socialnotice.view.diyview;

import X.C0XNL;
import X.InterfaceC1058603yH;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes12.dex */
public final class InteractiveTabSwitchLayout extends LinearLayout {
    public final InterfaceC1058603yH getOnItemClickListener() {
        return null;
    }

    public final void setOnItemClickListener(InterfaceC1058603yH interfaceC1058603yH) {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.v.diy.InteractiveTabSwitchLayout", "com_ss_android_ugc_aweme_socialnotice_view_diyview_InteractiveTabSwitchLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public InteractiveTabSwitchLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }
}
