package com.tt.miniapp.debug.console;

import X.C0XNL;
import X.C818160VwR;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Looper;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes12.dex */
public class StrokedTextView extends AppCompatTextView {
    public TextView backGroundText;

    public boolean com_tt_miniapp_debug_console_StrokedTextView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_debug_console_StrokedTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void init() {
        TextPaint paint = this.backGroundText.getPaint();
        paint.setStrokeWidth(4.0f);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.backGroundText.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        this.backGroundText.setTextSize(0, getTextSize());
        this.backGroundText.setMaxLines(getMaxLines());
        this.backGroundText.setGravity(getGravity());
        this.backGroundText.setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    public StrokedTextView(Context context) {
        this(context, null);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        init();
        this.backGroundText.draw(canvas);
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.backGroundText, layoutParams);
        INVOKESPECIAL_com_tt_miniapp_debug_console_StrokedTextView_com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
    }

    public StrokedTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static void INVOKESPECIAL_com_tt_miniapp_debug_console_StrokedTextView_com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(AppCompatTextView appCompatTextView, ViewGroup.LayoutParams layoutParams) {
        if (Looper.getMainLooper() != Looper.myLooper() && (appCompatTextView instanceof ViewGroup)) {
            synchronized (C818160VwR.g) {
                super.setLayoutParams(layoutParams);
            }
            return;
        }
        super.setLayoutParams(layoutParams);
    }

    public static boolean com_tt_miniapp_debug_console_StrokedTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(StrokedTextView strokedTextView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(strokedTextView.com_tt_miniapp_debug_console_StrokedTextView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, strokedTextView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.deb.con72.StrokedTextView", "com_tt_miniapp_debug_console_StrokedTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        CharSequence text = this.backGroundText.getText();
        if (text == null || !text.equals(getText())) {
            this.backGroundText.setText(getText());
            postInvalidate();
        }
        this.backGroundText.measure(i, i2);
        super.onMeasure(i, i2);
    }

    public StrokedTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.backGroundText = new TextView(context, attributeSet, i);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.backGroundText.layout(i, i2, i3, i4);
        super.onLayout(z, i, i2, i3, i4);
    }
}
