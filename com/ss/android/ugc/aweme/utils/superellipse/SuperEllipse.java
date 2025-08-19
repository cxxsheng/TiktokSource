package com.ss.android.ugc.aweme.utils.superellipse;

import X.C769250Tzk;
import X.C958840awx;
import android.graphics.Matrix;
import android.graphics.PointF;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SuperEllipse {
    public static final Map<C958840awx, C769250Tzk> LJFF = new HashMap();
    public final C958840awx LIZ;
    public final PointF LIZIZ;
    public final PointF LIZJ;
    public final Matrix LIZLLL;
    public final Lazy LJ;

    public SuperEllipse(C958840awx superEllipseAttr) {
        Intrinsics.checkNotNullParameter(superEllipseAttr, "superEllipseAttr");
        this.LIZ = superEllipseAttr;
        this.LIZIZ = new PointF(-1.0f, 0.0f);
        this.LIZJ = new PointF(0.0f, superEllipseAttr.LIZIZ);
        Matrix matrix = new Matrix();
        matrix.setRotate(90.0f);
        this.LIZLLL = matrix;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 309));
    }
}
