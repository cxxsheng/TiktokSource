package io.noties.markwon.core.spans;

import X.AbstractC2297511Epe;
import X.AbstractC2297601Epn;
import X.C2179721ACh;
import X.InterfaceC2298191Eqk;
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
public class BulletListItemSpan2 implements LeadingMarginSpan {
    public static final boolean j;
    public final MarkwonTheme a;
    public final int e;
    public final boolean f;
    public final int g;
    public final ListMarginInfo h;
    public final Paint b = AbstractC2297601Epn.LIZJ;
    public final RectF c = AbstractC2297601Epn.LIZIZ;
    public final Rect d = AbstractC2297601Epn.LIZ;
    public InterfaceC2298191Eqk i = null;

    static {
        boolean z;
        int i = Build.VERSION.SDK_INT;
        if (24 != i && 25 != i) {
            z = false;
        } else {
            z = true;
        }
        j = z;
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

    public BulletListItemSpan2(MarkwonTheme markwonTheme, ListMarginInfo listMarginInfo, int i, int i2, boolean z) {
        this.e = 0;
        this.f = true;
        this.h = null;
        this.a = markwonTheme;
        this.h = listMarginInfo;
        this.g = i;
        this.e = i2;
        this.f = z;
    }

    public final void LIZ(boolean z, Canvas canvas, int i, int i2, int i3, int i4) {
        Paint.Style style;
        this.c.set(i, i2, i3, i4);
        if (z) {
            style = Paint.Style.FILL;
        } else {
            style = Paint.Style.STROKE;
        }
        this.b.setStyle(style);
        canvas.drawOval(this.c, this.b);
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        int listMargin;
        int iMin;
        int iMin2;
        int iMax;
        int width;
        if (this.f && z && AbstractC2297511Epe.LIZ(charSequence, this, i6)) {
            this.b.set(paint);
            if (((MarkdownSpanInfo[]) ((Spanned) charSequence).getSpans(i6, Math.min(i6 + 1, i7), MarkdownSpanInfo.class)).length > 0) {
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
                    int i8 = markwonTheme.LJIIJJI;
                    if (i8 != 0 && i8 <= iMin) {
                        iMin = i8;
                    }
                }
                int bulletDotOffset = ((listMargin - iMin) / 2) + this.e;
                ListMarginInfo listMarginInfo3 = this.h;
                if (listMarginInfo3 != null) {
                    bulletDotOffset += listMarginInfo3.getBulletDotOffset();
                }
                if (j) {
                    if (i2 >= 0) {
                        width = (listMargin * this.g) - i;
                    } else {
                        width = i - (layout.getWidth() - (listMargin * this.g));
                    }
                    int i9 = (bulletDotOffset * i2) + i;
                    int i10 = (i2 * iMin) + i9;
                    int i11 = width * i2;
                    iMin2 = Math.min(i9, i10) + i11;
                    iMax = Math.max(i9, i10) + i11;
                } else {
                    if (i2 > 0) {
                        iMin2 = i + bulletDotOffset;
                    } else {
                        iMin2 = (i - listMargin) + bulletDotOffset;
                    }
                    iMax = iMin2 + iMin;
                }
                int iDescent2 = (i4 + ((int) (((this.b.descent() + this.b.ascent()) / 2.0f) + 0.5f))) - (iMin / 2);
                int i12 = iMin + iDescent2;
                InterfaceC2298191Eqk interfaceC2298191Eqk = this.i;
                if (interfaceC2298191Eqk != null) {
                    int i13 = C2179721ACh.LIZ[interfaceC2298191Eqk.LIZIZ(this.g).ordinal()];
                    if (i13 != 1) {
                        if (i13 != 2) {
                            if (i13 == 3) {
                                this.d.set(iMin2, iDescent2, iMax, i12);
                                this.b.setStyle(Paint.Style.FILL);
                                canvas.drawRect(this.d, this.b);
                            }
                        } else {
                            LIZ(false, canvas, iMin2, iDescent2, iMax, i12);
                        }
                    } else {
                        LIZ(true, canvas, iMin2, iDescent2, iMax, i12);
                    }
                } else {
                    int i14 = this.g;
                    if (i14 == 0) {
                        LIZ(true, canvas, iMin2, iDescent2, iMax, i12);
                    } else if (i14 == 1) {
                        LIZ(false, canvas, iMin2, iDescent2, iMax, i12);
                    } else {
                        this.d.set(iMin2, iDescent2, iMax, i12);
                        this.b.setStyle(Paint.Style.FILL);
                        canvas.drawRect(this.d, this.b);
                    }
                }
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }
}
