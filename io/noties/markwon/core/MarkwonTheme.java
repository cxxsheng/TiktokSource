package io.noties.markwon.core;

import X.C2299521Est;
import android.graphics.Paint;
import android.graphics.Typeface;
import io.noties.markwon.utils.ColorUtils;

/* loaded from: classes46.dex */
public class MarkwonTheme {
    public static final float[] LJJIII = {2.0f, 1.5f, 1.17f, 1.0f, 0.83f, 0.67f};
    public final int LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final float LJIIIIZZ;
    public final float LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;
    public final int LJIILIIL;
    public final int LJIILJJIL;
    public final int LJIILL;
    public final int LJIILLIIL;
    public final Typeface LJIIZILJ;
    public final int LJIJ;
    public final int LJIJI;
    public final int LJIJJ;
    public final Typeface LJIJJLI;
    public final float[] LJIL;
    public final int LJJ;
    public final int LJJI;
    public final boolean LJJIFFI;
    public final boolean LJJII;

    public void applyThematicBreakStyle(Paint paint) {
        int iApplyAlpha = this.LJJ;
        if (iApplyAlpha == 0) {
            iApplyAlpha = ColorUtils.applyAlpha(paint.getColor(), 25);
        }
        paint.setColor(iApplyAlpha);
        paint.setStyle(Paint.Style.FILL);
        int i = this.LJJI;
        if (i >= 0) {
            paint.setStrokeWidth(i);
        }
    }

    public final void LIZ(Paint paint) {
        int i = this.LJIILIIL;
        if (i != 0 || (i = this.LJIIL) != 0) {
            paint.setColor(i);
        }
        Typeface typeface = this.LJIIZILJ;
        if (typeface != null) {
            paint.setTypeface(typeface);
            int i2 = this.LJIJ;
            if (i2 > 0) {
                paint.setTextSize(i2);
                return;
            }
            return;
        }
        paint.setTypeface(Typeface.MONOSPACE);
        int i3 = this.LJIJ;
        if (i3 > 0) {
            paint.setTextSize(i3);
        } else {
            paint.setTextSize(paint.getTextSize() * 0.87f);
        }
    }

    public final void LIZIZ(Paint paint) {
        int i = this.LJIIL;
        if (i != 0) {
            paint.setColor(i);
        }
        Typeface typeface = this.LJIIZILJ;
        if (typeface != null) {
            paint.setTypeface(typeface);
            int i2 = this.LJIJ;
            if (i2 > 0) {
                paint.setTextSize(i2);
                return;
            }
            return;
        }
        paint.setTypeface(Typeface.MONOSPACE);
        int i3 = this.LJIJ;
        if (i3 > 0) {
            paint.setTextSize(i3);
        } else {
            paint.setTextSize(paint.getTextSize() * 0.87f);
        }
    }

    public MarkwonTheme(C2299521Est c2299521Est) {
        this.LIZ = c2299521Est.LIZ;
        this.LIZIZ = c2299521Est.LIZIZ;
        this.LIZJ = c2299521Est.LIZJ;
        this.LIZLLL = c2299521Est.LIZLLL;
        this.LJ = c2299521Est.LJ;
        this.LJFF = c2299521Est.LJFF;
        this.LJII = c2299521Est.LJII;
        this.LJI = c2299521Est.LJI;
        this.LJIIIIZZ = c2299521Est.LJIIIIZZ;
        this.LJIIIZ = c2299521Est.LJIIIZ;
        this.LJIIJ = c2299521Est.LJIIJ;
        this.LJIIJJI = c2299521Est.LJIIJJI;
        this.LJIIL = c2299521Est.LJIIL;
        this.LJIILIIL = c2299521Est.LJIILIIL;
        this.LJIILJJIL = c2299521Est.LJIILJJIL;
        this.LJIILL = c2299521Est.LJIILL;
        this.LJIILLIIL = c2299521Est.LJIILLIIL;
        this.LJIIZILJ = c2299521Est.LJIIZILJ;
        this.LJIJ = c2299521Est.LJIJ;
        this.LJIJI = c2299521Est.LJIJI;
        this.LJIJJ = c2299521Est.LJIJJ;
        this.LJIJJLI = c2299521Est.LJIJJLI;
        this.LJIL = c2299521Est.LJIL;
        this.LJJ = c2299521Est.LJJ;
        this.LJJI = c2299521Est.LJJI;
        this.LJJIFFI = c2299521Est.LJJIFFI;
        this.LJJII = c2299521Est.LJJII;
    }

    public final void LIZJ(Paint paint, boolean z) {
        int i;
        if (z) {
            i = this.LJII;
            if (i == 0) {
                i = this.LJFF;
                if (i != 0) {
                }
            }
            paint.setColor(i);
        } else {
            i = this.LJI;
            if (i == 0) {
                i = this.LJFF;
                if (i != 0) {
                }
            }
            paint.setColor(i);
        }
        int i2 = this.LJIIJ;
        if (i2 != 0) {
            paint.setStrokeWidth(i2);
        }
    }
}
