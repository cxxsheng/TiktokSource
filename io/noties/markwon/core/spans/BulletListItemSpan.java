package io.noties.markwon.core.spans;

import X.AbstractC2297511Epe;
import X.AbstractC2297601Epn;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.LeadingMarginSpan;
import io.noties.markwon.core.MarkwonTheme;

/* loaded from: classes46.dex */
public class BulletListItemSpan implements LeadingMarginSpan {
    public static final boolean i;
    public final MarkwonTheme a;
    public final Paint b;
    public final RectF c;
    public final Rect d;
    public final int e;
    public final boolean f;
    public final int g;
    public final ListMarginInfo h;

    static {
        boolean z;
        int i2 = Build.VERSION.SDK_INT;
        if (24 != i2 && 25 != i2) {
            z = false;
        } else {
            z = true;
        }
        i = z;
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z) {
        int listMargin;
        ListMarginInfo listMarginInfo = this.h;
        if (listMarginInfo != null) {
            listMargin = listMarginInfo.getListMargin();
        } else {
            listMargin = this.a.LIZJ;
        }
        return this.e + listMargin;
    }

    public BulletListItemSpan(MarkwonTheme markwonTheme, int i2) {
        this.b = AbstractC2297601Epn.LIZJ;
        this.c = AbstractC2297601Epn.LIZIZ;
        this.d = AbstractC2297601Epn.LIZ;
        this.e = 0;
        this.f = true;
        this.h = null;
        this.a = markwonTheme;
        this.g = i2;
        this.e = 0;
    }

    public BulletListItemSpan(MarkwonTheme markwonTheme, int i2, int i3, boolean z) {
        this.b = AbstractC2297601Epn.LIZJ;
        this.c = AbstractC2297601Epn.LIZIZ;
        this.d = AbstractC2297601Epn.LIZ;
        this.e = 0;
        this.f = true;
        this.h = null;
        this.a = markwonTheme;
        this.h = null;
        this.g = i2;
        this.e = i3;
        this.f = z;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i2, int i3, int i4, int i5, int i6, CharSequence charSequence, int i7, int i8, boolean z, Layout layout) {
        int listMargin;
        int iMin;
        int iMin2;
        int iMax;
        Paint.Style style;
        int width;
        if (this.f && z && AbstractC2297511Epe.LIZ(charSequence, this, i7)) {
            this.b.set(paint);
            if (((MarkdownSpanInfo[]) ((Spanned) charSequence).getSpans(i7, Math.min(i7 + 1, i8), MarkdownSpanInfo.class)).length > 0) {
                this.b.setAlpha((int) (this.b.getAlpha() * (r1[0].getAlpha() / 255.0f)));
            }
            this.a.LIZJ(this.b, false);
            int iSave = canvas.save();
            try {
                ListMarginInfo listMarginInfo = this.h;
                if (listMarginInfo != null) {
                    listMargin = listMarginInfo.getListMargin();
                } else {
                    listMargin = this.a.LIZJ;
                }
                int iDescent = (int) ((this.b.descent() - this.b.ascent()) + 0.5f);
                ListMarginInfo listMarginInfo2 = this.h;
                if (listMarginInfo2 != null) {
                    iMin = listMarginInfo2.getDotDiameter();
                } else {
                    MarkwonTheme markwonTheme = this.a;
                    iMin = Math.min(markwonTheme.LIZJ, iDescent) / 2;
                    int i9 = markwonTheme.LJIIJJI;
                    if (i9 != 0 && i9 <= iMin) {
                        iMin = i9;
                    }
                }
                int bulletDotOffset = ((listMargin - iMin) / 2) + this.e;
                ListMarginInfo listMarginInfo3 = this.h;
                if (listMarginInfo3 != null) {
                    bulletDotOffset += listMarginInfo3.getBulletDotOffset();
                }
                if (i) {
                    if (i3 >= 0) {
                        width = (listMargin * this.g) - i2;
                    } else {
                        width = i2 - (layout.getWidth() - (listMargin * this.g));
                    }
                    int i10 = i2 + (bulletDotOffset * i3);
                    int i11 = (i3 * iMin) + i10;
                    int i12 = i3 * width;
                    iMin2 = Math.min(i10, i11) + i12;
                    iMax = Math.max(i10, i11) + i12;
                } else {
                    if (i3 <= 0) {
                        i2 -= listMargin;
                    }
                    iMin2 = i2 + bulletDotOffset;
                    iMax = iMin2 + iMin;
                }
                int iDescent2 = (i5 + ((int) (((this.b.descent() + this.b.ascent()) / 2.0f) + 0.5f))) - (iMin / 2);
                int i13 = iMin + iDescent2;
                int i14 = this.g;
                if (i14 != 0 && i14 != 1) {
                    this.d.set(iMin2, iDescent2, iMax, i13);
                    this.b.setStyle(Paint.Style.FILL);
                    canvas.drawRect(this.d, this.b);
                } else {
                    this.c.set(iMin2, iDescent2, iMax, i13);
                    if (this.g == 0) {
                        style = Paint.Style.FILL;
                    } else {
                        style = Paint.Style.STROKE;
                    }
                    this.b.setStyle(style);
                    canvas.drawOval(this.c, this.b);
                }
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }
}
