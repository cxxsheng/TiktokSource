package com.tt.miniapp.video.plugin.feature.poster;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;

/* loaded from: classes12.dex */
public class PosterImageView extends ImageView {
    public ImageViewSizeChangedListener mListener;

    public interface ImageViewSizeChangedListener {
        void onSizeChanged(int i, int i2, int i3, int i4);
    }

    public void com_tt_miniapp_video_plugin_feature_poster_PosterImageView__onDetachedFromWindow$___twin___() {
        super.onDetachedFromWindow();
    }

    public boolean com_tt_miniapp_video_plugin_feature_poster_PosterImageView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        com_tt_miniapp_video_plugin_feature_poster_PosterImageView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(this);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_video_plugin_feature_poster_PosterImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void setSizeChangedListener(ImageViewSizeChangedListener imageViewSizeChangedListener) {
        this.mListener = imageViewSizeChangedListener;
    }

    public static void com_tt_miniapp_video_plugin_feature_poster_PosterImageView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(PosterImageView posterImageView) {
        posterImageView.com_tt_miniapp_video_plugin_feature_poster_PosterImageView__onDetachedFromWindow$___twin___();
        ImageStopLossLanect.clearImage(posterImageView);
    }

    public PosterImageView(Context context) {
        super(context);
    }

    public PosterImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static boolean com_tt_miniapp_video_plugin_feature_poster_PosterImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(PosterImageView posterImageView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(posterImageView.com_tt_miniapp_video_plugin_feature_poster_PosterImageView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, posterImageView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.vi.plu.fea.pos4.PosterImageView", "com_tt_miniapp_video_plugin_feature_poster_PosterImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public PosterImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public PosterImageView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ImageViewSizeChangedListener imageViewSizeChangedListener = this.mListener;
        if (imageViewSizeChangedListener != null) {
            imageViewSizeChangedListener.onSizeChanged(i, i2, i3, i4);
        }
    }
}
