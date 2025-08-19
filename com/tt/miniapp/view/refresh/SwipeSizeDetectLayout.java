package com.tt.miniapp.view.refresh;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.ISizeDetect;
import defpackage.v2;

/* loaded from: classes4.dex */
public class SwipeSizeDetectLayout extends SwipeToLoadLayout implements ISizeDetect {
    public ISizeDetect.WindowSizeChangeListener mSizeChangeListener;

    public boolean com_tt_miniapp_view_refresh_SwipeSizeDetectLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tt.miniapp.view.refresh.SwipeToLoadLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_view_refresh_SwipeSizeDetectLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.tt.miniapp.ISizeDetect
    public void setWindowSizeListener(ISizeDetect.WindowSizeChangeListener windowSizeChangeListener) {
        this.mSizeChangeListener = windowSizeChangeListener;
    }

    public SwipeSizeDetectLayout(Context context) {
        super(context);
    }

    public SwipeSizeDetectLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static boolean com_tt_miniapp_view_refresh_SwipeSizeDetectLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(SwipeSizeDetectLayout swipeSizeDetectLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(swipeSizeDetectLayout.com_tt_miniapp_view_refresh_SwipeSizeDetectLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, swipeSizeDetectLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.v.ref.SwipeSizeDetectLayout", "com_tt_miniapp_view_refresh_SwipeSizeDetectLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public SwipeSizeDetectLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        ISizeDetect.WindowSizeChangeListener windowSizeChangeListener;
        super.onSizeChanged(i, i2, i3, i4);
        if ((i4 == 0 && i3 == 0) || (windowSizeChangeListener = this.mSizeChangeListener) == null) {
            return;
        }
        windowSizeChangeListener.onWindowSizeChange(i, i2);
    }
}
