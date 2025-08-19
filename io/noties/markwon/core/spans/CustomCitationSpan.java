package io.noties.markwon.core.spans;

import X.AbstractC2297601Epn;
import X.InterfaceC1211030hVi;
import X.InterfaceC2298131Eqe;
import Y.AUListenerS234S0200000_49;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.style.ReplacementSpan;
import android.view.animation.Interpolator;
import android.widget.TextView;
import com.larus.business.markdown.api.citation.ICitationHandler;
import com.larus.business.markdown.api.citation.ICitationHandler$Companion$CitationInfo;
import com.larus.business.markdown.api.model.ICustomCitationSpan;
import com.larus.business.markdown.impl.common.utils.MarkdownDimensExtKt;
import com.ss.android.ugc.aweme.R;
import io.noties.markwon.core.MarkwonTheme;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes46.dex */
public final class CustomCitationSpan extends ReplacementSpan implements ICustomCitationSpan, InterfaceC1211030hVi {
    public static final /* synthetic */ int l = 0;
    public final MarkwonTheme a;
    public final InterfaceC2298131Eqe b;
    public final ICitationHandler c;
    public final String d;
    public final String e;
    public final Paint f;
    public final int g;
    public final int h;
    public float i;
    public final ValueAnimator j;
    public final ValueAnimator k;

    @Override // com.larus.business.markdown.api.model.ICustomCitationSpan
    public final String getLink() {
        return this.e;
    }

    @Override // com.larus.business.markdown.api.model.ICustomCitationSpan
    public final String getTitle() {
        return this.d;
    }

    @Override // X.InterfaceC1211030hVi
    public final void LIZ(TextView widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.j.cancel();
        this.j.removeAllUpdateListeners();
        this.j.addUpdateListener(new AUListenerS234S0200000_49(this, widget, 6));
        this.j.start();
    }

    @Override // X.InterfaceC1211030hVi
    public final void LIZIZ(TextView widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.j.end();
        this.k.cancel();
        this.k.removeAllUpdateListeners();
        this.k.addUpdateListener(new AUListenerS234S0200000_49(this, widget, 8));
        this.k.start();
    }

    @Override // X.InterfaceC1211030hVi
    public final void LIZJ(TextView widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.j.end();
        this.k.cancel();
        this.k.removeAllUpdateListeners();
        this.k.addUpdateListener(new AUListenerS234S0200000_49(this, widget, 7));
        this.k.start();
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        ICitationHandler iCitationHandler = this.c;
        if (iCitationHandler != null) {
            return iCitationHandler.getSize(paint, charSequence, i, i2, fontMetricsInt, new ICitationHandler$Companion$CitationInfo(this.d, this.e));
        }
        return this.g;
    }

    public CustomCitationSpan(MarkwonTheme theme, String mTitle, String mLink, InterfaceC2298131Eqe linkResolver, ICitationHandler iCitationHandler) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(mTitle, "mTitle");
        Intrinsics.checkNotNullParameter(mLink, "mLink");
        Intrinsics.checkNotNullParameter(linkResolver, "linkResolver");
        this.a = theme;
        this.b = linkResolver;
        this.c = iCitationHandler;
        this.d = mTitle;
        this.e = mLink;
        this.f = AbstractC2297601Epn.LIZJ;
        this.g = MarkdownDimensExtKt.LIZJ(R.dimen.__res_0x7f070350);
        this.h = MarkdownDimensExtKt.LIZJ(R.dimen.__res_0x7f07029b);
        MarkdownDimensExtKt.LIZJ(R.dimen.__res_0x7f070425);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(60L);
        valueAnimatorOfFloat.setInterpolator(new Interpolator() { // from class: X.1EqR
            public final C2298011EqS LIZ;
            public final C2298011EqS LIZIZ;
            public final C2298011EqS LIZJ;
            public final C2298011EqS LIZLLL;
            public final C2298011EqS LJ;

            {
                C2298011EqS c2298011EqS = new C2298011EqS(0);
                C2298011EqS c2298011EqS2 = new C2298011EqS(0);
                this.LIZJ = new C2298011EqS();
                this.LIZLLL = new C2298011EqS();
                this.LJ = new C2298011EqS();
                float f = c2298011EqS.LIZ;
                if (f >= 0.0f && f <= 1.0f) {
                    float f2 = c2298011EqS2.LIZ;
                    if (f2 >= 0.0f && f2 <= 1.0f) {
                        this.LIZ = c2298011EqS;
                        this.LIZIZ = c2298011EqS2;
                        return;
                    }
                    throw new IllegalArgumentException("Point x value must be in the range [0, 1]");
                }
                throw new IllegalArgumentException("Point x value must be in the range [0, 1]");
            }

            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                float f2 = f;
                for (int i = 0; i < 14; i++) {
                    float f3 = ((this.LJ.LIZ + ((this.LIZLLL.LIZ + (this.LIZJ.LIZ * f2)) * f2)) * f2) - f;
                    if (Math.abs(f3) < 0.001d) {
                        break;
                    }
                    f2 -= f3 / (this.LJ.LIZ + (((this.LIZLLL.LIZ * 2.0f) + ((this.LIZJ.LIZ * 3.0f) * f2)) * f2));
                }
                C2298011EqS c2298011EqS = this.LJ;
                C2298011EqS c2298011EqS2 = this.LIZ;
                float f4 = c2298011EqS2.LIZ * 3.0f;
                c2298011EqS.LIZ = f4;
                C2298011EqS c2298011EqS3 = this.LIZLLL;
                C2298011EqS c2298011EqS4 = this.LIZIZ;
                float f5 = ((c2298011EqS4.LIZ - c2298011EqS2.LIZ) * 3.0f) - f4;
                c2298011EqS3.LIZ = f5;
                C2298011EqS c2298011EqS5 = this.LIZJ;
                c2298011EqS5.LIZ = (1.0f - c2298011EqS.LIZ) - f5;
                float f6 = c2298011EqS2.LIZIZ * 3.0f;
                c2298011EqS.LIZIZ = f6;
                float f7 = ((c2298011EqS4.LIZIZ - c2298011EqS2.LIZIZ) * 3.0f) - f6;
                c2298011EqS3.LIZIZ = f7;
                float f8 = (1.0f - c2298011EqS.LIZIZ) - f7;
                c2298011EqS5.LIZIZ = f8;
                return f2 * (c2298011EqS.LIZIZ + ((c2298011EqS3.LIZIZ + (f8 * f2)) * f2));
            }
        });
        this.j = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setDuration(60L);
        valueAnimatorOfFloat2.setInterpolator(new Interpolator() { // from class: X.1EqR
            public final C2298011EqS LIZ;
            public final C2298011EqS LIZIZ;
            public final C2298011EqS LIZJ;
            public final C2298011EqS LIZLLL;
            public final C2298011EqS LJ;

            {
                C2298011EqS c2298011EqS = new C2298011EqS(0);
                C2298011EqS c2298011EqS2 = new C2298011EqS(0);
                this.LIZJ = new C2298011EqS();
                this.LIZLLL = new C2298011EqS();
                this.LJ = new C2298011EqS();
                float f = c2298011EqS.LIZ;
                if (f >= 0.0f && f <= 1.0f) {
                    float f2 = c2298011EqS2.LIZ;
                    if (f2 >= 0.0f && f2 <= 1.0f) {
                        this.LIZ = c2298011EqS;
                        this.LIZIZ = c2298011EqS2;
                        return;
                    }
                    throw new IllegalArgumentException("Point x value must be in the range [0, 1]");
                }
                throw new IllegalArgumentException("Point x value must be in the range [0, 1]");
            }

            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                float f2 = f;
                for (int i = 0; i < 14; i++) {
                    float f3 = ((this.LJ.LIZ + ((this.LIZLLL.LIZ + (this.LIZJ.LIZ * f2)) * f2)) * f2) - f;
                    if (Math.abs(f3) < 0.001d) {
                        break;
                    }
                    f2 -= f3 / (this.LJ.LIZ + (((this.LIZLLL.LIZ * 2.0f) + ((this.LIZJ.LIZ * 3.0f) * f2)) * f2));
                }
                C2298011EqS c2298011EqS = this.LJ;
                C2298011EqS c2298011EqS2 = this.LIZ;
                float f4 = c2298011EqS2.LIZ * 3.0f;
                c2298011EqS.LIZ = f4;
                C2298011EqS c2298011EqS3 = this.LIZLLL;
                C2298011EqS c2298011EqS4 = this.LIZIZ;
                float f5 = ((c2298011EqS4.LIZ - c2298011EqS2.LIZ) * 3.0f) - f4;
                c2298011EqS3.LIZ = f5;
                C2298011EqS c2298011EqS5 = this.LIZJ;
                c2298011EqS5.LIZ = (1.0f - c2298011EqS.LIZ) - f5;
                float f6 = c2298011EqS2.LIZIZ * 3.0f;
                c2298011EqS.LIZIZ = f6;
                float f7 = ((c2298011EqS4.LIZIZ - c2298011EqS2.LIZIZ) * 3.0f) - f6;
                c2298011EqS3.LIZIZ = f7;
                float f8 = (1.0f - c2298011EqS.LIZIZ) - f7;
                c2298011EqS5.LIZIZ = f8;
                return f2 * (c2298011EqS.LIZIZ + ((c2298011EqS3.LIZIZ + (f8 * f2)) * f2));
            }
        });
        this.k = valueAnimatorOfFloat2;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(final Canvas canvas, CharSequence charSequence, int i, int i2, final float f, int i3, final int i4, int i5, Paint pt) {
        SpannableString spannableString;
        Object[] spans;
        MarkdownSpanInfo markdownSpanInfo;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(pt, "pt");
        this.f.set(pt);
        if ((charSequence instanceof SpannableString) && (spannableString = (SpannableString) charSequence) != null && (spans = spannableString.getSpans(i, i2, MarkdownSpanInfo.class)) != null && (markdownSpanInfo = (MarkdownSpanInfo) ArraysKt___ArraysKt.firstOrNull(spans)) != null && (numValueOf = Integer.valueOf(markdownSpanInfo.getAlpha())) != null) {
            this.f.setAlpha(numValueOf.intValue());
        }
        Function0<Unit> function0 = new Function0<Unit>() { // from class: io.noties.markwon.core.spans.CustomCitationSpan$draw$defaultHandler$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String strTrim = StringsKt__StringsKt.trim(this.this$0.d, '[', ']');
                this.this$0.f.setTypeface(Typeface.DEFAULT_BOLD);
                this.this$0.f.setTextSize(MarkdownDimensExtKt.getDp_12());
                float f2 = 2;
                float fMeasureText = (r1.g - this.this$0.f.measureText(strTrim)) / f2;
                Paint.FontMetrics fontMetrics = this.this$0.f.getFontMetrics();
                float f3 = fontMetrics.descent;
                float f4 = ((f3 - fontMetrics.ascent) / f2) - f3;
                float f5 = 3;
                canvas.drawText(strTrim, f + fMeasureText, i4 - f5, this.this$0.f);
                CustomCitationSpan customCitationSpan = this.this$0;
                customCitationSpan.a.applyThematicBreakStyle(customCitationSpan.f);
                canvas.drawCircle(f + (r3.g / 2.0f), (i4 - f4) - f5, r3.h, this.this$0.f);
                return Unit.INSTANCE;
            }
        };
        ICitationHandler iCitationHandler = this.c;
        if (iCitationHandler != null) {
            Paint paint = this.f;
            Intrinsics.checkNotNullExpressionValue(paint, "paint");
            iCitationHandler.draw(canvas, charSequence, i, i2, f, i3, i4, i5, pt, paint, this.a, new ICitationHandler$Companion$CitationInfo(this.d, this.e), this.i);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        function0.invoke();
    }
}
