package com.bytedance.bdp.serviceapi.defaults.ui.model;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;

/* loaded from: classes12.dex */
public class OvalImageView extends AppCompatImageView {
    public Path mPath;
    public RectF mRectF;
    public float[] rids;

    public void com_bytedance_bdp_serviceapi_defaults_ui_model_OvalImageView__onDetachedFromWindow$___twin___() {
        super.onDetachedFromWindow();
    }

    public boolean com_bytedance_bdp_serviceapi_defaults_ui_model_OvalImageView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        com_bytedance_bdp_serviceapi_defaults_ui_model_OvalImageView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(this);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_bdp_serviceapi_defaults_ui_model_OvalImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public static void com_bytedance_bdp_serviceapi_defaults_ui_model_OvalImageView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(OvalImageView ovalImageView) {
        ovalImageView.com_bytedance_bdp_serviceapi_defaults_ui_model_OvalImageView__onDetachedFromWindow$___twin___();
        ImageStopLossLanect.clearImage(ovalImageView);
    }

    public OvalImageView(Context context) {
        super(context);
        this.rids = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        this.mPath = new Path();
        this.mRectF = new RectF();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        this.mPath.reset();
        this.mRectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.mPath.addRoundRect(this.mRectF, this.rids, Path.Direction.CW);
        canvas.clipPath(this.mPath);
        super.onDraw(canvas);
    }

    private void initAttrs(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0401b6, R.attr.__res_0x7f0401b7, R.attr.__res_0x7f0401b8, R.attr.__res_0x7f0401b9, R.attr.__res_0x7f0401d1, R.attr.__res_0x7f0401d2, R.attr.__res_0x7f0401d3, R.attr.__res_0x7f0401d4}, 0, 0);
        try {
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == 2) {
                    this.rids[0] = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, 0);
                } else if (index == 3) {
                    this.rids[1] = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, 0);
                } else if (index == 6) {
                    this.rids[2] = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, 0);
                } else if (index == 7) {
                    this.rids[3] = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, 0);
                } else if (index == 0) {
                    this.rids[4] = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, 0);
                } else if (index == 1) {
                    this.rids[5] = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, 0);
                } else if (index == 4) {
                    this.rids[6] = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, 0);
                } else if (index == 5) {
                    this.rids[7] = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, 0);
                }
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static boolean com_bytedance_bdp_serviceapi_defaults_ui_model_OvalImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(OvalImageView ovalImageView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(ovalImageView.com_bytedance_bdp_serviceapi_defaults_ui_model_OvalImageView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, ovalImageView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ser2.def.ui.mo.OvalImageView", "com_bytedance_bdp_serviceapi_defaults_ui_model_OvalImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public OvalImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.rids = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        this.mPath = new Path();
        this.mRectF = new RectF();
        initAttrs(attributeSet);
    }

    public OvalImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.rids = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        this.mPath = new Path();
        this.mRectF = new RectF();
        initAttrs(attributeSet);
    }
}
