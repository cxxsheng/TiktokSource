package com.bytedance.ies.ugc.aweme.evil.view.span;

import X.C1872480yiZ;
import X.C1873190yji;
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
import android.text.style.DynamicDrawableSpan;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class NetworkImageSpan extends DynamicDrawableSpan {
    public Integer a;
    public Integer b;
    public float c;
    public float d;
    public float e;
    public float f;
    public BitmapDrawable g;
    public TextView h;
    public final Context i;

    @Override // android.text.style.DynamicDrawableSpan
    public final Drawable getDrawable() {
        BitmapDrawable bitmapDrawable = this.g;
        if (bitmapDrawable == null) {
            return new ColorDrawable(0);
        }
        return bitmapDrawable;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006a A[PHI: r0
      0x006a: PHI (r0v2 java.lang.Integer) = (r0v1 java.lang.Integer), (r0v14 java.lang.Integer) binds: [B:14:0x003a, B:21:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Integer, java.lang.Integer> LIZ() {
        /*
            r5 = this;
            java.lang.Integer r1 = r5.a
            r0 = 0
            if (r1 != 0) goto L31
            android.graphics.drawable.BitmapDrawable r2 = r5.g
            if (r2 == 0) goto L99
            java.lang.Integer r0 = r5.b
            if (r0 == 0) goto L8b
            int r0 = r0.intValue()
            float r1 = (float) r0
        L12:
            int r0 = r2.getIntrinsicHeight()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            float r0 = X.C1868950ycs.LIZJ(r0)
            float r1 = r1 / r0
            int r0 = r2.getIntrinsicWidth()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            float r0 = X.C1868950ycs.LIZJ(r0)
            float r1 = r1 * r0
            int r0 = (int) r1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L31:
            r4 = 0
            if (r1 == 0) goto L89
            int r3 = r1.intValue()
        L38:
            java.lang.Integer r0 = r5.b
            if (r0 != 0) goto L6a
            android.graphics.drawable.BitmapDrawable r2 = r5.g
            if (r2 == 0) goto L6e
            java.lang.Integer r0 = r5.a
            if (r0 == 0) goto L7c
            int r0 = r0.intValue()
            float r1 = (float) r0
        L49:
            int r0 = r2.getIntrinsicWidth()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            float r0 = X.C1868950ycs.LIZJ(r0)
            float r1 = r1 / r0
            int r0 = r2.getIntrinsicHeight()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            float r0 = X.C1868950ycs.LIZJ(r0)
            float r1 = r1 * r0
            int r0 = (int) r1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 == 0) goto L6e
        L6a:
            int r4 = r0.intValue()
        L6e:
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r2.<init>(r1, r0)
            return r2
        L7c:
            int r0 = r2.getIntrinsicWidth()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            float r1 = X.C1868950ycs.LIZJ(r0)
            goto L49
        L89:
            r3 = 0
            goto L38
        L8b:
            int r0 = r2.getIntrinsicHeight()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            float r1 = X.C1868950ycs.LIZJ(r0)
            goto L12
        L99:
            r1 = r0
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.evil.view.span.NetworkImageSpan.LIZ():kotlin.Pair");
    }

    public NetworkImageSpan(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = context;
    }

    public final void LIZIZ(String str) {
        if (str != null) {
            C1873190yji.LIZ(str, new NetworkImageSpan$uri$1$1(new C1872480yiZ(new WeakReference(this))));
        }
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Pair<Integer, Integer> pairLIZ = LIZ();
        int iIntValue = pairLIZ.getFirst().intValue();
        int iIntValue2 = pairLIZ.getSecond().intValue();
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
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        BitmapDrawable bitmapDrawable = this.g;
        if (bitmapDrawable != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
            Pair<Integer, Integer> pairLIZ = LIZ();
            int iIntValue = pairLIZ.getFirst().intValue();
            float f2 = i5 - (paint.getFontMetricsInt().bottom / 2);
            RectF rectF = new RectF(f, f2 - pairLIZ.getSecond().intValue(), iIntValue + f, f2);
            float f3 = 0;
            if (this.c <= f3 && this.d <= f3 && this.e <= f3 && this.f <= f3) {
                canvas.drawBitmap(bitmap, (Rect) null, rectF, paint);
                return;
            }
            canvas.save();
            Path path = new Path();
            float f4 = rectF.left;
            float f5 = rectF.top;
            float f6 = rectF.right;
            float f7 = rectF.bottom;
            float f8 = this.c;
            float f9 = this.d;
            float f10 = this.e;
            float f11 = this.f;
            path.addRoundRect(f4, f5, f6, f7, new float[]{f8, f8, f9, f9, f10, f10, f11, f11}, Path.Direction.CW);
            canvas.clipPath(path);
            canvas.drawBitmap(bitmap, (Rect) null, rectF, paint);
            canvas.restore();
        }
    }
}
