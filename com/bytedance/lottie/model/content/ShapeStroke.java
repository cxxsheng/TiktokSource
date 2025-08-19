package com.bytedance.lottie.model.content;

import X.AbstractC2366631Hdq;
import X.AbstractC2367061HeX;
import X.C2366781He5;
import X.C2366811He8;
import X.C2366861HeD;
import X.C2368121HgF;
import X.InterfaceC2366131Hd2;
import X.InterfaceC2366391HdS;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import com.bytedance.lottie.LottieDrawable;
import java.util.List;

/* loaded from: classes49.dex */
public final class ShapeStroke implements InterfaceC2366131Hd2 {
    public final String LIZ;
    public final C2366781He5 LIZIZ;
    public final List<C2366781He5> LIZJ;
    public final C2366861HeD LIZLLL;
    public final C2366811He8 LJ;
    public final C2366781He5 LJFF;
    public final LineCapType LJI;
    public final LineJoinType LJII;
    public final float LJIIIIZZ;

    public enum LineCapType {
        Butt,
        Round,
        Unknown;

        public Paint.Cap toPaintCap() {
            int i = C2368121HgF.LIZ[ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return Paint.Cap.SQUARE;
                }
                return Paint.Cap.ROUND;
            }
            return Paint.Cap.BUTT;
        }
    }

    public enum LineJoinType {
        Miter,
        Round,
        Bevel;

        public Paint.Join toPaintJoin() {
            int i = C2368121HgF.LIZIZ[ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return Paint.Join.ROUND;
                }
                return Paint.Join.MITER;
            }
            return Paint.Join.BEVEL;
        }
    }

    @Override // X.InterfaceC2366131Hd2
    public final InterfaceC2366391HdS LIZ(final LottieDrawable lottieDrawable, final AbstractC2366631Hdq abstractC2366631Hdq) {
        return new AbstractC2367061HeX(lottieDrawable, abstractC2366631Hdq, this) { // from class: X.1Hf4
            public final AbstractC2366631Hdq LJIILJJIL;
            public final String LJIILL;
            public final C2366851HeC LJIILLIIL;
            public C2367171Hei LJIIZILJ;

            @Override // X.InterfaceC2366391HdS
            public final String getName() {
                return this.LJIILL;
            }

            @Override // X.AbstractC2367061HeX, X.InterfaceC2366301HdJ
            public final <T> void LIZ(T t2, C2367701HfZ<T> c2367701HfZ) {
                super.LIZ(t2, c2367701HfZ);
                if (t2 == InterfaceC2366421HdV.LIZIZ) {
                    LJIIIIZZ(c2367701HfZ);
                    return;
                }
                if (t2 != InterfaceC2366421HdV.LJJ) {
                    return;
                }
                if (c2367701HfZ == null) {
                    this.LJIIZILJ = null;
                    return;
                }
                C2367171Hei c2367171Hei = new C2367171Hei(c2367701HfZ);
                this.LJIIZILJ = c2367171Hei;
                c2367171Hei.LIZ(this);
                this.LJIILJJIL.LIZJ(this.LJIILLIIL);
            }

            {
                Paint.Cap paintCap = this.LJI.toPaintCap();
                Paint.Join paintJoin = this.LJII.toPaintJoin();
                float f = this.LJIIIIZZ;
                C2366811He8 c2366811He8 = this.LJ;
                C2366781He5 c2366781He5 = this.LJFF;
                List<C2366781He5> list = this.LIZJ;
                C2366781He5 c2366781He52 = this.LIZIZ;
                this.LJIILJJIL = abstractC2366631Hdq;
                this.LJIILL = this.LIZ;
                AbstractC2367101Heb<Integer, Integer> abstractC2367101HebLIZ = this.LIZLLL.LIZ();
                this.LJIILLIIL = (C2366851HeC) abstractC2367101HebLIZ;
                abstractC2367101HebLIZ.LIZ(this);
                abstractC2366631Hdq.LIZJ(abstractC2367101HebLIZ);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC2367061HeX, X.InterfaceC2366551Hdi
            public final void draw(Canvas canvas, Matrix matrix, int i) {
                this.LJIIIIZZ.setColor(LJ().intValue());
                C2367171Hei c2367171Hei = this.LJIIZILJ;
                if (c2367171Hei != null) {
                    this.LJIIIIZZ.setColorFilter((ColorFilter) c2367171Hei.LJ());
                }
                super.draw(canvas, matrix, i);
            }
        };
    }

    public ShapeStroke(String str, C2366781He5 c2366781He5, List<C2366781He5> list, C2366861HeD c2366861HeD, C2366811He8 c2366811He8, C2366781He5 c2366781He52, LineCapType lineCapType, LineJoinType lineJoinType, float f) {
        this.LIZ = str;
        this.LIZIZ = c2366781He5;
        this.LIZJ = list;
        this.LIZLLL = c2366861HeD;
        this.LJ = c2366811He8;
        this.LJFF = c2366781He52;
        this.LJI = lineCapType;
        this.LJII = lineJoinType;
        this.LJIIIIZZ = f;
    }
}
