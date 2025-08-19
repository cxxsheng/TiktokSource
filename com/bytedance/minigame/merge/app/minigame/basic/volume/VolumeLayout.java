package com.bytedance.minigame.merge.app.minigame.basic.volume;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class VolumeLayout extends LinearLayout {
    public OnInterceptTouchListener mInterceptTouchListener;
    public int mMaxW;

    public interface OnInterceptTouchListener {
        boolean onInterceptTouchEvent(MotionEvent motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_minigame_merge_app_minigame_basic_volume_VolumeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public VolumeLayout(Context context) {
        super(context);
    }

    public void setInterceptTouchListener(OnInterceptTouchListener onInterceptTouchListener) {
        this.mInterceptTouchListener = onInterceptTouchListener;
    }

    public void setMaxWidth(int i) {
        this.mMaxW = i;
    }

    public boolean com_bytedance_minigame_merge_app_minigame_basic_volume_VolumeLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return isShown();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        OnInterceptTouchListener onInterceptTouchListener = this.mInterceptTouchListener;
        if (onInterceptTouchListener != null && onInterceptTouchListener.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public VolumeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static boolean com_bytedance_minigame_merge_app_minigame_basic_volume_VolumeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(VolumeLayout volumeLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(volumeLayout.com_bytedance_minigame_merge_app_minigame_basic_volume_VolumeLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, volumeLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bas1.vol.VolumeLayout", "com_bytedance_minigame_merge_app_minigame_basic_volume_VolumeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public VolumeLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public VolumeLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int iMin = Math.min(i, this.mMaxW);
        if (i != i3 && i != iMin) {
            getLayoutParams().width = iMin;
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.basic.volume.VolumeLayout.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    VolumeLayout.this.requestLayout();
                }
            });
            AppBrandLogger.d("_Volume_Panel.Layout", "onSizeChanged force w=", Integer.valueOf(iMin), Boolean.valueOf(isInLayout()));
        }
        AppBrandLogger.d("_Volume_Panel.Layout", "onSizeChanged:", Integer.valueOf(i));
    }
}
