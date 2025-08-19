package com.bytedance.live.vs;

import X.C0XNL;
import X.C818160VwR;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Looper;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes12.dex */
public class LiveStrokeTextView extends LiveGradientTextView {
    public final LiveGradientTextView c;
    public final LiveGradientTextView d;
    public final LiveGradientTextView e;
    public int f;
    public int g;

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        this.d.draw(canvas);
        this.e.draw(canvas);
        this.c.draw(canvas);
        super.onDraw(canvas);
    }

    @Override // com.bytedance.live.vs.LiveGradientTextView
    public void setGradientText(CharSequence charSequence) {
        this.d.setText(charSequence);
        this.e.setText(charSequence);
        this.c.setText(charSequence);
        super.setGradientText(charSequence);
    }

    @Override // com.bytedance.live.vs.LiveGradientTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.l.vs.LiveStrokeTextView", "com_bytedance_live_vs_LiveStrokeTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (Looper.getMainLooper() != Looper.myLooper() && (this instanceof ViewGroup)) {
            synchronized (C818160VwR.g) {
                super.setLayoutParams(layoutParams);
            }
        } else {
            super.setLayoutParams(layoutParams);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, layoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, layoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, layoutParams);
    }

    public LiveStrokeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        CharSequence text = this.c.getText();
        if (text == null || !text.equals(getText()) || this.d.getText() == null || !this.d.getText().equals(getText())) {
            CharSequence text2 = getText();
            this.c.setText(text2);
            this.d.setText(text2);
            this.e.setText(text2);
            postInvalidate();
        }
        this.d.measure((this.g * 2) + i, i2);
        this.c.measure(i, i2);
    }

    public LiveStrokeTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        LiveGradientTextView liveGradientTextView = new LiveGradientTextView(context, attributeSet, 0);
        this.c = liveGradientTextView;
        liveGradientTextView.setGradient(false);
        LiveGradientTextView liveGradientTextView2 = new LiveGradientTextView(context, attributeSet, 0);
        this.d = liveGradientTextView2;
        liveGradientTextView2.setGradient(false);
        LiveGradientTextView liveGradientTextView3 = new LiveGradientTextView(context, attributeSet, 0);
        this.e = liveGradientTextView3;
        liveGradientTextView3.setGradient(false);
        TextPaint paint = liveGradientTextView.getPaint();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04087f, R.attr.__res_0x7f040880, R.attr.__res_0x7f040881, R.attr.__res_0x7f040882, R.attr.__res_0x7f040883, R.attr.__res_0x7f040884});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 0);
        this.g = dimensionPixelSize;
        float f = dimensionPixelSize;
        paint.setStrokeWidth(f);
        paint.setStyle(Paint.Style.STROKE);
        int color = typedArrayObtainStyledAttributes.getColor(4, ViewCompat.MEASURED_STATE_MASK);
        liveGradientTextView.setTextColor(color);
        liveGradientTextView.setGravity(getGravity());
        typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
        int color2 = typedArrayObtainStyledAttributes.getColor(0, ViewCompat.MEASURED_STATE_MASK);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f = dimensionPixelSize2;
        liveGradientTextView2.setPadding(0, dimensionPixelSize2, 0, 0);
        liveGradientTextView2.setTextColor(color2);
        liveGradientTextView2.setGravity(getGravity());
        liveGradientTextView3.setPadding(0, this.f, 0, 0);
        TextPaint paint2 = liveGradientTextView3.getPaint();
        paint2.setStrokeWidth(f);
        paint2.setStyle(Paint.Style.STROKE);
        liveGradientTextView3.setTextColor(color);
        liveGradientTextView3.setGravity(getGravity());
    }

    @Override // com.bytedance.live.vs.LiveGradientTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.d.layout(i, this.f + i2, i3, i4);
        this.e.layout(i, this.f + i2, i3, i4);
        this.c.layout(i, i2, i3, i4);
    }
}
