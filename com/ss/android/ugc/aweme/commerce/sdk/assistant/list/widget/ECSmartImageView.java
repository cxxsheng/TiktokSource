package com.ss.android.ugc.aweme.commerce.sdk.assistant.list.widget;

import X.C047S;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes23.dex */
public class ECSmartImageView extends SmartImageView {
    public int a;
    public ImageInfo b;

    public final int getAdjustMode() {
        return this.a;
    }

    public final ImageInfo getImageInfo() {
        return this.b;
    }

    public final void setImageInfo(ImageInfo imageInfo) {
        this.b = imageInfo;
    }

    public ECSmartImageView(Context context) {
        super(context);
    }

    public final void setAdjustMode(int i) {
        this.a = i;
        requestLayout();
    }

    @Override // com.bytedance.lighten.loader.SmartImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ass1.lis.w.ECSmartImageView", "com_ss_android_ugc_aweme_commerce_sdk_assistant_list_widget_ECSmartImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ECSmartImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ImageInfo imageInfo = this.b;
        if (imageInfo != null && this.a != 0) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            int i3 = this.a;
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 1000) {
                        switch (i3) {
                            case 30:
                                measuredHeight = imageInfo.getHeight();
                                measuredWidth = imageInfo.getWidth();
                                break;
                            case 31:
                                measuredHeight = C047S.LIZ(Integer.valueOf(imageInfo.getHeight()));
                                measuredWidth = C047S.LIZ(Integer.valueOf(imageInfo.getWidth()));
                                break;
                            case 32:
                                float f = 2;
                                measuredHeight = C047S.LIZ(Float.valueOf(imageInfo.getHeight() / f));
                                measuredWidth = C047S.LIZ(Float.valueOf(imageInfo.getWidth() / f));
                                break;
                            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                                float f2 = 3;
                                measuredHeight = C047S.LIZ(Float.valueOf(imageInfo.getHeight() / f2));
                                measuredWidth = C047S.LIZ(Float.valueOf(imageInfo.getWidth() / f2));
                                break;
                        }
                    } else {
                        measuredHeight = measuredWidth;
                    }
                } else if (imageInfo.getWidth() != 0) {
                    measuredHeight = (int) ((imageInfo.getHeight() * (measuredWidth / imageInfo.getWidth())) + 0.5f);
                }
            } else if (imageInfo.getHeight() != 0) {
                measuredWidth = (int) ((imageInfo.getWidth() * (measuredHeight / imageInfo.getHeight())) + 0.5f);
            }
            setMeasuredDimension(measuredWidth, measuredHeight);
        }
    }

    public ECSmartImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
