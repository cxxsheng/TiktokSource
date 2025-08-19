package com.ss.android.ugc.aweme.commercialize.uikit.view;

import X.C0XNL;
import X.C1692760u2h;
import X.InterfaceC834600Whr;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.MarqueeDrawWasteOptV1;
import defpackage.v2;

/* loaded from: classes14.dex */
public class AdMarqueeView extends View implements InterfaceC834600Whr {
    public TextPaint a;
    public final Paint.FontMetrics b;
    public String c;
    public int d;
    public final long e;
    public boolean f;
    public float g;
    public float h;
    public int i;
    public long j;
    public boolean k;
    public int l;

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.i == 0) {
            LIZIZ();
        }
    }

    public final void LIZ() {
        int i = this.i;
        if (i == 0) {
            return;
        }
        if (i == 1) {
            this.i = 0;
            invalidate();
        } else if (i == 2) {
            this.g = 0.0f;
            this.j = 0L;
            this.i = 0;
            invalidate();
        }
    }

    public final void LIZIZ() {
        if (this.i == 2) {
            return;
        }
        this.i = 2;
        this.g = 0.0f;
        this.j = 0L;
        invalidate();
    }

    public void setMaxWidth(int i) {
        this.l = i;
    }

    public void setSpeed(int i) {
        this.d = i;
    }

    public void setTextColor(int i) {
        TextPaint textPaint = this.a;
        if (textPaint != null) {
            textPaint.setColor(i);
        }
    }

    public void setText(int i) {
        setText(getResources().getString(i));
    }

    public void setTextShadow(int i) {
        TextPaint textPaint = this.a;
        if (textPaint != null) {
            textPaint.setShadowLayer(1.0f, 1.0f, 1.0f, i);
        }
    }

    public void setTextSize(int i) {
        TextPaint textPaint = this.a;
        if (textPaint != null) {
            textPaint.setTextSize(i);
            this.a.getFontMetrics(this.b);
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.uik.v.AdMarqueeView", "com_ss_android_ugc_aweme_commercialize_uikit_view_AdMarqueeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setText(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("    ");
        String strRelease = StringBuilderCache.release(sb);
        this.c = strRelease;
        this.h = this.a.measureText(strRelease);
        while (this.f && this.h < this.l) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.c);
            sb2.append(this.c);
            String strRelease2 = StringBuilderCache.release(sb2);
            this.c = strRelease2;
            this.h = this.a.measureText(strRelease2);
        }
        this.g = 0.0f;
        this.j = 0L;
        requestLayout();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        long jLIZJ;
        int i2;
        int i3;
        super.onDraw(canvas);
        if (!TextUtils.isEmpty(this.c)) {
            float f = 0.0f;
            if (this.h != 0.0f) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (this.j > 0 && this.h > getWidth()) {
                    float f2 = ((jUptimeMillis - this.j) * this.d) / 1000.0f;
                    float f3 = this.g;
                    if (this.k) {
                        i3 = 1;
                    } else {
                        i3 = -1;
                    }
                    this.g = (f3 + (f2 * i3)) % this.h;
                }
                if (this.i == 0) {
                    this.j = jUptimeMillis;
                }
                this.a.getFontMetrics(this.b);
                while (true) {
                    float measuredWidth = getMeasuredWidth();
                    float f4 = this.g;
                    boolean z = this.k;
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
                    f += this.h;
                }
                if (this.i == 0) {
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

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size;
        super.onMeasure(i, i2);
        this.a.getFontMetrics(this.b);
        boolean z = false;
        if (!TextUtils.isEmpty(this.c)) {
            size = (int) this.a.measureText(this.c);
        } else {
            size = 0;
        }
        if (ViewCompat.getLayoutDirection(this) == 1) {
            z = true;
        }
        this.k = z;
        Paint.FontMetrics fontMetrics = this.b;
        int i3 = (int) (fontMetrics.bottom - fontMetrics.top);
        if (View.MeasureSpec.getSize(i) <= size) {
            size = View.MeasureSpec.getSize(i);
        }
        setMeasuredDimension(size, i3);
    }

    public AdMarqueeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.b = new Paint.FontMetrics();
        this.d = 25;
        this.e = 16L;
        this.f = true;
        this.l = 0;
        TextPaint textPaint = new TextPaint();
        this.a = textPaint;
        textPaint.setAntiAlias(true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04014d, R.attr.__res_0x7f0408f4, R.attr.__res_0x7f040c78, R.attr.__res_0x7f040ec3, R.attr.__res_0x7f040ec4, R.attr.__res_0x7f040ec5});
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, this.d);
        this.f = typedArrayObtainStyledAttributes.getBoolean(0, true);
        int color = typedArrayObtainStyledAttributes.getColor(3, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 28);
        int color2 = typedArrayObtainStyledAttributes.getColor(4, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, getWidth());
        typedArrayObtainStyledAttributes.recycle();
        this.a.setTextSize(dimensionPixelSize);
        this.a.setShadowLayer(1.0f, 1.0f, 1.0f, color2);
        this.a.setColor(color);
        synchronized (C1692760u2h.LIZ()) {
        }
        this.i = 2;
        this.l = dimensionPixelOffset;
    }
}
