package com.bytedance.ies.uikit.scrollview;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ScrollView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import defpackage.v2;

/* loaded from: classes20.dex */
public class FlowScrollView extends ScrollView {
    public int mLastY;
    public FlowListener mListener;

    public interface FlowListener {
        int getBottomThreshold();

        void onScrollChanged(int i, int i2, int i3, int i4, int i5);

        void onScrollToBottom();
    }

    public boolean com_bytedance_ies_uikit_scrollview_FlowScrollView__dispatchTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    public boolean com_bytedance_ies_uikit_scrollview_FlowScrollView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_scrollview_FlowScrollView_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_dispatchScrollViewTouchEvent(this, motionEvent);
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_scrollview_FlowScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void setFLowListener(FlowListener flowListener) {
        this.mListener = flowListener;
    }

    public FlowScrollView(Context context) {
        super(context);
        this.mLastY = -100;
    }

    public FlowScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mLastY = -100;
    }

    public static boolean com_bytedance_ies_uikit_scrollview_FlowScrollView_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_dispatchScrollViewTouchEvent(FlowScrollView flowScrollView, MotionEvent motionEvent) {
        if (JatoBoostLancet.isEnable("dispatchScrollViewTouchEvent")) {
            PlayerJatoHelper.onViewScroll();
        }
        return flowScrollView.com_bytedance_ies_uikit_scrollview_FlowScrollView__dispatchTouchEvent$___twin___(motionEvent);
    }

    public static boolean com_bytedance_ies_uikit_scrollview_FlowScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(FlowScrollView flowScrollView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(flowScrollView.com_bytedance_ies_uikit_scrollview_FlowScrollView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, flowScrollView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.scrollview.FlowScrollView", "com_bytedance_ies_uikit_scrollview_FlowScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public FlowScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mLastY = -100;
    }

    @Override // android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        if (this.mListener != null) {
            int height = getHeight();
            int iComputeVerticalScrollRange = computeVerticalScrollRange();
            if (iComputeVerticalScrollRange - i2 <= this.mListener.getBottomThreshold() + height) {
                this.mListener.onScrollToBottom();
            }
            int i5 = this.mLastY;
            if (i5 == -100) {
                this.mLastY = i2;
                this.mListener.onScrollChanged(i2, i4, i5, height, iComputeVerticalScrollRange);
            } else {
                if (Math.abs(i2 - i5) <= height) {
                    return;
                }
                int i6 = this.mLastY;
                this.mLastY = i2;
                this.mListener.onScrollChanged(i2, i4, i6, height, iComputeVerticalScrollRange);
            }
        }
    }
}
