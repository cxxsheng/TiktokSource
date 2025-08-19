package com.ss.android.ugc.aweme.panel;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.MarqueeDrawWasteOptV1;
import com.ss.android.ugc.aweme.feed.widget.MarqueeView;
import defpackage.v2;

/* loaded from: classes14.dex */
public class MarqueeView2 extends MarqueeView {
    public Paint getPaint() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.MarqueeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pa.MarqueeView2", "com_ss_android_ugc_aweme_panel_MarqueeView2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.MarqueeView
    public void setText(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("    ");
        String strRelease = StringBuilderCache.release(sb);
        this.c = strRelease;
        this.g = this.a.measureText(strRelease);
        this.f = 0.0f;
        this.i = 0L;
        this.k = 0L;
        requestLayout();
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.MarqueeView, android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        long jLIZJ;
        int i3;
        if (!TextUtils.isEmpty(this.c)) {
            float f = 0.0f;
            if (this.g != 0.0f) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                int i4 = 1;
                if (this.i > 0) {
                    float f2 = (((jUptimeMillis - r0) - this.k) * this.d) / 1000.0f;
                    float f3 = this.f;
                    if (this.l) {
                        i3 = 1;
                    } else {
                        i3 = -1;
                    }
                    this.f = (f3 + (f2 * i3)) % this.g;
                }
                if (this.h == 0) {
                    this.i = jUptimeMillis;
                    this.k = 0L;
                }
                this.a.getFontMetrics(this.b);
                if (this.h == 0) {
                    while (true) {
                        float measuredWidth = getMeasuredWidth();
                        float f4 = this.f;
                        boolean z = this.l;
                        if (z) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        if (f >= measuredWidth + (i * f4)) {
                            break;
                        }
                        String str = this.c;
                        if (z) {
                            i2 = -1;
                        } else {
                            i2 = 1;
                        }
                        canvas.drawText(str, f4 + (i2 * f), -this.b.top, this.a);
                        f += this.g;
                    }
                } else {
                    String str2 = this.c;
                    float f5 = this.f;
                    if (this.l) {
                        i4 = -1;
                    }
                    canvas.drawText(str2, f5 + (i4 * 0.0f), -this.b.top, this.a);
                }
                if (this.h == 0) {
                    if (MarqueeDrawWasteOptV1.LIZIZ()) {
                        jLIZJ = MarqueeDrawWasteOptV1.LIZJ();
                    } else {
                        jLIZJ = this.e;
                    }
                    postInvalidateDelayed(jLIZJ);
                }
            }
        }
    }

    public MarqueeView2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.MarqueeView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (View.MeasureSpec.getMode(i2) != Integer.MIN_VALUE && View.MeasureSpec.getMode(i2) != 0) {
            super.onMeasure(i, i2);
            return;
        }
        this.a.getFontMetrics(this.b);
        Paint.FontMetrics fontMetrics = this.b;
        setMeasuredDimension(View.MeasureSpec.getSize(i), (int) (fontMetrics.bottom - fontMetrics.top));
    }
}
