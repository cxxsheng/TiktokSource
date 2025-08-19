package com.tt.miniapp.view;

import X.C0XNL;
import android.animation.LayoutTransition;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes45.dex */
public class FullScreenVideoLayout extends FrameLayout {
    public boolean com_tt_miniapp_view_FullScreenVideoLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_view_FullScreenVideoLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void exitFullScreen() {
        setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
    }

    private void initTransition() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setAnimator(2, objectAnimatorOfFloat);
        layoutTransition.setDuration(150L);
        setLayoutTransition(layoutTransition);
        setFocusableInTouchMode(true);
        setFocusable(true);
    }

    public void enterFullScreen(View view) {
        bringToFront();
        addView(view);
        setVisibility(0);
        requestFocus();
    }

    public FullScreenVideoLayout(Context context) {
        super(context);
        initTransition();
    }

    public FullScreenVideoLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initTransition();
    }

    public static boolean com_tt_miniapp_view_FullScreenVideoLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(FullScreenVideoLayout fullScreenVideoLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(fullScreenVideoLayout.com_tt_miniapp_view_FullScreenVideoLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, fullScreenVideoLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.v.FullScreenVideoLayout", "com_tt_miniapp_view_FullScreenVideoLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public FullScreenVideoLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initTransition();
    }

    public FullScreenVideoLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        initTransition();
    }
}
