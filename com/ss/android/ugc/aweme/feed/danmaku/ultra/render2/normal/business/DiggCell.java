package com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal.business;

import X.C0XC3;
import X.C0XC4;
import X.C0XCP;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes14.dex */
public final class DiggCell extends C0XC3 {
    public static final C0XCP LJIILL;
    public static final /* synthetic */ KProperty<Object>[] LJIILLIIL;
    public static final Lazy<Path> LJIIZILJ;
    public final Path LJII = new Path();
    public final Matrix LJIIIIZZ = new Matrix();
    public int LJIIIZ = 2;
    public int LJIIJ = 1;
    public final C0XC4 LJIIJJI = C0XC3.LJI(this, new ALambdaS851S0100000_20(this, 373));
    public final C0XC4 LJIIL = C0XC3.LJI(this, new ALambdaS851S0100000_20(this, 372));
    public boolean LJIILIIL = true;
    public boolean LJIILJJIL;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0XCP] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(DiggCell.class, "strokePaint", "getStrokePaint()Landroid/graphics/Paint;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(DiggCell.class, "solidPaint", "getSolidPaint()Landroid/graphics/Paint;", 0);
        Reflection.property1(propertyReference1Impl2);
        LJIILLIIL = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        LJIILL = new Object() { // from class: X.0XCP
        };
        LJIIZILJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS318S0000000_20.get$arr$(342));
    }

    @Override // X.C0XC3
    public final void LIZ() {
        int i = (this.LIZIZ - LIZLLL().LJI) - LIZLLL().LJIIIIZZ;
        int i2 = (this.LIZJ - LIZLLL().LJII) - LIZLLL().LJIIIZ;
        this.LJIIIIZZ.reset();
        this.LJIIIIZZ.setScale(i / 16.0f, i2 / 16.0f);
        LJIILL.getClass();
        LJIIZILJ.getValue().transform(this.LJIIIIZZ, this.LJII);
    }

    @Override // X.C0XC3
    public final void LJIIIIZZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!this.LJIILJJIL) {
            return;
        }
        float f = LIZLLL().LJI;
        float f2 = LIZLLL().LJII;
        int iSave = canvas.save();
        canvas.translate(f, f2);
        try {
            if (this.LJIILIIL) {
                canvas.drawPath(this.LJII, this.LJIIJJI.getValue(this, LJIILLIIL[0]));
            }
            canvas.drawPath(this.LJII, this.LJIIL.getValue(this, LJIILLIIL[1]));
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // X.C0XC3
    public final void LJFF(int i, int i2) {
        super.LJFF(i, i2);
    }
}
