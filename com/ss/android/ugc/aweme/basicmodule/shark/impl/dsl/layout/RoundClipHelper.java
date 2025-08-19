package com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class RoundClipHelper {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(430));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(433));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(431));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(434));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(95));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(432));
    public boolean LJI;
    public View LJII;
    public Integer LJIIIIZZ;
    public float LJIIIZ;
    public int LJIIJ;

    public final Paint LIZJ() {
        return (Paint) this.LIZ.getValue();
    }

    public final float[] LIZLLL() {
        return (float[]) this.LJFF.getValue();
    }

    public final void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if ((view instanceof ViewGroup) && view.getBackground() == null) {
            view.setBackgroundColor(0);
        }
        this.LJII = view;
    }

    public final void LJ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.LJI) {
            this.LJIIIIZZ = Integer.valueOf(canvas.saveLayer((RectF) this.LIZIZ.getValue(), null, 31));
        }
    }

    public final void LJFF(float f) {
        boolean z;
        int i = 0;
        if (f > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        this.LJI = z;
        do {
            LIZLLL()[i] = f;
            i++;
        } while (i < 8);
        View view = this.LJII;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void LIZIZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!this.LJI) {
            return;
        }
        LIZJ().reset();
        ((Path) this.LIZJ.getValue()).reset();
        LIZJ().setAntiAlias(true);
        LIZJ().setStyle(Paint.Style.FILL);
        LIZJ().setXfermode((Xfermode) this.LJ.getValue());
        ((Path) this.LIZJ.getValue()).addRoundRect((RectF) this.LIZIZ.getValue(), LIZLLL(), Path.Direction.CCW);
        ((Path) this.LIZLLL.getValue()).reset();
        ((Path) this.LIZLLL.getValue()).addRect((RectF) this.LIZIZ.getValue(), Path.Direction.CCW);
        ((Path) this.LIZLLL.getValue()).op((Path) this.LIZJ.getValue(), Path.Op.DIFFERENCE);
        canvas.drawPath((Path) this.LIZLLL.getValue(), LIZJ());
        LIZJ().setXfermode(null);
        if (this.LJIIJ != 0 || this.LJIIIZ > 0.0f) {
            LIZJ().setStyle(Paint.Style.STROKE);
            LIZJ().setStrokeWidth(this.LJIIIZ);
            LIZJ().setColor(this.LJIIJ);
            canvas.drawPath((Path) this.LIZJ.getValue(), LIZJ());
        }
        Integer num = this.LJIIIIZZ;
        if (num != null) {
            canvas.restoreToCount(num.intValue());
        } else {
            canvas.restore();
        }
    }

    public final void LJI(float f, float f2, float f3, float f4) {
        this.LJI = true;
        LIZLLL()[0] = f;
        LIZLLL()[1] = f;
        LIZLLL()[2] = f2;
        LIZLLL()[3] = f2;
        LIZLLL()[4] = f3;
        LIZLLL()[5] = f3;
        LIZLLL()[6] = f4;
        LIZLLL()[7] = f4;
        View view = this.LJII;
        if (view != null) {
            view.invalidate();
        }
    }
}
