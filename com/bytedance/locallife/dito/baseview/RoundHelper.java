package com.bytedance.locallife.dito.baseview;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class RoundHelper {
    public static final int LJIILIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000");
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(47));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(50));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(48));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(51));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(67));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(49));
    public boolean LJI;
    public View LJII;
    public final Paint LJIIIIZZ;
    public final RectF LJIIIZ;
    public final Path LJIIJ;
    public float LJIIJJI;
    public boolean LJIIL;

    public final Paint LIZIZ() {
        return (Paint) this.LIZ.getValue();
    }

    public final float[] LIZJ() {
        return (float[]) this.LJFF.getValue();
    }

    public RoundHelper() {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        this.LJIIIIZZ = paint;
        this.LJIIIZ = new RectF();
        this.LJIIJ = new Path();
    }

    public final void LIZLLL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if ((view instanceof ViewGroup) && view.getBackground() == null) {
            view.setBackgroundColor(LJIILIIL);
        }
        this.LJII = view;
    }

    public final void LJFF(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.LJI || this.LJIIL) {
            canvas.saveLayer((RectF) this.LIZIZ.getValue(), null, 31);
        }
    }

    public final void LJI(float f) {
        boolean z;
        if (f > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        this.LJI = z;
        LIZJ()[0] = f;
        LIZJ()[1] = f;
        LIZJ()[2] = f;
        LIZJ()[3] = f;
        LIZJ()[4] = f;
        LIZJ()[5] = f;
        LIZJ()[6] = f;
        LIZJ()[7] = f;
        View view = this.LJII;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void LIZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!this.LJI) {
            if (!this.LJIIL) {
                return;
            }
        } else {
            ((Path) this.LIZJ.getValue()).reset();
            LIZIZ().reset();
            LIZIZ().setAntiAlias(true);
            LIZIZ().setStyle(Paint.Style.FILL);
            LIZIZ().setXfermode((Xfermode) this.LJ.getValue());
            ((Path) this.LIZJ.getValue()).addRoundRect((RectF) this.LIZIZ.getValue(), LIZJ(), Path.Direction.CCW);
            ((Path) this.LIZLLL.getValue()).reset();
            ((Path) this.LIZLLL.getValue()).addRect((RectF) this.LIZIZ.getValue(), Path.Direction.CCW);
            ((Path) this.LIZLLL.getValue()).op((Path) this.LIZJ.getValue(), Path.Op.DIFFERENCE);
            canvas.drawPath((Path) this.LIZLLL.getValue(), LIZIZ());
            LIZIZ().setXfermode(null);
        }
        if (this.LJIIL) {
            this.LJIIJ.reset();
            if (this.LJI) {
                this.LJIIJ.addRoundRect(this.LJIIIZ, LIZJ(), Path.Direction.CCW);
            } else {
                this.LJIIJ.addRect(this.LJIIIZ, Path.Direction.CCW);
            }
            canvas.drawPath(this.LJIIJ, this.LJIIIIZZ);
        }
        canvas.restore();
    }

    public final void LJ(int i, int i2) {
        float f = i;
        float f2 = i2;
        ((RectF) this.LIZIZ.getValue()).set(0.0f, 0.0f, f, f2);
        float f3 = this.LJIIJJI / 2.0f;
        this.LJIIIZ.set(f3, f3, f - f3, f2 - f3);
    }

    public final void LJII(float f, float f2, float f3, float f4) {
        this.LJI = true;
        LIZJ()[0] = f;
        LIZJ()[1] = f;
        LIZJ()[2] = f2;
        LIZJ()[3] = f2;
        LIZJ()[4] = f3;
        LIZJ()[5] = f3;
        LIZJ()[6] = f4;
        LIZJ()[7] = f4;
        View view = this.LJII;
        if (view != null) {
            view.invalidate();
        }
    }
}
