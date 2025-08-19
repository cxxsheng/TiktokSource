package com.bytedance.locallife.biz.utils;

import X.C096P;
import X.C0XAM;
import X.C857190XdC;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.LineHeightSpan;
import android.text.style.MaskFilterSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.ReplacementSpan;
import android.text.style.ScaleXSpan;
import android.text.style.TypefaceSpan;
import android.widget.TextView;
import com.bytedance.dux.text.DuxTextView;
import java.io.Serializable;

/* loaded from: classes14.dex */
public final class SpanUtils {
    public final TextView LIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public boolean LJIIJ;
    public float LJIIJJI;
    public float LJIIL;
    public int LJIILIIL;
    public float LJIILJJIL;
    public float LJIILL;
    public int LJIILLIIL;
    public int LJIIZILJ;
    public boolean LJIJI;
    public final SerializableSpannableStringBuilder LJIJ = new SerializableSpannableStringBuilder(null);
    public CharSequence LIZIZ = "";
    public int LJIJJ = -1;

    public static class SerializableSpannableStringBuilder extends SpannableStringBuilder implements Serializable {
        public static final long serialVersionUID = 4909567650765875771L;

        public SerializableSpannableStringBuilder() {
        }

        public /* synthetic */ SerializableSpannableStringBuilder(C857190XdC c857190XdC) {
            this();
        }
    }

    static {
        System.getProperty("line.separator");
    }

    public final void LIZJ() {
        LIZIZ();
        TextView textView = this.LIZ;
        if (textView != null) {
            textView.setText(this.LJIJ);
        }
        this.LJIJI = true;
    }

    public final void LIZLLL() {
        this.LIZJ = 33;
        this.LIZLLL = -16777217;
        this.LJ = -16777217;
        this.LJFF = -1;
        this.LJI = -16777217;
        this.LJII = -1;
        this.LJIIIIZZ = -16777217;
        this.LJIIIZ = -1;
        this.LJIIJJI = -1.0f;
        this.LJIIL = -1.0f;
        this.LJIILIIL = -1;
        this.LJIILJJIL = -1.0f;
        this.LJIILL = -1.0f;
        this.LJIILLIIL = -1;
        this.LJIIZILJ = -1;
    }

    public final void LIZIZ() {
        if (this.LJIJI) {
            return;
        }
        int i = this.LJIJJ;
        if (i == 0) {
            LJ();
        } else if (i == 1) {
            int length = this.LJIJ.length();
            this.LIZIZ = "<img>";
            LJ();
            int length2 = this.LJIJ.length();
            if (this.LJIILLIIL != -1) {
                this.LJIJ.setSpan(new C096P(this.LJIILLIIL, 0), length, length2, this.LIZJ);
            }
        } else if (i == 2) {
            int length3 = this.LJIJ.length();
            this.LIZIZ = "< >";
            LJ();
            int length4 = this.LJIJ.length();
            SerializableSpannableStringBuilder serializableSpannableStringBuilder = this.LJIJ;
            final int i2 = this.LJIIZILJ;
            serializableSpannableStringBuilder.setSpan(new ReplacementSpan(i2) { // from class: X.096N
                public final int a;
                public final Paint b;

                {
                    Paint paint = new Paint();
                    this.b = paint;
                    this.a = i2;
                    paint.setColor(0);
                    paint.setStyle(Paint.Style.FILL);
                }

                @Override // android.text.style.ReplacementSpan
                public final int getSize(Paint paint, CharSequence charSequence, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
                    return this.a;
                }

                @Override // android.text.style.ReplacementSpan
                public final void draw(Canvas canvas, CharSequence charSequence, int i3, int i4, float f, int i5, int i6, int i7, Paint paint) {
                    canvas.drawRect(f, i5, f + this.a, i7, this.b);
                }
            }, length3, length4, this.LIZJ);
        }
        LIZLLL();
    }

    public final void LJ() {
        if (this.LIZIZ.length() == 0) {
            return;
        }
        int length = this.LJIJ.length();
        if (length == 0 && this.LJFF != -1) {
            this.LJIJ.append((CharSequence) Character.toString((char) 2)).append((CharSequence) "\n").setSpan(new AbsoluteSizeSpan(0), 0, 2, 33);
            length = 2;
        }
        this.LJIJ.append(this.LIZIZ);
        int length2 = this.LJIJ.length();
        if (this.LJIILIIL != -1) {
            this.LJIJ.setSpan(new ReplacementSpan() { // from class: X.0Wnv
                @Override // android.text.style.ReplacementSpan
                public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
                    return (int) paint.measureText(charSequence.subSequence(i, i2).toString());
                }

                @Override // android.text.style.ReplacementSpan
                public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
                    CharSequence charSequenceSubSequence = charSequence.subSequence(i, i2);
                    Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
                    canvas.drawText(charSequenceSubSequence.toString(), f, i4 - (((((fontMetricsInt.descent + i4) + i4) + fontMetricsInt.ascent) / 2) - ((i5 + i3) / 2)), paint);
                }
            }, length, length2, this.LIZJ);
        }
        if (this.LIZLLL != -16777217) {
            this.LJIJ.setSpan(new ForegroundColorSpan(this.LIZLLL), length, length2, this.LIZJ);
        }
        if (this.LJ != -16777217) {
            this.LJIJ.setSpan(new BackgroundColorSpan(this.LJ), length, length2, this.LIZJ);
        }
        if (this.LJII != -1) {
            this.LJIJ.setSpan(new LeadingMarginSpan.Standard(this.LJII, 0), length, length2, this.LIZJ);
        }
        final int i = this.LJI;
        if (i != -16777217) {
            this.LJIJ.setSpan(new LeadingMarginSpan(i) { // from class: X.0WqQ
                public final int a;

                @Override // android.text.style.LeadingMarginSpan
                public final int getLeadingMargin(boolean z) {
                    return 0;
                }

                {
                    this.a = i;
                }

                @Override // android.text.style.LeadingMarginSpan
                public final void drawLeadingMargin(Canvas canvas, Paint paint, int i2, int i3, int i4, int i5, int i6, CharSequence charSequence, int i7, int i8, boolean z, Layout layout) {
                    Paint.Style style = paint.getStyle();
                    int color = paint.getColor();
                    paint.setStyle(Paint.Style.FILL);
                    paint.setColor(this.a);
                    canvas.drawRect(i2, i4, i2 + (0 * i3), i6, paint);
                    paint.setStyle(style);
                    paint.setColor(color);
                }
            }, length, length2, this.LIZJ);
        }
        final int i2 = this.LJIIIIZZ;
        if (i2 != -16777217) {
            this.LJIJ.setSpan(new LeadingMarginSpan(i2) { // from class: X.0WqO
                public final int a;
                public Path b;

                @Override // android.text.style.LeadingMarginSpan
                public final int getLeadingMargin(boolean z) {
                    return 0;
                }

                {
                    this.a = i2;
                }

                @Override // android.text.style.LeadingMarginSpan
                public final void drawLeadingMargin(Canvas canvas, Paint paint, int i3, int i4, int i5, int i6, int i7, CharSequence charSequence, int i8, int i9, boolean z, Layout layout) {
                    if (((Spanned) charSequence).getSpanStart(this) == i8) {
                        Paint.Style style = paint.getStyle();
                        int color = paint.getColor();
                        paint.setColor(this.a);
                        paint.setStyle(Paint.Style.FILL);
                        if (canvas.isHardwareAccelerated()) {
                            if (this.b == null) {
                                Path path = new Path();
                                this.b = path;
                                path.addCircle(0.0f, 0.0f, 0, Path.Direction.CW);
                            }
                            canvas.save();
                            canvas.translate(i3 + 0, (i5 + i7) / 2.0f);
                            canvas.drawPath(this.b, paint);
                            canvas.restore();
                        } else {
                            canvas.drawCircle(i3 + 0, (i5 + i7) / 2.0f, 0, paint);
                        }
                        paint.setColor(color);
                        paint.setStyle(style);
                    }
                }
            }, length, length2, this.LIZJ);
        }
        if (this.LJIIIZ != -1) {
            this.LJIJ.setSpan(new AbsoluteSizeSpan(this.LJIIIZ, this.LJIIJ), length, length2, this.LIZJ);
        }
        if (this.LJIIJJI != -1.0f) {
            this.LJIJ.setSpan(new RelativeSizeSpan(this.LJIIJJI), length, length2, this.LIZJ);
        }
        if (this.LJIIL != -1.0f) {
            this.LJIJ.setSpan(new ScaleXSpan(this.LJIIL), length, length2, this.LIZJ);
        }
        final int i3 = this.LJFF;
        if (i3 != -1) {
            this.LJIJ.setSpan(new LineHeightSpan(i3) { // from class: X.0XdA
                public static Paint.FontMetricsInt b;
                public final int a;

                {
                    this.a = i3;
                }

                @Override // android.text.style.LineHeightSpan
                public final void chooseHeight(CharSequence charSequence, int i4, int i5, int i6, int i7, Paint.FontMetricsInt fontMetricsInt) {
                    Paint.FontMetricsInt fontMetricsInt2 = b;
                    if (fontMetricsInt2 == null) {
                        Paint.FontMetricsInt fontMetricsInt3 = new Paint.FontMetricsInt();
                        b = fontMetricsInt3;
                        fontMetricsInt3.top = fontMetricsInt.top;
                        fontMetricsInt3.ascent = fontMetricsInt.ascent;
                        fontMetricsInt3.descent = fontMetricsInt.descent;
                        fontMetricsInt3.bottom = fontMetricsInt.bottom;
                        fontMetricsInt3.leading = fontMetricsInt.leading;
                    } else {
                        fontMetricsInt.top = fontMetricsInt2.top;
                        fontMetricsInt.ascent = fontMetricsInt2.ascent;
                        fontMetricsInt.descent = fontMetricsInt2.descent;
                        fontMetricsInt.bottom = fontMetricsInt2.bottom;
                        fontMetricsInt.leading = fontMetricsInt2.leading;
                    }
                    int i8 = this.a;
                    int i9 = fontMetricsInt.descent + i7;
                    int i10 = fontMetricsInt.ascent;
                    int i11 = i8 - ((i9 - i10) - i6);
                    if (i11 > 0) {
                        fontMetricsInt.ascent = i10 - i11;
                    }
                    int i12 = i7 + fontMetricsInt.bottom;
                    int i13 = fontMetricsInt.top;
                    int i14 = i8 - ((i12 - i13) - i6);
                    if (i14 > 0) {
                        fontMetricsInt.top = i13 - i14;
                    }
                    if (i5 == ((Spanned) charSequence).getSpanEnd(this)) {
                        b = null;
                    }
                }
            }, length, length2, this.LIZJ);
        }
        if (this.LJIILJJIL != -1.0f) {
            this.LJIJ.setSpan(new MaskFilterSpan(new BlurMaskFilter(this.LJIILJJIL, null)), length, length2, this.LIZJ);
        }
        if (this.LJIILL != -1.0f) {
            this.LJIJ.setSpan(new C0XAM(this.LJIILL), length, length2, this.LIZJ);
        }
    }

    /* loaded from: classes53.dex */
    public static class CustomTypefaceSpan extends TypefaceSpan {
        public CustomTypefaceSpan() {
            throw null;
        }

        @Override // android.text.style.TypefaceSpan, android.text.style.CharacterStyle
        public final void updateDrawState(TextPaint textPaint) {
            LIZ(textPaint, null);
        }

        @Override // android.text.style.TypefaceSpan, android.text.style.MetricAffectingSpan
        public final void updateMeasureState(TextPaint textPaint) {
            LIZ(textPaint, null);
        }

        public static void LIZ(Paint paint, Typeface typeface) {
            int style;
            Typeface typeface2 = paint.getTypeface();
            if (typeface2 == null) {
                style = 0;
            } else {
                style = typeface2.getStyle();
            }
            int i = style & (~typeface.getStyle());
            if ((i & 1) != 0) {
                paint.setFakeBoldText(true);
            }
            if ((i & 2) != 0) {
                paint.setTextSkewX(-0.25f);
            }
            paint.getShader();
            paint.setTypeface(typeface);
        }
    }

    public final void LIZ(CharSequence charSequence) {
        LIZIZ();
        this.LJIJJ = 0;
        this.LIZIZ = charSequence;
    }

    public SpanUtils(DuxTextView duxTextView) {
        LIZLLL();
        this.LIZ = duxTextView;
    }
}
