package com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.business;

import X.C0XBX;
import X.C848720XBb;
import X.C848740XBd;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.text.style.ReplacementSpan;
import com.GlobalProxyLancet;
import com.bytedance.skity.graphics.Canvas;
import com.bytedance.skity.graphics.Image;
import com.bytedance.skity.graphics.Paint;
import com.bytedance.skity.text.TextLine;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuSkityTextLineRasterCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes14.dex */
public final class ContentTextCell extends C848720XBb {
    public static final /* synthetic */ KProperty<Object>[] LJIIJJI;
    public final C848740XBd LJII = C848720XBb.LJI(AFLambdaS318S0000000_20.get$arr$(355));
    public CharSequence LJIIIIZZ;
    public C0XBX LJIIIZ;
    public boolean LJIIJ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ContentTextCell.class, "fillPaint", "getFillPaint()Lcom/bytedance/skity/graphics/Paint;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ContentTextCell.class, "alphaPaint", "getAlphaPaint()Lcom/bytedance/skity/graphics/Paint;", 0);
        Reflection.property1(propertyReference1Impl2);
        LJIIJJI = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public ContentTextCell() {
        C848720XBb.LJI(AFLambdaS318S0000000_20.get$arr$(354));
        this.LJIIIIZZ = "";
    }

    @Override // X.C848720XBb
    public final void LJIIIIZZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        C0XBX c0xbx = this.LJIIIZ;
        if (c0xbx != null) {
            c0xbx.LIZ(canvas, this.LJII.getValue(this, LJIIJJI[0]));
        }
    }

    @Override // X.C848720XBb
    public final void LJFF(int i, int i2) {
        C0XBX c0xbx;
        super.LJFF(i, i2);
        if (this.LJIIJ) {
            final String string = this.LJIIIIZZ.toString();
            final Paint value = this.LJII.getValue(this, LJIIJJI[0]);
            c0xbx = new C0XBX(string, value) { // from class: X.0XBK
                public final Spannable LIZ;
                public final List<C0XBN> LIZIZ;
                public final float LIZJ;
                public final float LIZLLL;

                @Override // X.C0XBX
                public final float getMeasuredHeight() {
                    return this.LIZLLL;
                }

                @Override // X.C0XBX
                public final float getMeasuredWidth() {
                    return this.LIZJ;
                }

                @Override // X.C0XBX
                public final void LIZ(Canvas canvas, Paint textPaint) {
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                    Iterator it = ((ArrayList) this.LIZIZ).iterator();
                    while (it.hasNext()) {
                        ((C0XBN) it.next()).LIZ(canvas, textPaint);
                    }
                }

                {
                    final float baseline;
                    SpannableString spannableString;
                    Drawable drawable;
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                    BitmapDrawable bitmapDrawable;
                    ImageSpan imageSpan;
                    Intrinsics.checkNotNullParameter(string, "content");
                    Intrinsics.checkNotNullParameter(value, "measurePaint");
                    this.LIZIZ = new ArrayList();
                    TextLine.Companion.getClass();
                    TextLine textLineLIZ = C0XBO.LIZ("A", value, null);
                    final float width = 0.0f;
                    if (textLineLIZ != null) {
                        float height = textLineLIZ.getHeight();
                        int i3 = 0;
                        if (height > 0.0f) {
                            this.LIZLLL = height;
                            if (textLineLIZ != null) {
                                baseline = textLineLIZ.getBaseline();
                            } else {
                                baseline = 0.0f;
                            }
                            android.graphics.Paint paint = new android.graphics.Paint();
                            paint.setTextSize(value.getTextSize());
                            int i4 = (int) height;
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
                                    TextLine.Companion.getClass();
                                    final TextLine textLineLIZ2 = C0XBO.LIZ(string2, value, null);
                                    if (textLineLIZ2 != null) {
                                        ((ArrayList) this.LIZIZ).add(new C0XBN(textLineLIZ2, width, baseline) { // from class: X.0XBL
                                            public final TextLine LIZ;
                                            public final float LIZIZ;
                                            public final float LIZJ;

                                            @Override // X.C0XBN
                                            public final void LIZ(Canvas canvas, Paint paint2) {
                                                Intrinsics.checkNotNullParameter(canvas, "canvas");
                                                Intrinsics.checkNotNullParameter(paint2, "paint");
                                                this.LIZ.draw(canvas, 0.0f + this.LIZIZ, 0.0f + this.LIZJ, paint2, DanmakuSkityTextLineRasterCache.LIZ());
                                            }

                                            {
                                                Intrinsics.checkNotNullParameter(textLineLIZ2, "content");
                                                this.LIZ = textLineLIZ2;
                                                this.LIZIZ = width;
                                                this.LIZJ = baseline;
                                            }
                                        });
                                        width += textLineLIZ2.getWidth();
                                    }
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
                                        replacementSpan.draw(new android.graphics.Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap), string3, spanStart, spanEnd, 0.0f, 0, (int) baseline, i4, paint);
                                    }
                                    C0XBJ c0xbj = C0XBJ.LIZ;
                                    Image imageLIZ = c0xbj.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getGenerationId());
                                    if (imageLIZ == null) {
                                        Image.Companion.getClass();
                                        imageLIZ = C0XBH.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                        if (imageLIZ != null) {
                                            c0xbj.LIZIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getGenerationId(), imageLIZ);
                                            ((ArrayList) this.LIZIZ).add(new C0XBN(imageLIZ, width, size, i4) { // from class: X.0XBF
                                                public final Image LIZ;
                                                public final Rect LIZIZ;
                                                public final Rect LIZJ;
                                                public final RectF LIZLLL;

                                                @Override // X.C0XBN
                                                public final void LIZ(Canvas canvas, Paint paint2) {
                                                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                                                    Intrinsics.checkNotNullParameter(paint2, "paint");
                                                    this.LIZLLL.set(this.LIZJ);
                                                    this.LIZLLL.offset(0.0f, 0.0f);
                                                    canvas.drawImage(this.LIZ, new RectF(this.LIZIZ), this.LIZLLL, paint2);
                                                }

                                                {
                                                    Intrinsics.checkNotNullParameter(imageLIZ, "image");
                                                    this.LIZ = imageLIZ;
                                                    this.LIZIZ = new Rect(0, 0, imageLIZ.getWidth(), imageLIZ.getHeight());
                                                    int i6 = (int) width;
                                                    int i7 = (int) 0.0f;
                                                    Rect rect = new Rect(i6, i7, size + i6, i4 + i7);
                                                    this.LIZJ = rect;
                                                    this.LIZLLL = new RectF(rect);
                                                }
                                            });
                                            width += size;
                                        }
                                    } else {
                                        ((ArrayList) this.LIZIZ).add(new C0XBN(imageLIZ, width, size, i4) { // from class: X.0XBF
                                            public final Image LIZ;
                                            public final Rect LIZIZ;
                                            public final Rect LIZJ;
                                            public final RectF LIZLLL;

                                            @Override // X.C0XBN
                                            public final void LIZ(Canvas canvas, Paint paint2) {
                                                Intrinsics.checkNotNullParameter(canvas, "canvas");
                                                Intrinsics.checkNotNullParameter(paint2, "paint");
                                                this.LIZLLL.set(this.LIZJ);
                                                this.LIZLLL.offset(0.0f, 0.0f);
                                                canvas.drawImage(this.LIZ, new RectF(this.LIZIZ), this.LIZLLL, paint2);
                                            }

                                            {
                                                Intrinsics.checkNotNullParameter(imageLIZ, "image");
                                                this.LIZ = imageLIZ;
                                                this.LIZIZ = new Rect(0, 0, imageLIZ.getWidth(), imageLIZ.getHeight());
                                                int i6 = (int) width;
                                                int i7 = (int) 0.0f;
                                                Rect rect = new Rect(i6, i7, size + i6, i4 + i7);
                                                this.LIZJ = rect;
                                                this.LIZLLL = new RectF(rect);
                                            }
                                        });
                                        width += size;
                                    }
                                }
                                i3++;
                                i5 = spanEnd;
                            }
                            if (i5 < ((SpannableString) this.LIZ).length()) {
                                Spannable spannable = this.LIZ;
                                String string4 = spannable.subSequence(i5, ((SpannableString) spannable).length()).toString();
                                TextLine.Companion.getClass();
                                final TextLine textLineLIZ3 = C0XBO.LIZ(string4, value, null);
                                if (textLineLIZ3 != null) {
                                    ((ArrayList) this.LIZIZ).add(new C0XBN(textLineLIZ3, width, baseline) { // from class: X.0XBL
                                        public final TextLine LIZ;
                                        public final float LIZIZ;
                                        public final float LIZJ;

                                        @Override // X.C0XBN
                                        public final void LIZ(Canvas canvas, Paint paint2) {
                                            Intrinsics.checkNotNullParameter(canvas, "canvas");
                                            Intrinsics.checkNotNullParameter(paint2, "paint");
                                            this.LIZ.draw(canvas, 0.0f + this.LIZIZ, 0.0f + this.LIZJ, paint2, DanmakuSkityTextLineRasterCache.LIZ());
                                        }

                                        {
                                            Intrinsics.checkNotNullParameter(textLineLIZ3, "content");
                                            this.LIZ = textLineLIZ3;
                                            this.LIZIZ = width;
                                            this.LIZJ = baseline;
                                        }
                                    });
                                    width += textLineLIZ3.getWidth();
                                }
                            }
                            this.LIZJ = width;
                            return;
                        }
                    }
                    "Failed requirement.".toString();
                    throw new IllegalArgumentException("Failed requirement.");
                }
            };
        } else {
            final String string2 = this.LJIIIIZZ.toString();
            final Paint value2 = this.LJII.getValue(this, LJIIJJI[0]);
            c0xbx = new C0XBX(string2, value2) { // from class: X.0XBM
                public final TextLine LIZ;

                @Override // X.C0XBX
                public final float getMeasuredHeight() {
                    TextLine textLine = this.LIZ;
                    if (textLine != null) {
                        return textLine.getHeight();
                    }
                    return 0.0f;
                }

                @Override // X.C0XBX
                public final float getMeasuredWidth() {
                    TextLine textLine = this.LIZ;
                    if (textLine != null) {
                        return textLine.getWidth();
                    }
                    return 0.0f;
                }

                {
                    Intrinsics.checkNotNullParameter(string2, "content");
                    Intrinsics.checkNotNullParameter(value2, "measurePaint");
                    C0XBO c0xbo = TextLine.Companion;
                    String string3 = string2.toString();
                    c0xbo.getClass();
                    this.LIZ = C0XBO.LIZ(string3, value2, null);
                }

                @Override // X.C0XBX
                public final void LIZ(Canvas canvas, Paint textPaint) {
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                    TextLine textLine = this.LIZ;
                    if (textLine != null) {
                        textLine.draw(canvas, 0.0f, 0.0f + textLine.getBaseline(), textPaint, DanmakuSkityTextLineRasterCache.LIZ());
                    }
                }
            };
        }
        this.LJIIIZ = c0xbx;
        this.LIZJ = (int) c0xbx.getMeasuredHeight();
        this.LIZIZ = (int) c0xbx.getMeasuredWidth();
    }
}
