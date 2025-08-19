package com.ss.ugc.live.barrage.barrage;

import X.C1607110roY;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public class StrokeTextBarrage extends TextBarrage {
    public static final /* synthetic */ KProperty[] LJJIJ;
    public final Lazy LJJIIJ;
    public final float LJJIIJZLJL;
    public final int LJJIIZ;
    public final int LJJIIZI;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(StrokeTextBarrage.class), "strokedTextPaint", "getStrokedTextPaint()Landroid/graphics/Paint;");
        Reflection.property1(propertyReference1Impl);
        LJJIJ = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.ugc.live.barrage.barrage.TextBarrage, com.ss.ugc.live.barrage.barrage.AbsBarrage
    public final Bitmap LJII() {
        return null;
    }

    @Override // com.ss.ugc.live.barrage.barrage.TextBarrage, com.ss.ugc.live.barrage.barrage.AbsBarrage
    public final void LJIIJ() {
        Lazy lazy = this.LJJIIJ;
        KProperty[] kPropertyArr = LJJIJ;
        LJIIZILJ((Paint) lazy.getValue());
    }

    @Override // com.ss.ugc.live.barrage.barrage.TextBarrage, com.ss.ugc.live.barrage.barrage.AbsBarrage
    public void LJI(Canvas canvas) {
        float f = 0;
        if (this.LJJIIJZLJL > f) {
            String str = this.LJIL;
            RectF rectF = this.LJFF;
            float f2 = rectF.left;
            float f3 = this.LJIJ;
            if (f3 <= f) {
                f3 = this.LJIIL.LIZIZ;
            }
            float f4 = f2 + f3;
            float f5 = (rectF.bottom - this.LJIJJ) + this.LJIIL.LIZJ;
            Lazy lazy = this.LJJIIJ;
            KProperty[] kPropertyArr = LJJIJ;
            canvas.drawText(str, f4, f5, (Paint) lazy.getValue());
        }
        super.LJI(canvas);
    }

    public StrokeTextBarrage(String str, final float f, int i, final Typeface typeface, float f2, final C1607110roY c1607110roY, float f3, int i2, int i3) {
        super(str, f, i, typeface, f2, c1607110roY);
        this.LJJIIJZLJL = f3;
        this.LJJIIZ = i2;
        this.LJJIIZI = i3;
        this.LJJIIJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<Paint>() { // from class: com.ss.ugc.live.barrage.barrage.StrokeTextBarrage$strokedTextPaint$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Paint invoke() {
                Paint paint = new Paint();
                paint.setTextSize(f);
                paint.setTypeface(typeface);
                paint.setTextAlign(Paint.Align.LEFT);
                paint.setAntiAlias(true);
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(this.this$0.LJJIIJZLJL);
                float f4 = 255;
                paint.setColor(Color.argb((int) (c1607110roY.LIZ * (Color.alpha(this.this$0.LJJIIZ) / f4)), Color.red(this.this$0.LJJIIZ), Color.green(this.this$0.LJJIIZ), Color.blue(this.this$0.LJJIIZ)));
                float f5 = this.this$0.LJJIIJZLJL;
                paint.setShadowLayer(f5, f5, f5, Color.argb((int) (c1607110roY.LIZ * (Color.alpha(r2.LJJIIZI) / f4)), Color.red(this.this$0.LJJIIZI), Color.green(this.this$0.LJJIIZI), Color.blue(this.this$0.LJJIIZI)));
                return paint;
            }
        });
    }
}
