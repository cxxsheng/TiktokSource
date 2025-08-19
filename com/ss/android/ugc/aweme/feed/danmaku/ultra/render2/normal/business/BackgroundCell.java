package com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal.business;

import X.C0XC3;
import X.C0XC4;
import X.C848590XAo;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes14.dex */
public final class BackgroundCell extends C0XC3 {
    public static final /* synthetic */ KProperty<Object>[] LJIILLIIL;
    public final RectF LJII = new RectF();
    public final C0XC4 LJIIIIZZ = C0XC3.LJI(this, AFLambdaS318S0000000_20.get$arr$(335));
    public final C0XC4 LJIIIZ = C0XC3.LJI(this, AFLambdaS318S0000000_20.get$arr$(337));
    public final C0XC4 LJIIJ = C0XC3.LJI(this, AFLambdaS318S0000000_20.get$arr$(338));
    public final C0XC4 LJIIJJI = C0XC3.LJI(this, AFLambdaS318S0000000_20.get$arr$(336));
    public boolean LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public Matrix LJIILL;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BackgroundCell.class, "borderPaint", "getBorderPaint()Landroid/graphics/Paint;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(BackgroundCell.class, "mineBgPaint", "getMineBgPaint()Landroid/graphics/Paint;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(BackgroundCell.class, "officialBgPaint", "getOfficialBgPaint()Landroid/graphics/Paint;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(BackgroundCell.class, "highlightBgPaint", "getHighlightBgPaint()Landroid/graphics/Paint;", 0);
        Reflection.property1(propertyReference1Impl4);
        LJIILLIIL = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // X.C0XC3
    public final void LJIIIIZZ(Canvas canvas) {
        Shader shader;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        C848590XAo<Paint> c848590XAo = this.LJ;
        if (c848590XAo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("theme");
            c848590XAo = null;
        }
        float itemRadius = c848590XAo.LIZ.getItemRadius();
        if (this.LJIILIIL) {
            Matrix matrix = this.LJIILL;
            if (matrix != null && (shader = this.LJIIJ.getValue(this, LJIILLIIL[2]).getShader()) != null) {
                shader.setLocalMatrix(matrix);
            }
            canvas.drawRoundRect(this.LJII, itemRadius, itemRadius, this.LJIIJ.getValue(this, LJIILLIIL[2]));
            return;
        }
        if (this.LJIIL) {
            RectF rectF = this.LJII;
            C0XC4 c0xc4 = this.LJIIIIZZ;
            KProperty<?>[] kPropertyArr = LJIILLIIL;
            canvas.drawRoundRect(rectF, itemRadius, itemRadius, c0xc4.getValue(this, kPropertyArr[0]));
            if (!this.LJIILJJIL) {
                canvas.drawRoundRect(this.LJII, itemRadius, itemRadius, this.LJIIIZ.getValue(this, kPropertyArr[1]));
            }
        }
        if (!this.LJIILJJIL) {
            return;
        }
        canvas.drawRoundRect(this.LJII, itemRadius, itemRadius, this.LJIIJJI.getValue(this, LJIILLIIL[3]));
    }

    @Override // X.C0XC3
    public final void LJFF(int i, int i2) {
        super.LJFF(i, i2);
        this.LJII.set(0.0f, 0.0f, this.LIZIZ, this.LIZJ);
        if (this.LJIILIIL) {
            Matrix matrix = new Matrix();
            matrix.setScale(this.LJII.width(), this.LJII.height());
            this.LJIILL = matrix;
        }
    }
}
