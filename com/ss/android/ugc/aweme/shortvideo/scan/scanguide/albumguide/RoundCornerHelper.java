package com.ss.android.ugc.aweme.shortvideo.scan.scanguide.albumguide;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.view.View;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

/* loaded from: classes14.dex */
public final class RoundCornerHelper {
    public float LJ;
    public boolean LJFF;
    public boolean LJI;
    public final float[] LIZ = new float[8];
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(580));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(582));
    public int LIZLLL = -1;
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(579));
    public final int LJIIIIZZ = 10;
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(581));

    public final Path LIZ() {
        return (Path) this.LIZIZ.getValue();
    }

    public final Paint LIZIZ() {
        return (Paint) this.LIZJ.getValue();
    }

    public final void LIZJ(View view) {
        if (view == null) {
            return;
        }
        int iWidth = (int) ((RectF) this.LJIIIZ.getValue()).width();
        int iHeight = (int) ((RectF) this.LJIIIZ.getValue()).height();
        RectF rectF = new RectF();
        rectF.left = view.getPaddingLeft();
        rectF.top = view.getPaddingTop();
        rectF.right = iWidth - view.getPaddingRight();
        rectF.bottom = iHeight - view.getPaddingBottom();
        LIZ().reset();
        LIZ().addRoundRect(rectF, this.LIZ, Path.Direction.CW);
        float f = -this.LJIIIIZZ;
        LIZ().moveTo(f, f);
        Path pathLIZ = LIZ();
        int i = this.LJIIIIZZ;
        pathLIZ.moveTo(iWidth + i, iHeight + i);
        ((Region) this.LJII.getValue()).setPath(LIZ(), new Region((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom));
    }
}
