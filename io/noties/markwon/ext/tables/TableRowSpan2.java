package io.noties.markwon.ext.tables;

import X.AbstractC2297431EpW;
import X.C1758490vki;
import X.C2294741ElB;
import X.C2297361EpP;
import X.C2297401EpT;
import X.C2297411EpU;
import X.C2297571Epk;
import X.InterfaceC2297531Epg;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.LeadingMarginSpan;
import android.text.style.UpdateAppearance;
import android.text.style.UpdateLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import io.noties.markwon.custom.TypingFreeSpan;
import io.noties.markwon.image.AsyncDrawable;
import io.noties.markwon.image.AsyncDrawableSpan;
import io.noties.markwon.utils.ColorUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS114S0400000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes46.dex */
public final class TableRowSpan2 extends AbstractC2297431EpW implements SpanWatcher, TypingFreeSpan {
    public final ArrayList<Layout> b;
    public final TextPaint c;
    public final Rect d;
    public final Paint e;
    public final GradientDrawable f;
    public final Paint g;
    public boolean h;
    public final GradientDrawable i;
    public int j;
    public final C2297401EpT k;
    public final C2297361EpP l;

    /* renamed from: m, reason: collision with root package name */
    public final List<C1758490vki> f14263m;
    public final C1758490vki n;
    public final C2297571Epk o;

    public final int LIZLLL() {
        C2297401EpT c2297401EpT = this.k;
        if (c2297401EpT.LJIILL) {
            return c2297401EpT.LJIIIIZZ - this.j;
        }
        return Math.min(LIZJ(), this.k.LJIIIIZZ - this.j);
    }

    public final int LIZJ() {
        Iterator<Layout> it = this.b.iterator();
        int width = 0;
        while (it.hasNext()) {
            width += it.next().getWidth() + (this.k.LJII * 2);
        }
        return width;
    }

    public final <Span> void LIZIZ(Class<Span> cls) {
        Iterator<Layout> it = this.b.iterator();
        while (it.hasNext()) {
            Layout layout = it.next();
            Intrinsics.checkExpressionValueIsNotNull(layout, "layout");
            int length = layout.getText().length();
            CharSequence text = layout.getText();
            if (!(text instanceof Spanned)) {
                text = null;
            }
            Spanned spanned = (Spanned) text;
            if (spanned != null) {
                Object[] spans = spanned.getSpans(0, length, cls);
                Intrinsics.checkExpressionValueIsNotNull(spans, "text.getSpans(0, length, span)");
                for (Object obj : spans) {
                    CharSequence text2 = layout.getText();
                    if (!(text2 instanceof SpannableString)) {
                        text2 = null;
                    }
                    SpannableString spannableString = (SpannableString) text2;
                    if (spannableString != null) {
                        spannableString.removeSpan(obj);
                    }
                }
            }
        }
    }

    public final <coveredSpan, setSpan> void LJI(Class<coveredSpan> cls, Function1<? super coveredSpan, ? extends setSpan> function1) {
        for (C2297411EpU c2297411EpU : this.n.LIZIZ) {
            int length = c2297411EpU.LJ.length();
            CharSequence charSequence = c2297411EpU.LJ;
            if (!(charSequence instanceof Spannable)) {
                charSequence = null;
            }
            Spannable spannable = (Spannable) charSequence;
            if (spannable != null) {
                Object[] spans = spannable.getSpans(0, length, cls);
                Intrinsics.checkExpressionValueIsNotNull(spans, "cellText.getSpans(0, length, toCoveredSpan)");
                for (Object it : spans) {
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    spannable.setSpan(function1.invoke(it), spannable.getSpanStart(it), spannable.getSpanEnd(it), 17);
                }
            }
        }
    }

    public final Layout LJFF(int i, Layout.Alignment alignment, CharSequence charSequence) {
        StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), this.c, i).setIncludePad(false).setAlignment(alignment).setLineSpacing(0.0f, 1.0f).setMaxLines(UserPublishActiveness.INVALID_VALUE).build();
        Intrinsics.checkExpressionValueIsNotNull(staticLayoutBuild, "StaticLayout.Builder\n   …\n                .build()");
        return staticLayoutBuild;
    }

    @Override // X.AbstractC2297431EpW
    public final <Span> Span[] LIZ(int i, int i2, Class<Span> cls) {
        int i3 = i2 - this.k.LJI;
        int iRoundToInt = i - MathKt__MathJVMKt.roundToInt(this.o.LIZ);
        int i4 = this.k.LJII;
        Iterator<Layout> it = this.b.iterator();
        while (it.hasNext()) {
            Layout layout = it.next();
            Intrinsics.checkExpressionValueIsNotNull(layout, "layout");
            int width = layout.getWidth() + i4;
            if (i4 <= iRoundToInt && width >= iRoundToInt) {
                int height = layout.getHeight();
                if (i3 >= 0 && height >= i3) {
                    int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(i3), iRoundToInt - i4);
                    CharSequence text = layout.getText();
                    if (!(text instanceof Spanned)) {
                        text = null;
                    }
                    Spanned spanned = (Spanned) text;
                    if (spanned == null) {
                        return null;
                    }
                    return (Span[]) spanned.getSpans(offsetForHorizontal, offsetForHorizontal, cls);
                }
            }
            i4 = (this.k.LJII * 2) + width;
        }
        return null;
    }

    public final void LJ(int i, int i2, CharSequence charSequence) {
        CharSequence charSequence2;
        int size;
        Layout.Alignment alignment;
        List<C2297411EpU> list;
        int iMin;
        Layout.Alignment alignment2;
        int i3;
        int i4;
        C2297411EpU c2297411EpU;
        this.j = 0;
        if (!(charSequence instanceof SpannableString)) {
            charSequence2 = null;
        } else {
            charSequence2 = charSequence;
        }
        SpannableString spannableString = (SpannableString) charSequence2;
        if (spannableString != null) {
            Object[] spans = spannableString.getSpans(i, i2, LeadingMarginSpan.class);
            Intrinsics.checkExpressionValueIsNotNull(spans, "sb.getSpans(start, end, …ngMarginSpan::class.java)");
            int leadingMargin = 0;
            for (Object obj : spans) {
                leadingMargin += ((LeadingMarginSpan) obj).getLeadingMargin(false);
            }
            this.j = leadingMargin;
        }
        this.c.setFakeBoldText(this.n.LIZJ);
        this.b.clear();
        C1758490vki c1758490vki = this.n;
        if (c1758490vki.LIZ == 0 || ((c2297411EpU = (C2297411EpU) CollectionsKt___CollectionsKt.firstOrNull((List) c1758490vki.LIZIZ)) != null && c2297411EpU.LIZJ == 0.0f)) {
            C1758490vki c1758490vki2 = (C1758490vki) CollectionsKt___CollectionsKt.firstOrNull((List) this.f14263m);
            if (c1758490vki2 != null && (list = c1758490vki2.LIZIZ) != null) {
                size = list.size();
            } else {
                size = 0;
            }
            Iterator<Integer> it = RangesKt___RangesKt.until(0, size).iterator();
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                float fMax = 0.0f;
                for (C1758490vki c1758490vki3 : this.f14263m) {
                    CharSequence charSequence3 = c1758490vki3.LIZIZ.get(iNextInt).LJ;
                    int i5 = c1758490vki3.LIZIZ.get(iNextInt).LIZLLL;
                    if (i5 != 1) {
                        if (i5 != 2) {
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                        } else {
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                        }
                    } else {
                        alignment = Layout.Alignment.ALIGN_CENTER;
                    }
                    fMax = Math.max(fMax, LJFF(UserPublishActiveness.INVALID_VALUE, alignment, charSequence3).getLineWidth(0));
                }
                Iterator<T> it2 = this.f14263m.iterator();
                while (it2.hasNext()) {
                    ((C1758490vki) it2.next()).LIZIZ.get(iNextInt).LIZJ = fMax;
                }
            }
        }
        int i6 = 0;
        for (Object obj2 : this.n.LIZIZ) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C2297411EpU c2297411EpU2 = (C2297411EpU) obj2;
            SpannableString spannableString2 = new SpannableString(c2297411EpU2.LJ);
            if ((charSequence instanceof Spanned) && (i3 = c2297411EpU2.LIZ) > -1 && (i4 = c2297411EpU2.LIZIZ) > -1) {
                CharacterStyle[] extraSpans = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i3, i4, CharacterStyle.class);
                Intrinsics.checkExpressionValueIsNotNull(extraSpans, "extraSpans");
                for (CharacterStyle characterStyle : extraSpans) {
                    if (characterStyle != this) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, characterStyle, 0, spannableString2.length(), 33);
                    }
                }
            }
            int i8 = this.k.LJII * 2;
            int size2 = this.n.LIZIZ.size();
            float f = (c2297411EpU2.LIZJ + i8) * size2;
            if (this.k.LJIILL && f <= LIZLLL() && size2 > 0) {
                iMin = LIZLLL() / size2;
            } else {
                this.k.getClass();
                iMin = Math.min(Math.max(0, ((int) c2297411EpU2.LIZJ) + i8), this.k.LJIIIZ);
            }
            int i9 = iMin - i8;
            int i10 = c2297411EpU2.LIZLLL;
            if (i10 != 1) {
                if (i10 != 2) {
                    alignment2 = Layout.Alignment.ALIGN_NORMAL;
                } else {
                    alignment2 = Layout.Alignment.ALIGN_OPPOSITE;
                }
            } else {
                alignment2 = Layout.Alignment.ALIGN_CENTER;
            }
            Layout layoutLJFF = LJFF(i9, alignment2, spannableString2);
            C2294741ElB.LIZ(spannableString2, layoutLJFF);
            this.b.add(i6, layoutLJFF);
            AsyncDrawableSpan[] asyncDrawableSpanArr = (AsyncDrawableSpan[]) spannableString2.getSpans(0, spannableString2.length(), AsyncDrawableSpan.class);
            if (asyncDrawableSpanArr != null && asyncDrawableSpanArr.length != 0) {
                for (AsyncDrawableSpan span : asyncDrawableSpanArr) {
                    Intrinsics.checkExpressionValueIsNotNull(span, "span");
                    AsyncDrawable drawable = span.getDrawable();
                    Intrinsics.checkExpressionValueIsNotNull(drawable, "span.drawable");
                    if (!drawable.isAttached()) {
                        drawable.LIZLLL(new Drawable.Callback() { // from class: X.1EpY
                            @Override // android.graphics.drawable.Drawable.Callback
                            public final void scheduleDrawable(Drawable drawable2, Runnable runnable, long j) {
                            }

                            @Override // android.graphics.drawable.Drawable.Callback
                            public final void unscheduleDrawable(Drawable drawable2, Runnable runnable) {
                            }

                            @Override // android.graphics.drawable.Drawable.Callback
                            public final void invalidateDrawable(Drawable drawable2) {
                                InterfaceC2297541Eph interfaceC2297541Eph = this.a.a;
                                if (interfaceC2297541Eph != null) {
                                    interfaceC2297541Eph.invalidate();
                                }
                            }
                        });
                    }
                }
            }
            i6 = i7;
        }
    }

    @Override // android.text.SpanWatcher
    public final void onSpanAdded(Spannable spannable, Object obj, int i, int i2) {
        if ((obj instanceof UpdateAppearance) && !(obj instanceof UpdateLayout)) {
            this.h = true;
        }
    }

    @Override // android.text.SpanWatcher
    public final void onSpanRemoved(Spannable spannable, Object obj, int i, int i2) {
        if ((obj instanceof UpdateAppearance) && !(obj instanceof UpdateLayout)) {
            this.h = true;
        }
    }

    public TableRowSpan2(C2297401EpT c2297401EpT, C2297361EpP c2297361EpP, List<C1758490vki> list, C1758490vki c1758490vki, C2297571Epk c2297571Epk) {
        this.k = c2297401EpT;
        this.l = c2297361EpP;
        this.f14263m = list;
        this.n = c1758490vki;
        this.o = c2297571Epk;
        this.b = new ArrayList<>(c1758490vki.LIZIZ.size());
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(c2297401EpT.LJIIJJI);
        textPaint.setColor(c2297401EpT.LJIILJJIL);
        this.c = textPaint;
        this.d = new Rect();
        this.e = new Paint(1);
        this.f = new GradientDrawable();
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        this.g = paint;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(c2297361EpP.LIZLLL);
        gradientDrawable.setBounds(0, 0, c2297361EpP.LIZ, c2297361EpP.LIZIZ);
        gradientDrawable.setCornerRadius(c2297361EpP.LIZIZ * 0.5f);
        this.i = gradientDrawable;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        int iMax;
        int iIntValue;
        LJ(i, i2, charSequence);
        C2297571Epk c2297571Epk = this.o;
        c2297571Epk.LIZIZ = Math.max(0.0f, Math.max(c2297571Epk.LIZIZ, LIZJ() - (this.k.LJIIIIZZ - this.j)));
        if (this.b.size() > 0 && fontMetricsInt != null) {
            if (this.n.LIZ == CollectionsKt__CollectionsKt.getLastIndex(this.f14263m)) {
                iMax = Math.max(this.k.LJI, MathKt__MathJVMKt.roundToInt(r2.LIZIZ + this.l.LIZJ));
            } else {
                iMax = this.k.LJI;
            }
            ArrayList<Layout> arrayList = this.b;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator<Layout> it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(Integer.valueOf(it.next().getHeight()));
            }
            Integer num = (Integer) CollectionsKt___CollectionsJvmKt.max((Iterable) arrayList2);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            int i3 = -(iIntValue + this.k.LJI + iMax);
            fontMetricsInt.ascent = i3;
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = i3;
            fontMetricsInt.bottom = 0;
            this.h = false;
        }
        return LIZLLL();
    }

    @Override // android.text.SpanWatcher
    public final void onSpanChanged(Spannable spannable, Object obj, int i, int i2, int i3, int i4) {
        if ((obj instanceof UpdateAppearance) && !(obj instanceof UpdateLayout)) {
            this.h = true;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int i6;
        Drawable drawableLIZ;
        int iSave;
        float f2;
        float f3;
        if (this.h) {
            LJ(i, i2, charSequence);
        }
        Paint paint2 = this.e;
        C1758490vki c1758490vki = this.n;
        if (c1758490vki.LIZJ) {
            i6 = this.k.LJFF;
        } else if (c1758490vki.LIZ % 2 == 1) {
            i6 = this.k.LIZLLL;
        } else {
            i6 = this.k.LJ;
        }
        paint2.setColor(i6);
        this.e.setStyle(Paint.Style.FILL);
        C2297401EpT c2297401EpT = this.k;
        Paint paint3 = this.e;
        int strokeWidth = c2297401EpT.LIZJ;
        if (strokeWidth == -1) {
            strokeWidth = (int) (paint3.getStrokeWidth() + 0.5f);
        }
        Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = this.k.LJIILIIL;
        Ref.FloatRef floatRef2 = new Ref.FloatRef();
        C2297401EpT c2297401EpT2 = this.k;
        floatRef2.element = c2297401EpT2.LJIIL;
        InterfaceC2297531Epg interfaceC2297531Epg = c2297401EpT2.LJIILLIIL;
        if (interfaceC2297531Epg != null) {
            drawableLIZ = interfaceC2297531Epg.LIZ(i, i2, charSequence);
        } else {
            drawableLIZ = null;
        }
        if (this.e.getColor() != 0 || this.k.LIZIZ != 0 || drawableLIZ != null) {
            iSave = canvas.save();
            try {
                this.f.setStroke(strokeWidth, this.k.LIZIZ);
                int i7 = (i5 - i3) + strokeWidth;
                this.f.setBounds(0, 0, LIZLLL(), i7);
                int i8 = this.n.LIZ;
                if (i8 == 0) {
                    f2 = this.k.LJIILIIL;
                } else {
                    f2 = 0.0f;
                }
                floatRef.element = f2;
                if (i8 == CollectionsKt__CollectionsKt.getLastIndex(this.f14263m)) {
                    f3 = this.k.LJIIL;
                } else {
                    f3 = 0.0f;
                }
                floatRef2.element = f3;
                float f4 = floatRef.element;
                if (f4 != 0.0f || f3 != 0.0f) {
                    this.f.setCornerRadii(new float[]{f4, f4, f4, f4, f3, f3, f3, f3});
                } else {
                    this.f.setCornerRadius(0.0f);
                }
                this.f.setColor(this.e.getColor());
                canvas.translate(f, i3);
                this.f.draw(canvas);
                if (drawableLIZ != null) {
                    drawableLIZ.setBounds(0, 0, LIZLLL(), i7);
                    drawableLIZ.draw(canvas);
                }
                canvas.restoreToCount(iSave);
            } finally {
            }
        }
        this.e.set(paint);
        C2297401EpT c2297401EpT3 = this.k;
        Paint paint4 = this.e;
        int iApplyAlpha = c2297401EpT3.LIZIZ;
        if (iApplyAlpha == 0) {
            iApplyAlpha = ColorUtils.applyAlpha(paint4.getColor(), 75);
        }
        paint4.setColor(iApplyAlpha);
        paint4.setStyle(Paint.Style.FILL);
        int i9 = strokeWidth / 2;
        int i10 = i5 - i3;
        Iterator<Layout> it = this.b.iterator();
        int i11 = 0;
        int width = 0;
        while (it.hasNext()) {
            Layout next = it.next();
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Layout layout = next;
            iSave = canvas.save();
            int i13 = (int) f;
            try {
                canvas.clipRect(i13, i3, LIZLLL() + i13, i5);
                canvas.translate(width + f + this.o.LIZ, i3);
                width += layout.getWidth() + (this.k.LJII * 2);
                if (strokeWidth > 0 && i11 != 0) {
                    this.d.set(-i9, 0, i9, i10);
                    canvas.drawRect(this.d, this.e);
                }
                C2297401EpT c2297401EpT4 = this.k;
                canvas.translate(c2297401EpT4.LJII, c2297401EpT4.LJI + strokeWidth);
                layout.draw(canvas);
                canvas.restoreToCount(iSave);
                i11 = i12;
            } finally {
            }
        }
        if (this.o.LIZIZ > 0.0f) {
            C2297401EpT c2297401EpT5 = this.k;
            if (c2297401EpT5.LJIIJ != 0 && c2297401EpT5.LJIIL != 0.0f) {
                ALambdaS114S0400000_37 aLambdaS114S0400000_37 = new ALambdaS114S0400000_37(this, floatRef, floatRef2, canvas, 11);
                iSave = canvas.save();
                canvas.translate(f, i3);
                if (Math.abs(this.o.LIZ) > 0.0f) {
                    aLambdaS114S0400000_37.invoke$0(true);
                }
                if (Math.abs(this.o.LIZ) < this.o.LIZIZ) {
                    aLambdaS114S0400000_37.invoke$0(false);
                }
            }
        }
        if (this.n.LIZ == CollectionsKt__CollectionsKt.getLastIndex(this.f14263m)) {
            iSave = canvas.save();
            try {
                C2297571Epk c2297571Epk = this.o;
                float f5 = (-c2297571Epk.LIZ) / c2297571Epk.LIZIZ;
                int i14 = this.k.LJIIIIZZ - this.j;
                canvas.translate(f5 * (i14 - r2.LIZ), (i5 - r2.LIZIZ) - this.l.LIZJ);
                if (this.i.getBounds().left == 0) {
                    this.i.getBounds().left += this.j;
                    this.i.getBounds().right += this.j;
                }
                this.i.draw(canvas);
            } finally {
            }
        }
    }
}
