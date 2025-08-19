package com.bytedance.locallife.tempo2.view.span;

import X.C0L6X;
import X.C1871700yhJ;
import X.C1872170yi4;
import X.C1872490yia;
import X.InterfaceC1871460ygv;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.style.DynamicDrawableSpan;
import android.text.style.MetricAffectingSpan;
import com.bytedance.locallife.tempo2.widget.span.AbsoluteSizeSpanWithScale;
import com.bytedance.locallife.tempo2.widget.span.CustomTypefaceSpan;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class NetworkImageSpan extends DynamicDrawableSpan {
    public final Context a;
    public Integer b;
    public Integer c;
    public VerticalAlignEnum d;
    public float e;
    public float f;
    public float g;
    public float h;
    public Function2<? super Integer, ? super Integer, Unit> i;
    public Function1<? super Throwable, Unit> j;
    public final AtomicInteger k;
    public BitmapDrawable l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1871460ygv f8070m;
    public C1871700yhJ n;
    public String o;

    @Override // android.text.style.DynamicDrawableSpan
    public final Drawable getDrawable() {
        BitmapDrawable bitmapDrawable = this.l;
        if (bitmapDrawable == null) {
            return new ColorDrawable(0);
        }
        return bitmapDrawable;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033 A[PHI: r0
      0x0033: PHI (r0v1 java.lang.Integer) = (r0v0 java.lang.Integer), (r0v26 java.lang.Integer) binds: [B:3:0x0003, B:10:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Integer, java.lang.Integer> LIZJ() {
        /*
            r5 = this;
            java.lang.Integer r0 = r5.b
            r4 = 0
            if (r0 != 0) goto L33
            android.graphics.drawable.BitmapDrawable r2 = r5.l
            if (r2 == 0) goto L9b
            java.lang.Integer r0 = r5.c
            if (r0 == 0) goto L8d
            int r0 = r0.intValue()
            float r1 = (float) r0
        L12:
            int r0 = r2.getIntrinsicHeight()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            float r0 = X.C1870960yg7.LIZLLL(r0)
            float r1 = r1 / r0
            int r0 = r2.getIntrinsicWidth()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            float r0 = X.C1870960yg7.LIZLLL(r0)
            float r1 = r1 * r0
            int r0 = (int) r1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 == 0) goto L9b
        L33:
            int r3 = r0.intValue()
        L37:
            java.lang.Integer r0 = r5.c
            if (r0 == 0) goto L4d
            int r4 = r0.intValue()
        L3f:
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r2.<init>(r1, r0)
            return r2
        L4d:
            android.graphics.drawable.BitmapDrawable r2 = r5.l
            if (r2 == 0) goto L3f
            java.lang.Integer r0 = r5.b
            if (r0 == 0) goto L80
            int r0 = r0.intValue()
            float r1 = (float) r0
        L5a:
            int r0 = r2.getIntrinsicWidth()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            float r0 = X.C1870960yg7.LIZLLL(r0)
            float r1 = r1 / r0
            int r0 = r2.getIntrinsicHeight()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            float r0 = X.C1870960yg7.LIZLLL(r0)
            float r1 = r1 * r0
            int r0 = (int) r1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 == 0) goto L3f
            int r4 = r0.intValue()
            goto L3f
        L80:
            int r0 = r2.getIntrinsicWidth()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            float r1 = X.C1870960yg7.LIZLLL(r0)
            goto L5a
        L8d:
            int r0 = r2.getIntrinsicHeight()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            float r1 = X.C1870960yg7.LIZLLL(r0)
            goto L12
        L9b:
            r3 = 0
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.tempo2.view.span.NetworkImageSpan.LIZJ():kotlin.Pair");
    }

    public NetworkImageSpan(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.d = VerticalAlignEnum.BASELINE;
        this.k = new AtomicInteger(0);
    }

    public final Paint.FontMetricsInt LIZ(Paint paint) {
        TextPaint textPaint = new TextPaint(paint);
        C1871700yhJ c1871700yhJ = this.n;
        if (c1871700yhJ != null) {
            CustomTypefaceSpan customTypefaceSpan = c1871700yhJ.LJIIJJI;
            if (customTypefaceSpan != null) {
                customTypefaceSpan.LIZ(textPaint);
                customTypefaceSpan.LIZ(textPaint);
            }
            AbsoluteSizeSpanWithScale absoluteSizeSpanWithScale = c1871700yhJ.LJI;
            if (absoluteSizeSpanWithScale != null) {
                absoluteSizeSpanWithScale.updateDrawState(textPaint);
                absoluteSizeSpanWithScale.updateMeasureState(textPaint);
            }
            MetricAffectingSpan metricAffectingSpan = c1871700yhJ.LJIIIZ;
            if (metricAffectingSpan != null) {
                metricAffectingSpan.updateDrawState(textPaint);
                metricAffectingSpan.updateMeasureState(textPaint);
            }
        }
        Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
        Intrinsics.checkNotNullExpressionValue(fontMetricsInt, "TextPaint(paint).apply {…this\n    }.fontMetricsInt");
        return fontMetricsInt;
    }

    public final void LIZLLL(String str) {
        if (Intrinsics.areEqual(str, this.o)) {
            return;
        }
        this.k.incrementAndGet();
        if (str != null) {
            C1872490yia c1872490yia = new C1872490yia(this.k.get(), new WeakReference(this));
            C0L6X.LIZ(str, new NetworkImageSpan$uri$1$1(c1872490yia), new NetworkImageSpan$uri$1$2(c1872490yia));
        }
        this.o = str;
    }

    public static RectF LIZIZ(Paint paint, float f, int i, int i2, float f2) {
        float f3 = i - (paint.getFontMetricsInt().bottom / 2);
        return new RectF(f, f3 - i2, f2, f3);
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Pair<Integer, Integer> pairLIZJ = LIZJ();
        int iIntValue = pairLIZJ.getFirst().intValue();
        int iIntValue2 = pairLIZJ.getSecond().intValue();
        if (fontMetricsInt != null) {
            int i3 = (-iIntValue2) + (fontMetricsInt.bottom / 2);
            fontMetricsInt.top = i3;
            fontMetricsInt.bottom = 0;
            fontMetricsInt.ascent = i3;
            fontMetricsInt.descent = 0;
        }
        return iIntValue;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Bitmap bitmap;
        RectF rectF;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        BitmapDrawable bitmapDrawable = this.l;
        if (bitmapDrawable != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
            Pair<Integer, Integer> pairLIZJ = LIZJ();
            int iIntValue = pairLIZJ.getFirst().intValue();
            int iIntValue2 = pairLIZJ.getSecond().intValue();
            float f2 = iIntValue + f;
            int i6 = C1872170yi4.LIZ[this.d.ordinal()];
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        if (i6 == 4) {
                            rectF = LIZIZ(paint, f, i5, iIntValue2, f2);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        float f3 = i3 + ((i5 - i3) / 2.0f);
                        float f4 = iIntValue2 / 2.0f;
                        rectF = new RectF(f, f3 - f4, f2, f3 + f4);
                    }
                } else if (this.n == null) {
                    rectF = LIZIZ(paint, f, i5, iIntValue2, f2);
                } else {
                    float f5 = i4 + LIZ(paint).descent;
                    rectF = new RectF(f, f5 - iIntValue2, f2, f5);
                }
            } else if (this.n == null) {
                rectF = LIZIZ(paint, f, i5, iIntValue2, f2);
            } else {
                float f6 = i4 + LIZ(paint).ascent;
                rectF = new RectF(f, f6, f2, iIntValue2 + f6);
            }
            if (this.e <= 0.0f && this.f <= 0.0f && this.g <= 0.0f && this.h <= 0.0f) {
                canvas.drawBitmap(bitmap, (Rect) null, rectF, paint);
                return;
            }
            canvas.save();
            Path path = new Path();
            float f7 = rectF.left;
            float f8 = rectF.top;
            float f9 = rectF.right;
            float f10 = rectF.bottom;
            float f11 = this.e;
            float f12 = this.f;
            float f13 = this.g;
            float f14 = this.h;
            path.addRoundRect(f7, f8, f9, f10, new float[]{f11, f11, f12, f12, f13, f13, f14, f14}, Path.Direction.CW);
            canvas.clipPath(path);
            canvas.drawBitmap(bitmap, (Rect) null, rectF, paint);
            canvas.restore();
        }
    }
}
