package com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.spans;

import X.C1CSY;
import X.C850710XIs;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import android.widget.TextView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class MarkBackgroundSpan extends MetricAffectingSpan implements C1CSY {
    public final Float a;
    public final Typeface b;
    public final Boolean c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(547));

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        Float f = this.a;
        if (f != null) {
            f.floatValue();
            if (textPaint != null) {
                textPaint.setTextSize(this.a.floatValue());
            }
        }
        Typeface typeface = this.b;
        if (typeface != null && textPaint != null) {
            textPaint.setTypeface(typeface);
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Float f = this.a;
        if (f != null) {
            f.floatValue();
            p0.setTextSize(this.a.floatValue());
        }
        Typeface typeface = this.b;
        if (typeface != null) {
            p0.setTypeface(typeface);
        }
    }

    public MarkBackgroundSpan(Float f, Typeface typeface, Boolean bool) {
        this.a = f;
        this.b = typeface;
        this.c = bool;
    }

    @Override // X.C1CSW
    public final void LIZ(TextView textView, Canvas canvas, float f, float f2, int i, Layout layout) {
        LinearGradient linearGradient;
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(layout, "layout");
        float paddingTop = textView.getPaddingTop() + layout.getLineBaseline(i) + C850710XIs.LIZIZ(9);
        RectF rectF = new RectF(f, paddingTop - C850710XIs.LIZIZ(11), f2, paddingTop);
        Paint paint = (Paint) this.d.getValue();
        if (Intrinsics.areEqual(this.c, Boolean.TRUE)) {
            linearGradient = new LinearGradient(f, rectF.top, f, rectF.bottom, 856856568, 856856568, Shader.TileMode.CLAMP);
        } else {
            linearGradient = new LinearGradient(f, rectF.top, f, rectF.bottom, 0, 858172406, Shader.TileMode.CLAMP);
        }
        paint.setShader(linearGradient);
        canvas.drawRoundRect(rectF, C850710XIs.LIZIZ(2), C850710XIs.LIZIZ(2), (Paint) this.d.getValue());
    }
}
