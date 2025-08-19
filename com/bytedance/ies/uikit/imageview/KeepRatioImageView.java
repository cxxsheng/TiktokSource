package com.bytedance.ies.uikit.imageview;

import X.C0XNL;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;

/* loaded from: classes12.dex */
public class KeepRatioImageView extends ImageView {
    public void com_bytedance_ies_uikit_imageview_KeepRatioImageView__onDetachedFromWindow$___twin___() {
        super.onDetachedFromWindow();
    }

    public boolean com_bytedance_ies_uikit_imageview_KeepRatioImageView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        com_bytedance_ies_uikit_imageview_KeepRatioImageView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(this);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_imageview_KeepRatioImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public KeepRatioImageView(Context context) {
        super(context);
    }

    public static void com_bytedance_ies_uikit_imageview_KeepRatioImageView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(KeepRatioImageView keepRatioImageView) {
        keepRatioImageView.com_bytedance_ies_uikit_imageview_KeepRatioImageView__onDetachedFromWindow$___twin___();
        ImageStopLossLanect.clearImage(keepRatioImageView);
    }

    public KeepRatioImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static boolean com_bytedance_ies_uikit_imageview_KeepRatioImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(KeepRatioImageView keepRatioImageView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(keepRatioImageView.com_bytedance_ies_uikit_imageview_KeepRatioImageView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, keepRatioImageView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.imageview.KeepRatioImageView", "com_bytedance_ies_uikit_imageview_KeepRatioImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        try {
            Drawable drawable = getDrawable();
            if (drawable == null) {
                setMeasuredDimension(0, 0);
                return;
            }
            int size = View.MeasureSpec.getSize(i);
            int size2 = View.MeasureSpec.getSize(i2);
            if (size2 == 0) {
                if (size == 0) {
                    setMeasuredDimension(size, size2);
                    return;
                } else {
                    setMeasuredDimension(size, (drawable.getIntrinsicHeight() * size) / drawable.getIntrinsicWidth());
                    return;
                }
            }
            if (size == 0) {
                setMeasuredDimension((drawable.getIntrinsicWidth() * size2) / drawable.getIntrinsicHeight(), size2);
            } else {
                setMeasuredDimension(size, size2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.uik.imageview.KeepRatioImageView", "omea", "java/lang/Exception", ProfileManager.VERSION);
            super.onMeasure(i, i2);
        }
    }

    public KeepRatioImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
