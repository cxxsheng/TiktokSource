package com.bytedance.component.lyric.model;

import X.AbstractC652820PcL;
import X.C1752906my;
import X.C442650HHg;
import X.C652980Pcb;
import X.InterfaceC1445140nbJ;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class LyricsDisplayConfig {
    public static final float LJIIZILJ = C1752906my.LIZ(C442650HHg.LIZ(), 240.0f);
    public Float LJIIIZ;
    public Function1<? super Paint, Unit> LJIILL;
    public Shader LJIILLIIL;
    public float LIZ = 9.0f;
    public float LIZIZ = 2.0f;
    public float LIZJ = 1.0f;
    public float LIZLLL = LJIIZILJ;
    public boolean LJ = true;
    public Paint.Align LJFF = Paint.Align.CENTER;
    public int LJI = 2;
    public AbstractC652820PcL LJII = C652980Pcb.LIZ(Paint.Align.CENTER, 2);
    public final Paint LJIIIIZZ = new Paint();
    public final Paint LJIIJ = new Paint();
    public final Paint LJIIJJI = new Paint();
    public final Paint LJIIL = new Paint();
    public int LJIILIIL = 3;
    public boolean LJIILJJIL = true;

    public final void LIZ() {
        AFLambdaS369S0000000_15 aFLambdaS369S0000000_15 = AFLambdaS369S0000000_15.get$arr$(268);
        LIZLLL(new ALambdaS899S0100000_15(aFLambdaS369S0000000_15, (Function1<? super InterfaceC1445140nbJ, Unit>) 732));
        LIZIZ(new ALambdaS899S0100000_15(aFLambdaS369S0000000_15, (Function1<? super InterfaceC1445140nbJ, Unit>) 733));
        LIZJ(new ALambdaS899S0100000_15(aFLambdaS369S0000000_15, (Function1<? super InterfaceC1445140nbJ, Unit>) 734));
        this.LJI = 2;
        LJ(Paint.Align.RIGHT, 2);
        this.LIZIZ = 8.0f;
        this.LJIIIZ = Float.valueOf(UtilityKotlinExtentionsKt.LJIIIZ(2.0f));
        this.LJ = true;
    }

    public final void LIZIZ(Function1 func) {
        Intrinsics.checkNotNullParameter(func, "func");
        func.invoke(this.LJIIJJI);
    }

    public final void LIZJ(Function1 func) {
        Intrinsics.checkNotNullParameter(func, "func");
        func.invoke(this.LJIIIIZZ);
    }

    public final void LIZLLL(Function1 func) {
        Intrinsics.checkNotNullParameter(func, "func");
        func.invoke(this.LJIIJ);
    }

    public final void LJFF(float f) {
        if (f > 0.0f) {
            this.LJ = false;
        }
        this.LIZLLL = f;
    }

    public final void LJ(Paint.Align align, int i) {
        Intrinsics.checkNotNullParameter(align, "align");
        this.LJFF = align;
        this.LJII = C652980Pcb.LIZ(align, i);
        this.LJIIJ.setTextAlign(this.LJFF);
        this.LJIIJJI.setTextAlign(this.LJFF);
        this.LJIIL.setTextAlign(this.LJFF);
        this.LJIIIIZZ.setTextAlign(this.LJFF);
    }

    public final void LJI(String str, String str2) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        Paint paint = this.LJIIJJI;
        if (TextUtils.isEmpty(str)) {
            str = "#FE4479";
        }
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        Paint paint2 = this.LJIIIIZZ;
        if (!TextUtils.isEmpty(str2)) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
        }
        paint2.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
    }
}
