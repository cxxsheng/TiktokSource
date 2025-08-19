package com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal.business;

import X.C0XC3;
import X.C0XC4;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* loaded from: classes14.dex */
public final class AuthorTagCell extends C0XC3 {
    public static final /* synthetic */ KProperty<Object>[] LJIIL;
    public static final int LJIILIIL;
    public static final int LJIILJJIL;
    public final C0XC4 LJII = C0XC3.LJI(this, AFLambdaS318S0000000_20.get$arr$(334));
    public final C0XC4 LJIIIIZZ = C0XC3.LJI(this, AFLambdaS318S0000000_20.get$arr$(333));
    public final RectF LJIIIZ = new RectF();
    public final PointF LJIIJ = new PointF();
    public float LJIIJJI;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AuthorTagCell.class, "textPaint", "getTextPaint()Landroid/graphics/Paint;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AuthorTagCell.class, "backgroundPaint", "getBackgroundPaint()Landroid/graphics/Paint;", 0);
        Reflection.property1(propertyReference1Impl2);
        LJIIL = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        LJIILIIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LJIILJJIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // X.C0XC3
    public final void LJIIIIZZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        RectF rectF = this.LJIIIZ;
        float f = this.LJIIJJI;
        C0XC4 c0xc4 = this.LJIIIIZZ;
        KProperty<?>[] kPropertyArr = LJIIL;
        canvas.drawRoundRect(rectF, f, f, c0xc4.getValue(this, kPropertyArr[1]));
        PointF pointF = this.LJIIJ;
        canvas.drawText("作者", pointF.x, pointF.y, this.LJII.getValue(this, kPropertyArr[0]));
    }

    @Override // X.C0XC3
    public final void LJFF(int i, int i2) {
        C0XC4 c0xc4 = this.LJII;
        KProperty<?>[] kPropertyArr = LJIIL;
        float f = -c0xc4.getValue(this, kPropertyArr[0]).getFontMetrics().ascent;
        int i3 = LJIILIIL;
        int i4 = LJIILJJIL;
        this.LJIIJ.set(new PointF(i3 / 2.0f, (i4 / 2.0f) + f));
        int iMeasureText = (int) this.LJII.getValue(this, kPropertyArr[0]).measureText("作者");
        Paint.FontMetricsInt fontMetricsInt = this.LJII.getValue(this, kPropertyArr[0]).getFontMetricsInt();
        int i5 = iMeasureText + i3;
        int i6 = (fontMetricsInt.bottom - fontMetricsInt.ascent) + i4;
        this.LJIIIZ.set(new RectF(0.0f, 0.0f, i5, i6));
        this.LJIIJJI = this.LJIIIZ.height() / 2.0f;
        this.LIZIZ = i5;
        this.LIZJ = i6;
    }
}
