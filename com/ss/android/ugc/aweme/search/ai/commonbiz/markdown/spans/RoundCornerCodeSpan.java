package com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.spans;

import X.C1CSY;
import X.C850710XIs;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import android.widget.TextView;
import io.noties.markwon.core.MarkwonTheme;
import io.noties.markwon.utils.ColorUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class RoundCornerCodeSpan extends MetricAffectingSpan implements C1CSY {
    public final MarkwonTheme a;
    public final Lazy b;

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint p) {
        Intrinsics.checkNotNullParameter(p, "p");
        this.a.LIZIZ(p);
    }

    public RoundCornerCodeSpan(MarkwonTheme theme) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        this.a = theme;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(119));
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint ds) {
        Intrinsics.checkNotNullParameter(ds, "ds");
        this.a.LIZIZ(ds);
        Paint paint = (Paint) this.b.getValue();
        int iApplyAlpha = this.a.LJIILJJIL;
        if (iApplyAlpha == 0) {
            iApplyAlpha = ColorUtils.applyAlpha(ds.getColor(), 25);
        }
        paint.setColor(iApplyAlpha);
    }

    @Override // X.C1CSW
    public final void LIZ(TextView textView, Canvas canvas, float f, float f2, int i, Layout layout) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(layout, "layout");
        canvas.drawRoundRect(new RectF(f, textView.getPaddingTop() + layout.getLineTop(i) + C850710XIs.LIZIZ(6), f2, textView.getPaddingTop() + layout.getLineBaseline(i) + C850710XIs.LIZIZ(4)), C850710XIs.LIZIZ(6), C850710XIs.LIZIZ(6), (Paint) this.b.getValue());
    }
}
