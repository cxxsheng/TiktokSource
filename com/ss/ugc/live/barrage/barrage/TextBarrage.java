package com.ss.ugc.live.barrage.barrage;

import X.C1607110roY;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public class TextBarrage extends AbsBarrage {
    public static final /* synthetic */ KProperty[] LJJIII;
    public int LJIILLIIL;
    public int LJIIZILJ;
    public float LJIJ;
    public final Lazy LJIJI;
    public int LJIJJ;
    public final Rect LJIJJLI;
    public final String LJIL;
    public final float LJJ;
    public final int LJJI;
    public final Typeface LJJIFFI;
    public final float LJJII;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TextBarrage.class), "textPaint", "getTextPaint()Landroid/graphics/Paint;");
        Reflection.property1(propertyReference1Impl);
        LJJIII = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.ugc.live.barrage.barrage.AbsBarrage
    public Bitmap LJII() {
        return null;
    }

    public final Paint LJIILLIIL() {
        Lazy lazy = this.LJIJI;
        KProperty[] kPropertyArr = LJJIII;
        return (Paint) lazy.getValue();
    }

    @Override // com.ss.ugc.live.barrage.barrage.AbsBarrage
    public void LJIIJ() {
        LJIIZILJ(LJIILLIIL());
    }

    @Override // com.ss.ugc.live.barrage.barrage.AbsBarrage
    public void LJI(Canvas canvas) {
        String str = this.LJIL;
        RectF rectF = this.LJFF;
        float f = rectF.left;
        float f2 = this.LJIJ;
        if (f2 <= 0) {
            f2 = this.LJIIL.LIZIZ;
        }
        canvas.drawText(str, f + f2, (rectF.bottom - this.LJIJJ) + this.LJIIL.LIZJ, LJIILLIIL());
    }

    public final void LJIIZILJ(Paint paint) {
        Rect rect = this.LJIJJLI;
        String str = this.LJIL;
        paint.getTextBounds(str, 0, str.length(), rect);
        Rect rect2 = this.LJIJJLI;
        this.LJIJJ = rect2.bottom;
        this.LJIILLIIL = rect2.width();
        this.LJIIZILJ = this.LJIJJLI.height();
        float f = 2;
        LJIILJJIL(Math.max(this.LJIILLIIL, this.LJJII), this.LJIIZILJ + (this.LJIIL.LIZJ * f));
        if (this.LJFF.width() == this.LJJII + (this.LJIIL.LIZIZ * 2)) {
            this.LJIJ = (this.LJFF.width() - this.LJIILLIIL) / f;
        }
        this.LIZIZ = true;
        int length = this.LJIL.length();
        if (6 <= length && 10 >= length) {
            return;
        }
        this.LJIL.length();
    }

    public TextBarrage(String str, float f, int i, Typeface typeface, float f2, C1607110roY c1607110roY) {
        super(c1607110roY);
        this.LJIL = str;
        this.LJJ = f;
        this.LJJI = i;
        this.LJJIFFI = typeface;
        this.LJJII = f2;
        this.LJIJ = -1.0f;
        this.LJIJI = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS557S0200000_32(this, c1607110roY, 78));
        this.LJIJJLI = new Rect();
    }
}
