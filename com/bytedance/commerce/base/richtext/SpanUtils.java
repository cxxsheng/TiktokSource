package com.bytedance.commerce.base.richtext;

import X.C0XAO;
import X.C840890Ws0;
import X.C857180XdB;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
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
import java.io.Serializable;

/* loaded from: classes14.dex */
public final class SpanUtils {
    public final TextView LIZ;
    public CharSequence LIZIZ;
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
    public Bitmap LJIILLIIL;
    public Drawable LJIIZILJ;
    public int LJIJ;
    public int LJIJI;
    public int LJIJJ;
    public int LJIJJLI;
    public final SerializableSpannableStringBuilder LJIL;
    public boolean LJJ;
    public int LJJI;

    public static class SerializableSpannableStringBuilder extends SpannableStringBuilder implements Serializable {
        public static final long serialVersionUID = 4909567650765875771L;

        public SerializableSpannableStringBuilder() {
        }

        public /* synthetic */ SerializableSpannableStringBuilder(C857180XdB c857180XdB) {
            this();
        }
    }

    static {
        System.getProperty("line.separator");
    }

    public SpanUtils() {
        this.LJIL = new SerializableSpannableStringBuilder(null);
        this.LIZIZ = "";
        this.LJJI = -1;
        LIZIZ();
    }

    public SpannableStringBuilder create() {
        LIZ();
        TextView textView = this.LIZ;
        if (textView != null) {
            textView.setText(this.LJIL);
        }
        this.LJJ = true;
        return this.LJIL;
    }

    public final void LIZIZ() {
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
        this.LJIILLIIL = null;
        this.LJIIZILJ = null;
        this.LJIJ = -1;
        this.LJIJJ = -1;
    }

    public final void LIZ() {
        if (this.LJJ) {
            return;
        }
        int i = this.LJJI;
        if (i == 0) {
            LIZJ();
        } else if (i == 1) {
            int length = this.LJIL.length();
            this.LIZIZ = "<img>";
            LIZJ();
            int length2 = this.LJIL.length();
            if (this.LJIILLIIL != null) {
                this.LJIL.setSpan(new C840890Ws0(this.LJIILLIIL, this.LJIJI), length, length2, this.LIZJ);
            } else if (this.LJIIZILJ != null) {
                this.LJIL.setSpan(new C840890Ws0(this.LJIIZILJ, this.LJIJI), length, length2, this.LIZJ);
            } else if (this.LJIJ != -1) {
                this.LJIL.setSpan(new C840890Ws0(this.LJIJ, this.LJIJI), length, length2, this.LIZJ);
            }
        } else if (i == 2) {
            int length3 = this.LJIL.length();
            this.LIZIZ = "< >";
            LIZJ();
            int length4 = this.LJIL.length();
            SerializableSpannableStringBuilder serializableSpannableStringBuilder = this.LJIL;
            final int i2 = this.LJIJJ;
            final int i3 = this.LJIJJLI;
            serializableSpannableStringBuilder.setSpan(new ReplacementSpan(i2, i3) { // from class: X.095O
                public final int a;
                public final Paint b;

                {
                    Paint paint = new Paint();
                    this.b = paint;
                    this.a = i2;
                    paint.setColor(i3);
                    paint.setStyle(Paint.Style.FILL);
                }

                @Override // android.text.style.ReplacementSpan
                public final int getSize(Paint paint, CharSequence charSequence, int i4, int i5, Paint.FontMetricsInt fontMetricsInt) {
                    return this.a;
                }

                @Override // android.text.style.ReplacementSpan
                public final void draw(Canvas canvas, CharSequence charSequence, int i4, int i5, float f, int i6, int i7, int i8, Paint paint) {
                    canvas.drawRect(f, i6, f + this.a, i8, this.b);
                }
            }, length3, length4, this.LIZJ);
        }
        LIZIZ();
    }

    public final void LIZJ() {
        if (this.LIZIZ.length() == 0) {
            return;
        }
        int length = this.LJIL.length();
        if (length == 0 && this.LJFF != -1) {
            this.LJIL.append((CharSequence) Character.toString((char) 2)).append((CharSequence) "\n").setSpan(new AbsoluteSizeSpan(0), 0, 2, 33);
            length = 2;
        }
        this.LJIL.append(this.LIZIZ);
        int length2 = this.LJIL.length();
        if (this.LJIILIIL != -1) {
            this.LJIL.setSpan(new ReplacementSpan() { // from class: X.0Wnu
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
            this.LJIL.setSpan(new ForegroundColorSpan(this.LIZLLL), length, length2, this.LIZJ);
        }
        if (this.LJ != -16777217) {
            this.LJIL.setSpan(new BackgroundColorSpan(this.LJ), length, length2, this.LIZJ);
        }
        if (this.LJII != -1) {
            this.LJIL.setSpan(new LeadingMarginSpan.Standard(this.LJII, 0), length, length2, this.LIZJ);
        }
        final int i = this.LJI;
        if (i != -16777217) {
            this.LJIL.setSpan(new LeadingMarginSpan(i) { // from class: X.0WqR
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
            this.LJIL.setSpan(new LeadingMarginSpan(i2) { // from class: X.0WqP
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
            this.LJIL.setSpan(new AbsoluteSizeSpan(this.LJIIIZ, this.LJIIJ), length, length2, this.LIZJ);
        }
        if (this.LJIIJJI != -1.0f) {
            this.LJIL.setSpan(new RelativeSizeSpan(this.LJIIJJI), length, length2, this.LIZJ);
        }
        if (this.LJIIL != -1.0f) {
            this.LJIL.setSpan(new ScaleXSpan(this.LJIIL), length, length2, this.LIZJ);
        }
        final int i3 = this.LJFF;
        if (i3 != -1) {
            this.LJIL.setSpan(new LineHeightSpan(i3) { // from class: X.0Xd9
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
            this.LJIL.setSpan(new MaskFilterSpan(new BlurMaskFilter(this.LJIILJJIL, null)), length, length2, this.LIZJ);
        }
        if (this.LJIILL != -1.0f) {
            this.LJIL.setSpan(new C0XAO(this.LJIILL), length, length2, this.LIZJ);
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

    public SpanUtils(TextView textView) {
        this();
        this.LIZ = textView;
    }

    public static SpanUtils with(TextView textView) {
        return new SpanUtils(textView);
    }

    public SpanUtils append(CharSequence charSequence) {
        LIZ();
        this.LJJI = 0;
        this.LIZIZ = charSequence;
        return this;
    }

    public SpanUtils appendImage(int i, int i2) {
        LIZ();
        this.LJJI = 1;
        this.LJIJ = i;
        this.LJIJI = i2;
        return this;
    }

    public SpanUtils appendImage(Bitmap bitmap, int i) {
        LIZ();
        this.LJJI = 1;
        this.LJIILLIIL = bitmap;
        this.LJIJI = i;
        return this;
    }
}
