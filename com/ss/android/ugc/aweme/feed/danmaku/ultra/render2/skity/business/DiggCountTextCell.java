package com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.business;

import X.C0XBO;
import X.C848720XBb;
import X.C848740XBd;
import com.bytedance.skity.graphics.Canvas;
import com.bytedance.skity.graphics.Paint;
import com.bytedance.skity.text.TextLine;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuSkityTextLineRasterCache;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes14.dex */
public final class DiggCountTextCell extends C848720XBb {
    public static final /* synthetic */ KProperty<Object>[] LJIILIIL;
    public static TextLine LJIILJJIL;
    public static float LJIILL;
    public int LJII = 1;
    public final C848740XBd LJIIIIZZ;
    public TextLine LJIIIZ;
    public float LJIIJ;
    public String LJIIJJI;
    public boolean LJIIL;

    public final Paint LJIIJ() {
        return this.LJIIIIZZ.getValue(this, LJIILIIL[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(DiggCountTextCell.class, "strokePaint", "getStrokePaint()Lcom/bytedance/skity/graphics/Paint;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(DiggCountTextCell.class, "fillPaint", "getFillPaint()Lcom/bytedance/skity/graphics/Paint;", 0);
        Reflection.property1(propertyReference1Impl2);
        LJIILIIL = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public DiggCountTextCell() {
        C848720XBb.LJI(AFLambdaS318S0000000_20.get$arr$(356));
        this.LJIIIIZZ = C848720XBb.LJI(new ALambdaS851S0100000_20(this, 379));
        this.LJIIJJI = "";
    }

    @Override // X.C848720XBb
    public final void LJIIIIZZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.LJIIIZ == null) {
            return;
        }
        if (this.LJIIJ != LJIIJ().getTextSize()) {
            C0XBO c0xbo = TextLine.Companion;
            String str = this.LJIIJJI;
            Paint paintLJIIJ = LJIIJ();
            c0xbo.getClass();
            this.LJIIIZ = C0XBO.LIZ(str, paintLJIIJ, null);
            this.LJIIJ = LJIIJ().getTextSize();
        }
        float baseline = 0.0f;
        if (this.LJIIL) {
            TextLine textLine = this.LJIIIZ;
            if (textLine != null) {
                baseline = textLine.getBaseline();
            }
            TextLine textLine2 = this.LJIIIZ;
            if (textLine2 != null) {
                textLine2.draw(canvas, 0.0f, baseline, LJIIJ(), DanmakuSkityTextLineRasterCache.LIZ());
                return;
            }
            return;
        }
        TextLine textLine3 = this.LJIIIZ;
        if (textLine3 != null) {
            baseline = textLine3.getBaseline();
        }
        TextLine textLine4 = this.LJIIIZ;
        if (textLine4 == null) {
            return;
        }
        textLine4.draw(canvas, 0.0f, baseline, LJIIJ(), DanmakuSkityTextLineRasterCache.LIZ());
    }

    @Override // X.C848720XBb
    public final void LJFF(int i, int i2) {
        int height;
        super.LJFF(i, i2);
        int width = 0;
        if (LJIILJJIL == null || LJIILL != LJIIJ().getTextSize()) {
            C0XBO c0xbo = TextLine.Companion;
            Paint paintLJIIJ = LJIIJ();
            c0xbo.getClass();
            LJIILJJIL = C0XBO.LIZ("三个字", paintLJIIJ, null);
            LJIILL = LJIIJ().getTextSize();
        }
        TextLine textLine = LJIILJJIL;
        if (textLine != null) {
            height = (int) textLine.getHeight();
        } else {
            height = 0;
        }
        TextLine textLine2 = LJIILJJIL;
        if (textLine2 != null) {
            width = (int) textLine2.getWidth();
        }
        this.LIZJ = Math.max(height, 1);
        this.LIZIZ = Math.max(width, 1);
    }
}
