package com.ss.android.ugc.aweme.im.sdk.widget;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.text.NumberFormat;

/* loaded from: classes45.dex */
public class CircleProgressTextView extends CircleProgressView {
    public float j;
    public String k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public Paint f10875m;
    public NumberFormat n;

    @Override // com.ss.android.ugc.aweme.im.sdk.widget.CircleProgressView
    public final void LIZIZ() {
        super.LIZIZ();
        setTextSize(this.j);
        setTextColor(this.l);
    }

    public void setText(String str) {
        this.k = str;
    }

    public void setTextSize(float f) {
        this.j = f;
        this.f10875m.setTextSize(f);
    }

    public void setTextColor(int i) {
        this.l = i;
        if (this.f10875m == null) {
            this.f10875m = new Paint(1);
        }
        this.f10875m.setColor(this.l);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.widget.CircleProgressView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = canvas.getWidth();
        canvas.drawText(this.k, (int) ((width - this.f10875m.measureText(this.k)) / 2.0f), (int) ((canvas.getHeight() / 2.0f) - ((this.f10875m.descent() + this.f10875m.ascent()) / 2.0f)), this.f10875m);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.widget.CircleProgressView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.w.CircleProgressTextView", "com_ss_android_ugc_aweme_im_sdk_widget_CircleProgressTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.widget.CircleProgressView
    public void setProgress(double d) {
        if (d > 1.0d) {
            d = 1.0d;
        }
        double dMax = Math.max(d, 0.0d);
        if (this.n == null) {
            NumberFormat percentInstance = NumberFormat.getPercentInstance();
            this.n = percentInstance;
            percentInstance.setMinimumFractionDigits(0);
        }
        setMProgress((float) dMax);
        setText(this.n.format(dMax));
        postInvalidate();
    }

    public CircleProgressTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.j = 20.0f;
        this.k = "";
        this.l = -16776961;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.widget.CircleProgressView
    public final void LIZ(Context context, AttributeSet attributeSet) {
        super.LIZ(context, attributeSet);
        this.f10875m = new Paint(1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040651, R.attr.__res_0x7f040a3e, R.attr.__res_0x7f040a41, R.attr.__res_0x7f040a45, R.attr.__res_0x7f040d81, R.attr.__res_0x7f040da4});
        this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 15);
        this.l = typedArrayObtainStyledAttributes.getColor(4, -16776961);
        typedArrayObtainStyledAttributes.recycle();
    }
}
