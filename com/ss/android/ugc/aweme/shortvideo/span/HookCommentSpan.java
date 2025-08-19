package com.ss.android.ugc.aweme.shortvideo.span;

import X.C763390TqI;
import X.InterfaceC838320Wnr;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import android.view.KeyEvent;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.text.TextSpanOpt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes46.dex */
public final class HookCommentSpan extends ReplacementSpan {
    public final Context a;
    public final View b;
    public final C763390TqI c;
    public int d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public String f12546m;
    public Bitmap n;

    public HookCommentSpan(Context mContext, View mView, C763390TqI mStyleConfig) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mView, "mView");
        Intrinsics.checkNotNullParameter(mStyleConfig, "mStyleConfig");
        this.a = mContext;
        this.b = mView;
        this.c = mStyleConfig;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 210));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 217));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 211));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 212));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 213));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 214));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 215));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 216));
        this.f12546m = "";
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence text, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        String string;
        String string2;
        String strRelease;
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(text, "text");
        int i3 = i + 1;
        if (i3 >= i2) {
            return 0;
        }
        paint.setTextSize(((Number) this.h.getValue()).floatValue());
        this.d = (int) (paint.measureText(text, i3, i2) + ((Number) this.e.getValue()).floatValue());
        if (TextSpanOpt.LIZ()) {
            CharSequence charSequenceSubSequence = text.toString().subSequence(i3, i2);
            Intrinsics.checkNotNull(charSequenceSubSequence, "null cannot be cast to non-null type kotlin.String");
            string = (String) charSequenceSubSequence;
        } else {
            string = text.subSequence(i3, i2).toString();
        }
        this.f12546m = string;
        KeyEvent.Callback callback = this.b;
        if ((callback instanceof InterfaceC838320Wnr) && this.d >= ((InterfaceC838320Wnr) callback).getHookAtMaxWidth()) {
            int hookAtMaxWidth = ((InterfaceC838320Wnr) this.b).getHookAtMaxWidth();
            float fFloatValue = ((Number) this.e.getValue()).floatValue();
            if (TextSpanOpt.LIZ()) {
                CharSequence charSequenceSubSequence2 = text.toString().subSequence(i3, i2);
                Intrinsics.checkNotNull(charSequenceSubSequence2, "null cannot be cast to non-null type kotlin.String");
                string2 = (String) charSequenceSubSequence2;
            } else {
                string2 = text.subSequence(i3, i2).toString();
            }
            int iMeasureText = (int) (paint.measureText(string2) + fFloatValue);
            if (hookAtMaxWidth != 0 && iMeasureText > hookAtMaxWidth) {
                while (true) {
                    strRelease = "…";
                    if (string2.length() == 1) {
                        break;
                    }
                    string2 = StringsKt__StringsKt.removeRange((CharSequence) string2, string2.length() - 1, string2.length()).toString();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(string2);
                    sb.append("…");
                    if (((int) (paint.measureText(StringBuilderCache.release(sb)) + fFloatValue)) <= hookAtMaxWidth && !Character.isHighSurrogate(string2.charAt(string2.length() - 1))) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(string2);
                        sb2.append("…");
                        strRelease = StringBuilderCache.release(sb2);
                        break;
                    }
                }
            } else {
                strRelease = "";
            }
            this.f12546m = strRelease;
            this.d = (int) (paint.measureText(strRelease) + ((Number) this.e.getValue()).floatValue());
        }
        return this.d;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence text, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(paint, "paint");
        if (i + 1 >= i2) {
            return;
        }
        if (this.d + f > this.b.getWidth()) {
            canvas.drawText("…", f, i4, paint);
            return;
        }
        if (text.length() > i && text.charAt(i) == 8230) {
            canvas.drawText("…", f, i4, paint);
            return;
        }
        paint.setAntiAlias(true);
        paint.setTextSize(((Number) this.g.getValue()).floatValue());
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f2 = fontMetrics.top;
        float f3 = fontMetrics.bottom;
        paint.setColor(((Number) this.l.getValue()).intValue());
        float fFloatValue = ((f3 - f2) - ((Number) this.j.getValue()).floatValue()) / 2.0f;
        Bitmap bitmap = this.n;
        if (bitmap != null) {
            Intrinsics.checkNotNull(bitmap);
            canvas.drawBitmap(bitmap, ((Number) this.k.getValue()).floatValue() + f, i4 + f2 + fFloatValue, paint);
        }
        paint.setTextSize(((Number) this.h.getValue()).floatValue());
        canvas.drawText(this.f12546m, f + ((Number) this.i.getValue()).floatValue(), i4 - ((Number) this.f.getValue()).floatValue(), paint);
    }
}
