package com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.business;

import X.C848720XBb;
import X.C848740XBd;
import android.graphics.Matrix;
import com.bytedance.skity.graphics.Canvas;
import com.bytedance.skity.graphics.Paint;
import com.bytedance.skity.graphics.Path;
import com.bytedance.skity.graphics.Style;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes14.dex */
public final class DiggCell extends C848720XBb {
    public static final /* synthetic */ KProperty<Object>[] LJIILL;
    public Path LJII = new Path();
    public final Matrix LJIIIIZZ = new Matrix();
    public int LJIIIZ = 2;
    public int LJIIJ = 1;
    public final C848740XBd LJIIJJI = C848720XBb.LJI(new ALambdaS851S0100000_20(this, 378));
    public final C848740XBd LJIIL = C848720XBb.LJI(new ALambdaS851S0100000_20(this, 377));
    public boolean LJIILIIL = true;
    public boolean LJIILJJIL;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(DiggCell.class, "strokePaint", "getStrokePaint()Lcom/bytedance/skity/graphics/Paint;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(DiggCell.class, "solidPaint", "getSolidPaint()Lcom/bytedance/skity/graphics/Paint;", 0);
        Reflection.property1(propertyReference1Impl2);
        LJIILL = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00fb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e1 A[PHI: r17
      0x00e1: PHI (r17v4 boolean) = (r17v1 boolean), (r17v3 boolean), (r17v1 boolean), (r17v1 boolean) binds: [B:39:0x00de, B:49:0x00f2, B:45:0x00e9, B:46:0x00eb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0133 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00e5 A[SYNTHETIC] */
    @Override // X.C848720XBb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.business.DiggCell.LIZ():void");
    }

    @Override // X.C848720XBb
    public final void LJIIIIZZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!this.LJIILJJIL) {
            return;
        }
        float f = LIZLLL().LJI;
        float f2 = LIZLLL().LJII;
        int iSave = canvas.save();
        canvas.translate(f, f2);
        if (this.LJIILIIL) {
            Path path = this.LJII;
            Object objClone = this.LJIIJJI.getValue(this, LJIILL[0]).clone();
            Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type com.bytedance.skity.graphics.Paint");
            Paint paint = (Paint) objClone;
            paint.setStyle(Style.Stroke);
            canvas.drawPath(path, paint);
        }
        Path path2 = this.LJII;
        Object objClone2 = this.LJIIL.getValue(this, LJIILL[1]).clone();
        Intrinsics.checkNotNull(objClone2, "null cannot be cast to non-null type com.bytedance.skity.graphics.Paint");
        Paint paint2 = (Paint) objClone2;
        paint2.setStyle(Style.Fill);
        canvas.drawPath(path2, paint2);
        canvas.restoreToCount(iSave);
    }

    @Override // X.C848720XBb
    public final void LJFF(int i, int i2) {
        super.LJFF(i, i2);
    }
}
