package com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal.business;

import X.C0XC3;
import X.C0XC4;
import X.C0XCM;
import X.C0XCN;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.text.style.ReplacementSpan;
import com.GlobalProxyLancet;
import com.bytedance.common.ultra.danmaku.cache.SimpleBitmapProviderImpl;
import com.bytedance.common.ultra.danmaku.render.elements.cache.ICacheKey;
import com.bytedance.common.ultra.danmaku.util.EnsureKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes14.dex */
public final class ContentTextCell extends C0XC3 {
    public static final /* synthetic */ KProperty<Object>[] LJIILLIIL;
    public volatile Bitmap LJIIJ;
    public volatile C0XCM LJIIJJI;
    public C0XCN LJIILJJIL;
    public boolean LJIILL;
    public final C0XC4 LJII = C0XC3.LJI(this, AFLambdaS318S0000000_20.get$arr$(341));
    public final C0XC4 LJIIIIZZ = C0XC3.LJI(this, AFLambdaS318S0000000_20.get$arr$(340));
    public final C0XC4 LJIIIZ = C0XC3.LJI(this, AFLambdaS318S0000000_20.get$arr$(339));
    public final SimpleBitmapProviderImpl LJIIL = SimpleBitmapProviderImpl.INSTANCE;
    public CharSequence LJIILIIL = "";

    @Override // X.C0XC3
    public final void LJII() {
        Bitmap bitmap;
        C0XCM c0xcm = this.LJIIJJI;
        if (c0xcm != null && (bitmap = this.LJIIJ) != null) {
            this.LJIIJJI = null;
            this.LJIIJ = null;
            this.LJIIL.recycle(c0xcm, bitmap);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ContentTextCell.class, "strokePaint", "getStrokePaint()Landroid/graphics/Paint;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ContentTextCell.class, "fillPaint", "getFillPaint()Landroid/graphics/Paint;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ContentTextCell.class, "alphaPaint", "getAlphaPaint()Landroid/graphics/Paint;", 0);
        Reflection.property1(propertyReference1Impl3);
        LJIILLIIL = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0XCM, com.bytedance.common.ultra.danmaku.render.elements.cache.ICacheKey] */
    @Override // X.C0XC3
    public final void LIZ() {
        Pair pair;
        Bitmap bitmap;
        C0XCM c0xcm = this.LJIIJJI;
        if (c0xcm != null && (bitmap = this.LJIIJ) != null) {
            this.LJIIJJI = null;
            this.LJIIJ = null;
            this.LJIIL.recycle(c0xcm, bitmap);
        }
        final CharSequence charSequence = this.LJIILIIL;
        C0XC4 c0xc4 = this.LJII;
        KProperty<?>[] kPropertyArr = LJIILLIIL;
        final Paint value = c0xc4.getValue(this, kPropertyArr[0]);
        final Paint value2 = this.LJIIIIZZ.getValue(this, kPropertyArr[1]);
        ?? r4 = new ICacheKey(charSequence, value, value2) { // from class: X.0XCM
            public final CharSequence LIZ;
            public final Paint LIZIZ;
            public final Paint LIZJ;

            @Override // com.bytedance.common.ultra.danmaku.render.elements.cache.ICacheKey
            public final int hashCode() {
                int iHashCode;
                CharSequence charSequence2 = this.LIZ;
                if (charSequence2 != null) {
                    iHashCode = charSequence2.hashCode();
                } else {
                    iHashCode = 0;
                }
                return (((iHashCode * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode();
            }

            @Override // com.bytedance.common.ultra.danmaku.render.elements.cache.ICacheKey
            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0XCM)) {
                    return false;
                }
                C0XCM c0xcm2 = (C0XCM) obj;
                if (Intrinsics.areEqual(this.LIZ, c0xcm2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0xcm2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0xcm2.LIZJ)) {
                    return true;
                }
                return false;
            }

            {
                Intrinsics.checkNotNullParameter(value, "strokePaint");
                Intrinsics.checkNotNullParameter(value2, "solidPaint");
                this.LIZ = charSequence;
                this.LIZIZ = value;
                this.LIZJ = value2;
            }
        };
        this.LJIIJJI = r4;
        if (this.LIZIZ <= 0 || this.LIZJ <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalid bitmap. width=");
            sb.append(this.LIZIZ);
            sb.append(", height=");
            sb.append(this.LIZJ);
            EnsureKt.ensureNotReachHere(new IllegalArgumentException(StringBuilderCache.release(sb)));
            this.LIZIZ = Math.max(this.LIZIZ, 1);
            this.LIZJ = Math.max(this.LIZJ, 1);
        }
        Bitmap bitmapObtainSame = this.LJIIL.obtainSame(r4);
        if (bitmapObtainSame != null && !bitmapObtainSame.isRecycled()) {
            this.LJIIJ = bitmapObtainSame;
            return;
        }
        Bitmap bitmapObtainReuse = this.LJIIL.obtainReuse(this.LIZIZ, this.LIZJ, Bitmap.Config.ARGB_8888);
        if (bitmapObtainReuse != null && !bitmapObtainReuse.isRecycled()) {
            Canvas canvas = new Canvas(bitmapObtainReuse);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            pair = TuplesKt.to(canvas, bitmapObtainReuse);
        } else {
            Bitmap bitmapObtainNew = this.LJIIL.obtainNew(this.LIZIZ, this.LIZJ, Bitmap.Config.ARGB_8888);
            pair = TuplesKt.to(new Canvas(bitmapObtainNew), bitmapObtainNew);
        }
        Canvas canvas2 = (Canvas) pair.getFirst();
        Bitmap bitmap2 = (Bitmap) pair.getSecond();
        C0XCN c0xcn = this.LJIILJJIL;
        if (c0xcn != null) {
            c0xcn.LIZ(canvas2, this.LJIIIIZZ.getValue(this, kPropertyArr[1]), this.LJII.getValue(this, kPropertyArr[0]));
        }
        this.LJIIJ = bitmap2;
        this.LJIIL.saveSame(r4, bitmap2);
    }

    @Override // X.C0XC3
    public final void LJIIIIZZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Bitmap bitmap = this.LJIIJ;
        if (bitmap == null) {
            return;
        }
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.LJIIIZ.getValue(this, LJIILLIIL[2]));
    }

    @Override // X.C0XC3
    public final void LJFF(int i, int i2) {
        C0XCN c0xcn;
        super.LJFF(i, i2);
        if (this.LJIILL) {
            final String string = this.LJIILIIL.toString();
            final Paint value = this.LJIIIIZZ.getValue(this, LJIILLIIL[1]);
            c0xcn = new C0XCN(string, value) { // from class: X.0XBP
                public final Spannable LIZ;
                public final List<C0XBS> LIZIZ;
                public final float LIZJ;
                public final float LIZLLL;

                @Override // X.C0XCN
                public final float getMeasuredHeight() {
                    return this.LIZLLL;
                }

                @Override // X.C0XCN
                public final float getMeasuredWidth() {
                    return this.LIZJ;
                }

                {
                    SpannableString spannableString;
                    Drawable drawable;
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                    BitmapDrawable bitmapDrawable;
                    ImageSpan imageSpan;
                    Intrinsics.checkNotNullParameter(string, "content");
                    Intrinsics.checkNotNullParameter(value, "measurePaint");
                    this.LIZIZ = new ArrayList();
                    Paint.FontMetrics fontMetrics = value.getFontMetrics();
                    float f = fontMetrics.bottom - fontMetrics.ascent;
                    float fMeasureText = 0.0f;
                    int i3 = 0;
                    if (f > 0.0f) {
                        this.LIZLLL = f;
                        float f2 = -value.getFontMetrics().ascent;
                        Paint paint = new Paint();
                        paint.setTextSize(value.getTextSize());
                        int i4 = (int) f;
                        CharSequence charSequenceLJFF = EmojiViewHelper.LJFF(string, i4, null);
                        if (charSequenceLJFF instanceof SpannableString) {
                            spannableString = (SpannableString) charSequenceLJFF;
                        } else {
                            spannableString = new SpannableString(charSequenceLJFF);
                        }
                        this.LIZ = spannableString;
                        ReplacementSpan[] replacementSpanArr = (ReplacementSpan[]) spannableString.getSpans(0, spannableString.length(), ReplacementSpan.class);
                        Intrinsics.checkNotNull(replacementSpanArr);
                        int length = replacementSpanArr.length;
                        int i5 = 0;
                        while (i3 < length) {
                            ReplacementSpan replacementSpan = replacementSpanArr[i3];
                            int spanStart = ((SpannableString) this.LIZ).getSpanStart(replacementSpan);
                            int spanEnd = ((SpannableString) this.LIZ).getSpanEnd(replacementSpan);
                            if (i5 < spanStart) {
                                String string2 = this.LIZ.subSequence(i5, spanStart).toString();
                                ((ArrayList) this.LIZIZ).add(new C0XBR(string2, fMeasureText, f2));
                                fMeasureText += value.measureText(string2);
                            }
                            String string3 = this.LIZ.subSequence(spanStart, spanEnd).toString();
                            int size = replacementSpan.getSize(paint, string3, spanStart, spanEnd, paint.getFontMetricsInt());
                            if (size > 0) {
                                if ((replacementSpan instanceof ImageSpan) && (imageSpan = (ImageSpan) replacementSpan) != null) {
                                    drawable = imageSpan.getDrawable();
                                } else {
                                    drawable = null;
                                }
                                if ((drawable instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) drawable) != null) {
                                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = bitmapDrawable.getBitmap();
                                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "getBitmap(...)");
                                } else {
                                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(size, i4, Bitmap.Config.ARGB_8888);
                                    replacementSpan.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap), string3, spanStart, spanEnd, 0.0f, 0, (int) f2, i4, paint);
                                }
                                ((ArrayList) this.LIZIZ).add(new C0XBS(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, fMeasureText, size, i4) { // from class: X.0QIK
                                    public final Bitmap LIZ;
                                    public final Rect LIZIZ;
                                    public final Rect LIZJ;
                                    public final RectF LIZLLL;

                                    @Override // X.C0XBS
                                    public final void LIZ(Canvas canvas, Paint paint2) {
                                        Intrinsics.checkNotNullParameter(canvas, "canvas");
                                        Intrinsics.checkNotNullParameter(paint2, "paint");
                                        this.LIZLLL.set(this.LIZJ);
                                        this.LIZLLL.offset(0.0f, 0.0f);
                                        canvas.drawBitmap(this.LIZ, this.LIZIZ, this.LIZLLL, paint2);
                                    }

                                    {
                                        Intrinsics.checkNotNullParameter(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "bitmap");
                                        this.LIZ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                                        this.LIZIZ = new Rect(0, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight());
                                        int i6 = (int) fMeasureText;
                                        int i7 = (int) 0.0f;
                                        Rect rect = new Rect(i6, i7, size + i6, i4 + i7);
                                        this.LIZJ = rect;
                                        this.LIZLLL = new RectF(rect);
                                    }
                                });
                                fMeasureText += size;
                            }
                            i3++;
                            i5 = spanEnd;
                        }
                        if (i5 < ((SpannableString) this.LIZ).length()) {
                            Spannable spannable = this.LIZ;
                            String string4 = spannable.subSequence(i5, ((SpannableString) spannable).length()).toString();
                            ((ArrayList) this.LIZIZ).add(new C0XBR(string4, fMeasureText, f2));
                            fMeasureText += value.measureText(string4);
                        }
                        this.LIZJ = fMeasureText;
                        return;
                    }
                    "Failed requirement.".toString();
                    throw new IllegalArgumentException("Failed requirement.");
                }

                @Override // X.C0XCN
                public final void LIZ(Canvas canvas, Paint textPaint, Paint strokePaint) {
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                    Intrinsics.checkNotNullParameter(strokePaint, "strokePaint");
                    Iterator it = ((ArrayList) this.LIZIZ).iterator();
                    while (it.hasNext()) {
                        C0XBS c0xbs = (C0XBS) it.next();
                        if (c0xbs instanceof C0XBR) {
                            ((C0XBR) c0xbs).LIZ(canvas, strokePaint);
                        }
                        c0xbs.LIZ(canvas, textPaint);
                    }
                }
            };
        } else {
            final String string2 = this.LJIILIIL.toString();
            final Paint value2 = this.LJIIIIZZ.getValue(this, LJIILLIIL[1]);
            c0xcn = new C0XCN(string2, value2) { // from class: X.0XBQ
                public final CharSequence LIZ;
                public final Paint LIZIZ;

                @Override // X.C0XCN
                public final float getMeasuredHeight() {
                    Paint.FontMetrics fontMetrics = this.LIZIZ.getFontMetrics();
                    return fontMetrics.bottom - fontMetrics.ascent;
                }

                @Override // X.C0XCN
                public final float getMeasuredWidth() {
                    Paint paint = this.LIZIZ;
                    CharSequence charSequence = this.LIZ;
                    return paint.measureText(charSequence, 0, charSequence.length());
                }

                {
                    Intrinsics.checkNotNullParameter(string2, "content");
                    Intrinsics.checkNotNullParameter(value2, "measurePaint");
                    this.LIZ = string2;
                    this.LIZIZ = value2;
                }

                @Override // X.C0XCN
                public final void LIZ(Canvas canvas, Paint textPaint, Paint strokePaint) {
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                    Intrinsics.checkNotNullParameter(strokePaint, "strokePaint");
                    CharSequence charSequence = this.LIZ;
                    canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, (-this.LIZIZ.getFontMetrics().ascent) + 0.0f, strokePaint);
                    CharSequence charSequence2 = this.LIZ;
                    canvas.drawText(charSequence2, 0, charSequence2.length(), 0.0f, (-this.LIZIZ.getFontMetrics().ascent) + 0.0f, textPaint);
                }
            };
        }
        this.LJIILJJIL = c0xcn;
        this.LIZJ = (int) c0xcn.getMeasuredHeight();
        this.LIZIZ = (int) c0xcn.getMeasuredWidth();
    }
}
