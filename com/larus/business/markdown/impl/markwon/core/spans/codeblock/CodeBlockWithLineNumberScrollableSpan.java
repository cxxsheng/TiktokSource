package com.larus.business.markdown.impl.markwon.core.spans.codeblock;

import X.C2297351EpO;
import X.C2297361EpP;
import X.C2297371EpQ;
import X.C2297571Epk;
import X.C962980b3d;
import Y.AComparatorS791S0100000_4;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.LeadingMarginSpan;
import android.text.style.ReplacementSpan;
import android.text.style.UpdateAppearance;
import android.text.style.UpdateLayout;
import com.larus.business.markdown.api.model.ICodeBlockWithLineNumberScrollableSpan;
import com.larus.business.markdown.impl.common.utils.MarkdownDimensExtKt;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import io.noties.markwon.core.MarkwonTheme;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS427S0000000_14;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes46.dex */
public final class CodeBlockWithLineNumberScrollableSpan extends ReplacementSpan implements LeadingMarginSpan, SpanWatcher, ICodeBlockWithLineNumberScrollableSpan {
    public final MarkwonTheme a;
    public final C2297371EpQ b;
    public final int c;
    public boolean d;
    public final GradientDrawable e;
    public final TextPaint f;
    public final TextPaint g;
    public final int h;
    public final TreeMap<Point, Layout> i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final int f8216m;

    @Override // com.larus.business.markdown.api.model.ICodeBlockWithLineNumberScrollableSpan
    public final int getLineNumberTotalWidth() {
        return this.f8216m;
    }

    public final int LIZ() {
        return ((Number) this.k.getValue()).intValue();
    }

    public final boolean LIZIZ() {
        return ((Boolean) this.l.getValue()).booleanValue();
    }

    public final int LIZJ() {
        return ((Number) this.j.getValue()).intValue();
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z) {
        return ((Number) MarkdownDimensExtKt.LIZLLL.getValue()).intValue();
    }

    @Override // android.text.style.ReplacementSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint ds) {
        Intrinsics.checkNotNullParameter(ds, "ds");
        this.a.LIZ(ds);
    }

    @Override // android.text.style.ReplacementSpan, android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint p) {
        Intrinsics.checkNotNullParameter(p, "p");
        this.a.LIZ(p);
    }

    public final Layout LIZLLL(int i, int i2, CharSequence charSequence) {
        C2297351EpO c2297351EpO;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence, i, i2);
        spannableStringBuilder.removeSpan(this);
        CharSequence charSequenceRemoveSuffix = StringsKt__StringsKt.removeSuffix(spannableStringBuilder, "\n");
        if (LIZIZ() && (c2297351EpO = this.b.LJII) != null && c2297351EpO.LIZIZ != null) {
            return LJ(UserPublishActiveness.INVALID_VALUE, 1, charSequenceRemoveSuffix);
        }
        return LJ(LIZ(), UserPublishActiveness.INVALID_VALUE, charSequenceRemoveSuffix);
    }

    public final Layout LJ(int i, int i2, CharSequence charSequence) {
        StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), this.f, i).setIncludePad(false).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(0.0f, 1.0f).setMaxLines(i2).build();
        Intrinsics.checkNotNullExpressionValue(staticLayoutBuild, "{\n            StaticLayo…       .build()\n        }");
        return staticLayoutBuild;
    }

    public CodeBlockWithLineNumberScrollableSpan(MarkwonTheme theme, C2297371EpQ info, int i) {
        C2297361EpP c2297361EpP;
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(info, "info");
        this.a = theme;
        this.b = info;
        this.c = i;
        GradientDrawable gradientDrawable = new GradientDrawable();
        C2297351EpO c2297351EpO = info.LJII;
        if (c2297351EpO != null) {
            c2297361EpP = c2297351EpO.LIZJ;
        } else {
            c2297361EpP = null;
        }
        if (c2297361EpP != null) {
            gradientDrawable.setColor(c2297361EpP.LIZLLL);
            gradientDrawable.setBounds(0, 0, c2297361EpP.LIZ, c2297361EpP.LIZIZ);
            gradientDrawable.setCornerRadius(c2297361EpP.LIZIZ * 0.5f);
        }
        this.e = gradientDrawable;
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(Typeface.MONOSPACE);
        Lazy lazy = MarkdownDimensExtKt.LJIIJJI;
        textPaint.setTextSize(((Number) lazy.getValue()).intValue());
        C2297351EpO c2297351EpO2 = info.LJII;
        if (c2297351EpO2 != null) {
            textPaint.setColor(c2297351EpO2.LIZLLL);
        }
        this.f = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        C962980b3d c962980b3d = info.LJIIIIZZ;
        if (c962980b3d != null) {
            textPaint2.setTextSize(((Number) lazy.getValue()).intValue());
            textPaint2.setColor(c962980b3d.LIZJ);
            textPaint2.setTypeface(Typeface.MONOSPACE);
            textPaint2.setTextAlign(Paint.Align.RIGHT);
        }
        this.g = textPaint2;
        C962980b3d c962980b3d2 = info.LJIIIIZZ;
        this.h = (int) textPaint2.measureText(String.valueOf(c962980b3d2 != null ? Integer.valueOf(c962980b3d2.LIZIZ) : null));
        this.i = new TreeMap<>(new AComparatorS791S0100000_4(AFLambdaS427S0000000_14.get$arr$(10), 2));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 118));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 116));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 117));
        this.f8216m = LIZJ() - getLeadingMargin(false);
    }

    @Override // android.text.SpanWatcher
    public final void onSpanAdded(Spannable spannable, Object obj, int i, int i2) {
        if ((obj instanceof UpdateAppearance) && !(obj instanceof UpdateLayout)) {
            this.d = true;
        }
    }

    @Override // android.text.SpanWatcher
    public final void onSpanRemoved(Spannable spannable, Object obj, int i, int i2) {
        if ((obj instanceof UpdateAppearance) && !(obj instanceof UpdateLayout)) {
            this.d = true;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        C2297571Epk c2297571Epk;
        boolean z;
        Intrinsics.checkNotNullParameter(paint, "paint");
        if (charSequence == null) {
            return 0;
        }
        Layout layoutLIZLLL = LIZLLL(i, i2, charSequence);
        this.i.put(new Point(i, i2), layoutLIZLLL);
        C2297351EpO c2297351EpO = this.b.LJII;
        C2297361EpP c2297361EpP = null;
        if (c2297351EpO != null) {
            c2297571Epk = c2297351EpO.LIZIZ;
        } else {
            c2297571Epk = null;
        }
        float f = 0.0f;
        if (c2297571Epk != null && LIZIZ()) {
            c2297571Epk.LIZIZ = Math.max(0.0f, Math.max(c2297571Epk.LIZIZ, layoutLIZLLL.getLineWidth(0) - LIZ()));
        }
        if (fontMetricsInt != null) {
            Integer num = this.b.LIZIZ;
            if (num != null && i2 == num.intValue()) {
                z = true;
            } else {
                z = false;
            }
            C2297351EpO c2297351EpO2 = this.b.LJII;
            if (c2297351EpO2 != null) {
                c2297361EpP = c2297351EpO2.LIZJ;
            }
            if (z && c2297361EpP != null && LIZIZ()) {
                f = c2297361EpP.LIZIZ + c2297361EpP.LIZJ;
            }
            int i3 = -layoutLIZLLL.getHeight();
            fontMetricsInt.ascent = i3;
            if (z) {
                fontMetricsInt.ascent = i3 - MathKt__MathJVMKt.roundToInt(f);
            }
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = fontMetricsInt.ascent;
            fontMetricsInt.bottom = 0;
            this.d = false;
        }
        if (c2297571Epk != null && LIZIZ()) {
            return Math.min(LIZ(), MathKt__MathJVMKt.roundToInt(layoutLIZLLL.getLineWidth(0)));
        }
        return LIZ();
    }

    @Override // android.text.SpanWatcher
    public final void onSpanChanged(Spannable spannable, Object obj, int i, int i2, int i3, int i4) {
        if ((obj instanceof UpdateAppearance) && !(obj instanceof UpdateLayout)) {
            this.d = true;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Layout layoutLIZLLL;
        Object next;
        float fLIZJ;
        C2297571Epk c2297571Epk;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        if (charSequence == null) {
            return;
        }
        if (this.d) {
            layoutLIZLLL = LIZLLL(i, i2, charSequence);
            this.i.put(new Point(i, i2), layoutLIZLLL);
        } else {
            layoutLIZLLL = this.i.get(new Point(i, i2));
            if (layoutLIZLLL == null) {
                Set<Map.Entry<Point, Layout>> setEntrySet = this.i.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "layouts.entries");
                Iterator<T> it = setEntrySet.iterator();
                while (true) {
                    layoutLIZLLL = null;
                    if (it.hasNext()) {
                        next = it.next();
                        Map.Entry entry = (Map.Entry) next;
                        if (((Point) entry.getKey()).x == i && ((Point) entry.getKey()).y >= i2) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Map.Entry entry2 = (Map.Entry) next;
                if (entry2 != null) {
                    layoutLIZLLL = (Layout) entry2.getValue();
                }
            }
        }
        int iSave = canvas.save();
        try {
            if (LIZIZ()) {
                canvas.clipRect((int) (f + this.h), i3, this.c, i5);
            }
            C2297351EpO c2297351EpO = this.b.LJII;
            if (c2297351EpO != null && (c2297571Epk = c2297351EpO.LIZIZ) != null) {
                fLIZJ = c2297571Epk.LIZ + LIZJ();
            } else {
                fLIZJ = LIZJ();
            }
            canvas.translate(fLIZJ, i3);
            if (layoutLIZLLL != null) {
                layoutLIZLLL.draw(canvas);
            }
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas c, Paint p, int i, int i2, int i3, int i4, int i5, CharSequence text, int i6, int i7, boolean z, Layout layout) {
        C2297351EpO c2297351EpO;
        Map<Integer, Integer> map;
        Integer num;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(layout, "layout");
        C962980b3d c962980b3d = this.b.LJIIIIZZ;
        if (c962980b3d != null && (map = c962980b3d.LIZ) != null && (num = map.get(Integer.valueOf(i6))) != null) {
            c.drawText(num.toString(), i + this.h + getLeadingMargin(false), i3 + (this.g.descent() - this.g.ascent()), this.g);
        }
        Integer num2 = this.b.LIZIZ;
        if (num2 != null && i7 == num2.intValue() && (c2297351EpO = this.b.LJII) != null) {
            C2297571Epk c2297571Epk = c2297351EpO.LIZIZ;
            C2297361EpP c2297361EpP = c2297351EpO.LIZJ;
            if (c2297571Epk != null && LIZIZ() && c2297361EpP != null) {
                int iSave = c.save();
                try {
                    c.translate((((-c2297571Epk.LIZ) / c2297571Epk.LIZIZ) * (LIZ() - c2297361EpP.LIZ)) + LIZJ(), (i5 - c2297361EpP.LIZIZ) - c2297361EpP.LIZJ);
                    this.e.draw(c);
                } finally {
                    c.restoreToCount(iSave);
                }
            }
        }
    }
}
