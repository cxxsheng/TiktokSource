package com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.business;

import X.C0XBO;
import X.C848720XBb;
import X.C848740XBd;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.skity.graphics.Canvas;
import com.bytedance.skity.graphics.Paint;
import com.bytedance.skity.text.LineMetrics;
import com.bytedance.skity.text.TextLine;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuSkityTextLineRasterCache;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* loaded from: classes14.dex */
public final class AuthorTagCell extends C848720XBb {
    public static final /* synthetic */ KProperty<Object>[] LJIILIIL;
    public static final int LJIILJJIL;
    public static final int LJIILL;
    public final C848740XBd LJII = C848720XBb.LJI(AFLambdaS318S0000000_20.get$arr$(349));
    public final C848740XBd LJIIIIZZ = C848720XBb.LJI(AFLambdaS318S0000000_20.get$arr$(348));
    public final RectF LJIIIZ = new RectF();
    public final PointF LJIIJ = new PointF();
    public float LJIIJJI;
    public TextLine LJIIL;

    @Override // X.C848720XBb
    public final void LIZ() {
    }

    public final TextLine LJIIJ() {
        if (this.LJIIL == null) {
            C0XBO c0xbo = TextLine.Companion;
            Paint value = this.LJII.getValue(this, LJIILIIL[0]);
            c0xbo.getClass();
            this.LJIIL = C0XBO.LIZ("作者", value, null);
        }
        return this.LJIIL;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AuthorTagCell.class, "textPaint", "getTextPaint()Lcom/bytedance/skity/graphics/Paint;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AuthorTagCell.class, "backgroundPaint", "getBackgroundPaint()Lcom/bytedance/skity/graphics/Paint;", 0);
        Reflection.property1(propertyReference1Impl2);
        LJIILIIL = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        LJIILJJIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LJIILL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // X.C848720XBb
    public final void LJIIIIZZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        RectF rectF = this.LJIIIZ;
        float f = this.LJIIJJI;
        C848740XBd c848740XBd = this.LJIIIIZZ;
        KProperty<?>[] kPropertyArr = LJIILIIL;
        canvas.drawRoundRect(rectF, f, f, c848740XBd.getValue(this, kPropertyArr[1]));
        TextLine textLineLJIIJ = LJIIJ();
        if (textLineLJIIJ != null) {
            PointF pointF = this.LJIIJ;
            textLineLJIIJ.draw(canvas, pointF.x, pointF.y, this.LJII.getValue(this, kPropertyArr[0]), DanmakuSkityTextLineRasterCache.LIZ());
        }
    }

    @Override // X.C848720XBb
    public final void LJFF(int i, int i2) {
        float baseline;
        float width;
        float height;
        LineMetrics metrics;
        TextLine textLineLJIIJ = LJIIJ();
        if (textLineLJIIJ != null && (metrics = textLineLJIIJ.getMetrics()) != null) {
            baseline = metrics.getBaseline();
        } else {
            baseline = 0.0f;
        }
        int i3 = LJIILJJIL;
        int i4 = LJIILL;
        this.LJIIJ.set(new PointF(i3 / 2.0f, (i4 / 2.0f) + baseline));
        TextLine textLineLJIIJ2 = LJIIJ();
        if (textLineLJIIJ2 != null) {
            width = textLineLJIIJ2.getWidth();
        } else {
            width = 0.0f;
        }
        TextLine textLineLJIIJ3 = LJIIJ();
        if (textLineLJIIJ3 != null) {
            height = textLineLJIIJ3.getHeight();
        } else {
            height = 0.0f;
        }
        this.LJIIIZ.set(new RectF(0.0f, 0.0f, i3 + width, i4 + height));
        this.LJIIJJI = this.LJIIIZ.height() / 2.0f;
        this.LIZIZ = ((int) width) + i3;
        this.LIZJ = ((int) height) + i4;
    }
}
