package com.tt.miniapp.cast.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;

/* loaded from: classes12.dex */
public final class CastTvImageView extends ImageView {
    public void com_tt_miniapp_cast_widget_CastTvImageView__onDetachedFromWindow$___twin___() {
        super.onDetachedFromWindow();
    }

    public boolean com_tt_miniapp_cast_widget_CastTvImageView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        com_tt_miniapp_cast_widget_CastTvImageView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(this);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_cast_widget_CastTvImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public static void com_tt_miniapp_cast_widget_CastTvImageView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(CastTvImageView castTvImageView) {
        castTvImageView.com_tt_miniapp_cast_widget_CastTvImageView__onDetachedFromWindow$___twin___();
        ImageStopLossLanect.clearImage(castTvImageView);
    }

    public CastTvImageView(Context context) {
        super(context);
        setImageResource(R.drawable.__res_0x7f08471a);
        setScaleType(ImageView.ScaleType.CENTER_INSIDE);
    }

    public CastTvImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setImageResource(R.drawable.__res_0x7f08471a);
        setScaleType(ImageView.ScaleType.CENTER_INSIDE);
    }

    public static boolean com_tt_miniapp_cast_widget_CastTvImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(CastTvImageView castTvImageView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(castTvImageView.com_tt_miniapp_cast_widget_CastTvImageView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, castTvImageView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.cas.w.CastTvImageView", "com_tt_miniapp_cast_widget_CastTvImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public CastTvImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setImageResource(R.drawable.__res_0x7f08471a);
        setScaleType(ImageView.ScaleType.CENTER_INSIDE);
    }
}
