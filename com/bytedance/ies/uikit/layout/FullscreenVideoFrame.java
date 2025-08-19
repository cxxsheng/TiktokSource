package com.bytedance.ies.uikit.layout;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes23.dex */
public class FullscreenVideoFrame extends FrameLayout {
    public Listener mListener;

    public interface Listener {
        void onHideFullscreenVideoFrame();
    }

    public boolean com_bytedance_ies_uikit_layout_FullscreenVideoFrame__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_layout_FullscreenVideoFrame_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    private void init() {
        setFocusable(true);
        setFocusableInTouchMode(true);
    }

    public void setListener(Listener listener) {
        this.mListener = listener;
    }

    public FullscreenVideoFrame(Context context) {
        super(context);
        init();
    }

    public FullscreenVideoFrame(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 4) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            Listener listener = this.mListener;
            if (listener != null) {
                listener.onHideFullscreenVideoFrame();
                return true;
            }
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static boolean com_bytedance_ies_uikit_layout_FullscreenVideoFrame_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(FullscreenVideoFrame fullscreenVideoFrame, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(fullscreenVideoFrame.com_bytedance_ies_uikit_layout_FullscreenVideoFrame__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, fullscreenVideoFrame);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.lay.FullscreenVideoFrame", "com_bytedance_ies_uikit_layout_FullscreenVideoFrame_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public FullscreenVideoFrame(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }
}
