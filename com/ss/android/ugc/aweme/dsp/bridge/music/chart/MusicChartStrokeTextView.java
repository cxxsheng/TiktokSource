package com.ss.android.ugc.aweme.dsp.bridge.music.chart;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MusicChartStrokeTextView extends TextView {
    public static final int e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CCE11B4D");
    public static final int f = -1;
    public final int a;
    public volatile float b;
    public final int c;
    public boolean d;

    @Override // android.view.View
    public final void invalidate() {
        if (this.d) {
            return;
        }
        super.invalidate();
    }

    public final void setStrokeWidth(float f2) {
        this.b = f2;
        invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.d = true;
        if (this.b > 0.0f) {
            setTextColor(this.a);
            TextPaint paint = getPaint();
            paint.getColor();
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(this.b);
            super.onDraw(canvas);
        }
        setTextColor(this.c);
        TextPaint paint2 = getPaint();
        paint2.setStyle(Paint.Style.FILL);
        paint2.setStrokeWidth(0.0f);
        super.onDraw(canvas);
        this.d = false;
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ds.br.mu.cha63.MusicChartStrokeTextView", "com_ss_android_ugc_aweme_dsp_bridge_music_chart_MusicChartStrokeTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicChartStrokeTextView(Context context, AttributeSet attributeSet) {
        int attributeIntValue;
        int attributeIntValue2;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        if (attributeSet != null) {
            attributeIntValue = attributeSet.getAttributeIntValue("app", "textStrokeColor", e);
        } else {
            attributeIntValue = e;
        }
        this.a = attributeIntValue;
        this.b = attributeSet != null ? attributeSet.getAttributeFloatValue("app", "textStrokeWidth", 0.0f) : 0.0f;
        if (attributeSet != null) {
            attributeIntValue2 = attributeSet.getAttributeIntValue("android", "textColor", f);
        } else {
            attributeIntValue2 = f;
        }
        this.c = attributeIntValue2;
    }
}
