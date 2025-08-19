package com.ss.android.ugc.aweme.search.vision.widget.blur;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes45.dex */
public class CRealtimeBlurView extends RealtimeBlurView {
    @Override // com.ss.android.ugc.aweme.search.vision.widget.blur.RealtimeBlurView
    public View getActivityDecorView() {
        return getRootView();
    }

    @Override // com.ss.android.ugc.aweme.search.vision.widget.blur.RealtimeBlurView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.w.blu2.CRealtimeBlurView", "com_ss_android_ugc_aweme_search_vision_widget_blur_CRealtimeBlurView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public CRealtimeBlurView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
