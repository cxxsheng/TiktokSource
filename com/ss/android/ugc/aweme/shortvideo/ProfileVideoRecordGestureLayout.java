package com.ss.android.ugc.aweme.shortvideo;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.recorder.gesture.api.VideoRecordGestureLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes23.dex */
public class ProfileVideoRecordGestureLayout extends VideoRecordGestureLayout {
    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // com.bytedance.creativex.recorder.gesture.api.VideoRecordGestureLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ProfileVideoRecordGestureLayout", "com_ss_android_ugc_aweme_shortvideo_ProfileVideoRecordGestureLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ProfileVideoRecordGestureLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
