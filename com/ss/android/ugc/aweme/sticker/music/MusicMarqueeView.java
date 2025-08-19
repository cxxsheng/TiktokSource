package com.ss.android.ugc.aweme.sticker.music;

import X.C0XNL;
import Y.AUListenerS205S0100000_20;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class MusicMarqueeView extends View {
    public final TextPaint a;
    public final Paint.FontMetrics b;
    public String c;
    public final int d;
    public final long e;
    public final float f;
    public final float g;
    public float h;
    public float i;
    public float j;
    public int k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f12787m;
    public long n;
    public final ValueAnimator o;
    public final int p;
    public final int q;

    public final float getCurTextLength() {
        return this.j;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.k == 0) {
            LIZLLL();
        }
    }

    public final void LIZ() {
        int i = this.k;
        int i2 = this.p;
        if (i == i2) {
            return;
        }
        this.k = i2;
        this.o.pause();
        this.f12787m = SystemClock.uptimeMillis();
    }

    public final void LIZLLL() {
        int i = this.k;
        int i2 = this.q;
        if (i == i2) {
            return;
        }
        this.k = i2;
        this.h = 0.0f;
        this.l = 0L;
        this.n = 0L;
        invalidate();
        this.o.removeAllUpdateListeners();
        this.o.end();
    }

    public final void LIZIZ() {
        if (this.k == this.p && getMeasuredWidth() != 0 && getMeasuredWidth() <= this.j) {
            this.k = 0;
            this.o.resume();
        }
    }

    public final void LIZJ() {
        if (this.k != 0 && getMeasuredWidth() != 0 && getMeasuredWidth() <= this.j) {
            if (this.k == this.p && this.f12787m > 0) {
                this.n = SystemClock.uptimeMillis() - this.f12787m;
            }
            if (this.k == this.q) {
                this.h = 0.0f;
                this.l = 0L;
                this.n = 0L;
            }
            this.o.removeAllUpdateListeners();
            this.o.addUpdateListener(new AUListenerS205S0100000_20(this, 102));
            this.k = 0;
            this.o.setDuration(1000L);
            this.o.setRepeatMode(1);
            this.o.setRepeatCount(-1);
            this.o.start();
        }
    }

    public final void setTextColor(int i) {
        this.a.setColor(i);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.mu.MusicMarqueeView", "com_ss_android_ugc_aweme_sticker_music_MusicMarqueeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setText(String str) {
        if (str == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("    ");
        this.c = StringBuilderCache.release(sb);
        this.j = this.a.measureText(str);
        this.i = this.a.measureText(this.c);
        this.h = 0.0f;
        this.l = 0L;
        this.n = 0L;
        requestLayout();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!TextUtils.isEmpty(this.c)) {
            float f = 0.0f;
            if (this.i != 0.0f) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (this.l > 0) {
                    this.h = (this.h - ((((jUptimeMillis - r5) - this.n) * this.d) / 1000.0f)) % this.i;
                }
                if (this.k == 0) {
                    this.l = jUptimeMillis;
                    this.n = 0L;
                }
                this.a.getFontMetrics(this.b);
                if (this.k != 0) {
                    String str = this.c;
                    Intrinsics.checkNotNull(str);
                    canvas.drawText(str, this.h + 0.0f, -this.b.top, this.a);
                } else {
                    while (f < getMeasuredWidth() - this.h) {
                        String str2 = this.c;
                        Intrinsics.checkNotNull(str2);
                        canvas.drawText(str2, this.h + f, -this.b.top, this.a);
                        f += this.i;
                    }
                }
                if (this.k == 0) {
                    postInvalidateDelayed(this.e);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0020 A[PHI: r1
      0x0020: PHI (r1v4 float) = (r1v3 float), (r1v5 float) binds: [B:3:0x0018, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r5, int r6) {
        /*
            r4 = this;
            super.onMeasure(r5, r6)
            android.text.TextPaint r1 = r4.a
            android.graphics.Paint$FontMetrics r0 = r4.b
            r1.getFontMetrics(r0)
            android.graphics.Paint$FontMetrics r0 = r4.b
            float r1 = r0.bottom
            float r0 = r0.top
            float r1 = r1 - r0
            int r3 = (int) r1
            float r2 = r4.j
            float r1 = r4.f
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 < 0) goto L20
            float r1 = r4.g
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 <= 0) goto L21
        L20:
            r2 = r1
        L21:
            int r0 = (int) r2
            r4.setMeasuredDimension(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.music.MusicMarqueeView.onMeasure(int, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicMarqueeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        TextPaint textPaint = new TextPaint();
        this.a = textPaint;
        this.b = new Paint.FontMetrics();
        this.d = 50;
        this.e = 16L;
        this.o = ObjectAnimator.ofFloat(0.0f, 360.0f);
        this.p = 1;
        this.q = 2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0408f4, R.attr.__res_0x7f040916, R.attr.__res_0x7f040ec5});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 14);
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.g = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 210);
        typedArrayObtainStyledAttributes.recycle();
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(dimensionPixelSize);
        textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        textPaint.setTypeface(Typeface.defaultFromStyle(1));
        this.k = 2;
    }
}
