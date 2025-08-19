package com.tt.miniapp.video.plugin.feature.watermark;

import X.C0XNL;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class UserWaterMarkView extends View {
    public static final Companion Companion = new Companion();
    public float deg;
    public float indent;
    public final float[] offset;
    public final Paint paint;
    public Matrix rotateMatrix;
    public String text;
    public float textWidth;

    public static final class Companion {
    }

    public boolean com_tt_miniapp_video_plugin_feature_watermark_UserWaterMarkView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_video_plugin_feature_watermark_UserWaterMarkView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    private final void update() {
        String str = this.text;
        if (str != null) {
            this.textWidth = this.paint.measureText(str);
        }
    }

    public final void setTextColor(int i) {
        this.paint.setColor(i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserWaterMarkView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (!Intrinsics.areEqual(text, this.text)) {
            this.text = text;
            update();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (TextUtils.isEmpty(this.text)) {
            return;
        }
        float fSin = (this.textWidth * ((float) Math.sin(Math.toRadians(this.deg)))) - this.paint.getFontMetrics().ascent;
        float[] fArr = {0.0f, fSin};
        canvas.save();
        canvas.rotate(-this.deg);
        float[] fArr2 = {0.0f, 0.0f};
        int i = 0;
        while (fArr[1] - fSin < getHeight()) {
            while (fArr[0] < getWidth()) {
                this.rotateMatrix.mapPoints(fArr2, fArr);
                String str = this.text;
                Intrinsics.checkNotNull(str);
                canvas.drawText(str, fArr2[0], fArr2[1], this.paint);
                fArr[0] = fArr[0] + this.offset[0];
            }
            i++;
            fArr[1] = fArr[1] + this.offset[1];
            fArr[0] = ((i % 2) * UIUtils.dip2Px(getContext(), this.indent)) + 0.0f;
        }
        canvas.restore();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserWaterMarkView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_tt_miniapp_video_plugin_feature_watermark_UserWaterMarkView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(UserWaterMarkView userWaterMarkView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(userWaterMarkView.com_tt_miniapp_video_plugin_feature_watermark_UserWaterMarkView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, userWaterMarkView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.vi.plu.fea.wat.UserWaterMarkView", "com_tt_miniapp_video_plugin_feature_watermark_UserWaterMarkView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserWaterMarkView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.paint = paint;
        this.deg = 20.0f;
        this.rotateMatrix = new Matrix();
        float[] fArr = {0.0f, 0.0f};
        this.offset = fArr;
        this.indent = 90.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.textSize, R.attr.textColor, R.attr.text, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f44, com.ss.android.ugc.aweme.R.attr.__res_0x7f040f49});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…leable.UserWaterMarkView)");
        this.text = typedArrayObtainStyledAttributes.getString(2);
        paint.setTextSize(typedArrayObtainStyledAttributes.getDimension(0, UIUtils.sp2Px(context, 16.0f)));
        fArr[0] = UIUtils.dip2Px(context, typedArrayObtainStyledAttributes.getFloat(3, 180.0f));
        fArr[1] = UIUtils.dip2Px(context, typedArrayObtainStyledAttributes.getFloat(4, 118.0f));
        paint.setColor(typedArrayObtainStyledAttributes.getColor(1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33FFFFFF")));
        paint.setAntiAlias(true);
        Matrix matrix = new Matrix();
        matrix.setRotate(this.deg);
        this.rotateMatrix = matrix;
        typedArrayObtainStyledAttributes.recycle();
        update();
    }
}
