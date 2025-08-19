package com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal.business;

import X.C0XC3;
import X.C0XC4;
import X.C0XCL;
import X.C848560XAl;
import X.C848590XAo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.bytedance.common.ultra.danmaku.DanmakuConfig;
import com.bytedance.common.ultra.danmaku.cache.SimpleBitmapProviderImpl;
import com.bytedance.common.ultra.danmaku.theme.IDanmakuTheme;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes14.dex */
public final class DiggCountTextCell extends C0XC3 {
    public static final /* synthetic */ KProperty<Object>[] LJIJ;
    public int LJII = 1;
    public final C0XC4 LJIIIIZZ;
    public final C0XC4 LJIIIZ;
    public final C0XC4 LJIIJ;
    public volatile Bitmap LJIIJJI;
    public volatile C0XCL LJIIL;
    public final SimpleBitmapProviderImpl LJIILIIL;
    public String LJIILJJIL;
    public boolean LJIILL;
    public volatile C848590XAo<Paint> LJIILLIIL;
    public volatile DanmakuConfig LJIIZILJ;

    public final Paint LJIIJ() {
        return this.LJIIIZ.getValue(this, LJIJ[1]);
    }

    @Override // X.C0XC3
    public final void LJII() {
        Bitmap bitmap;
        C0XCL c0xcl = this.LJIIL;
        if (c0xcl != null && (bitmap = this.LJIIJJI) != null) {
            this.LJIIL = null;
            this.LJIIJJI = null;
            this.LJIILIIL.recycle(c0xcl, bitmap);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(DiggCountTextCell.class, "strokePaint", "getStrokePaint()Landroid/graphics/Paint;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(DiggCountTextCell.class, "fillPaint", "getFillPaint()Landroid/graphics/Paint;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(DiggCountTextCell.class, "alphaPaint", "getAlphaPaint()Landroid/graphics/Paint;", 0);
        Reflection.property1(propertyReference1Impl3);
        LJIJ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public DiggCountTextCell() {
        ALambdaS851S0100000_20 aLambdaS851S0100000_20 = new ALambdaS851S0100000_20(this, 376);
        AFLambdaS318S0000000_20 keyProvider = AFLambdaS318S0000000_20.get$arr$(344);
        Intrinsics.checkNotNullParameter(keyProvider, "keyProvider");
        this.LJIIIIZZ = new C0XC4(aLambdaS851S0100000_20, keyProvider);
        this.LJIIIZ = new C0XC4(new ALambdaS851S0100000_20(this, 374), new ALambdaS851S0100000_20(this, 375));
        this.LJIIJ = C0XC3.LJI(this, AFLambdaS318S0000000_20.get$arr$(343));
        this.LJIILIIL = SimpleBitmapProviderImpl.INSTANCE;
        this.LJIILJJIL = "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c1  */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0XCL, com.bytedance.common.ultra.danmaku.render.elements.cache.ICacheKey] */
    @Override // X.C0XC3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r10 = this;
            X.0XCL r2 = r10.LJIIL
            r0 = 0
            if (r2 == 0) goto L12
            android.graphics.Bitmap r1 = r10.LJIIJJI
            if (r1 == 0) goto L12
            r10.LJIIL = r0
            r10.LJIIJJI = r0
            com.bytedance.common.ultra.danmaku.cache.SimpleBitmapProviderImpl r0 = r10.LJIILIIL
            r0.recycle(r2, r1)
        L12:
            X.0XCL r3 = new X.0XCL
            java.lang.String r2 = r10.LJIILJJIL
            X.0XC4 r1 = r10.LJIIIIZZ
            kotlin.reflect.KProperty<java.lang.Object>[] r9 = com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal.business.DiggCountTextCell.LJIJ
            r7 = 0
            r0 = r9[r7]
            android.graphics.Paint r1 = r1.getValue(r10, r0)
            android.graphics.Paint r0 = r10.LJIIJ()
            r3.<init>(r2, r1, r0)
            r10.LJIIL = r3
            int r5 = r10.LIZIZ
            int r4 = r10.LIZJ
            if (r5 <= 0) goto Ld3
            if (r4 <= 0) goto Ld3
            com.bytedance.common.ultra.danmaku.cache.SimpleBitmapProviderImpl r0 = r10.LJIILIIL
            android.graphics.Bitmap r1 = r0.obtainSame(r3)
            if (r1 == 0) goto L43
            boolean r0 = r1.isRecycled()
            if (r0 != 0) goto L43
            r10.LJIIJJI = r1
            return
        L43:
            com.bytedance.common.ultra.danmaku.cache.SimpleBitmapProviderImpl r1 = r10.LJIILIIL
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r2 = r1.obtainReuse(r5, r4, r0)
            if (r2 == 0) goto Lc1
            boolean r0 = r2.isRecycled()
            if (r0 != 0) goto Lc1
            android.graphics.Canvas r1 = new android.graphics.Canvas
            r1.<init>(r2)
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.CLEAR
            r1.drawColor(r7, r0)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r2)
            if (r0 == 0) goto Lc1
        L63:
            java.lang.Object r6 = r0.getFirst()
            android.graphics.Canvas r6 = (android.graphics.Canvas) r6
            java.lang.Object r5 = r0.getSecond()
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
            boolean r0 = r10.LJIILL
            r4 = 0
            if (r0 == 0) goto L90
            java.lang.String r2 = r10.LJIILJJIL
            android.graphics.Paint r0 = r10.LJIIJ()
            android.graphics.Paint$FontMetrics r0 = r0.getFontMetrics()
            float r0 = r0.ascent
            float r1 = -r0
            android.graphics.Paint r0 = r10.LJIIJ()
            r6.drawText(r2, r4, r1, r0)
        L88:
            r10.LJIIJJI = r5
            com.bytedance.common.ultra.danmaku.cache.SimpleBitmapProviderImpl r0 = r10.LJIILIIL
            r0.saveSame(r3, r5)
            return
        L90:
            java.lang.String r8 = r10.LJIILJJIL
            X.0XC4 r1 = r10.LJIIIIZZ
            r0 = r9[r7]
            android.graphics.Paint r0 = r1.getValue(r10, r0)
            android.graphics.Paint$FontMetrics r0 = r0.getFontMetrics()
            float r0 = r0.ascent
            float r2 = -r0
            X.0XC4 r1 = r10.LJIIIIZZ
            r0 = r9[r7]
            android.graphics.Paint r0 = r1.getValue(r10, r0)
            r6.drawText(r8, r4, r2, r0)
            java.lang.String r2 = r10.LJIILJJIL
            android.graphics.Paint r0 = r10.LJIIJ()
            android.graphics.Paint$FontMetrics r0 = r0.getFontMetrics()
            float r0 = r0.ascent
            float r1 = -r0
            android.graphics.Paint r0 = r10.LJIIJ()
            r6.drawText(r2, r4, r1, r0)
            goto L88
        Lc1:
            com.bytedance.common.ultra.danmaku.cache.SimpleBitmapProviderImpl r1 = r10.LJIILIIL
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r1 = r1.obtainNew(r5, r4, r0)
            android.graphics.Canvas r0 = new android.graphics.Canvas
            r0.<init>(r1)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            goto L63
        Ld3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal.business.DiggCountTextCell.LIZ():void");
    }

    @Override // X.C0XC3
    public final void LJIIIIZZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Bitmap bitmap = this.LJIIJJI;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.LJIIJ.getValue(this, LJIJ[2]));
        }
    }

    @Override // X.C0XC3
    public final void LJIIIZ(C848590XAo<Paint> theme) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        super.LJIIIZ(theme);
        if (Intrinsics.areEqual(theme.LIZ, this.LJIIZILJ)) {
            return;
        }
        this.LJIIZILJ = theme.LIZ;
        C848560XAl c848560XAl = C848560XAl.LJ;
        this.LJIILLIIL = C848560XAl.LJ.LIZ(theme.LIZ, IDanmakuTheme.Mode.Light);
    }

    @Override // X.C0XC3
    public final void LJFF(int i, int i2) {
        super.LJFF(i, i2);
        Paint.FontMetrics fontMetrics = LJIIJ().getFontMetrics();
        this.LIZJ = Math.max((int) (fontMetrics.bottom - fontMetrics.ascent), 1);
        this.LIZIZ = Math.max((int) LJIIJ().measureText("三个字"), 1);
    }
}
