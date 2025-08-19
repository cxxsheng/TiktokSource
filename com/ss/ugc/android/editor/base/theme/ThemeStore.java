package com.ss.ugc.android.editor.base.theme;

import X.C0SNN;
import X.C0SU0;
import X.C0SUE;
import X.C0SW2;
import X.C723210SIi;
import X.C726010STc;
import X.C726410SUq;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.ugc.android.editor.base.EditorSDK;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ThemeStore {
    public static final C0SUE LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;

    public static Integer LIZJ() {
        Integer num = LJIIJ().LJIILJJIL;
        if (num != null) {
            Intrinsics.checkNotNull(num);
            return num;
        }
        return null;
    }

    public static C0SNN LJIIIIZZ() {
        return (C0SNN) LIZIZ.getValue();
    }

    public static C726410SUq LJIIIZ() {
        return ((C0SU0) LIZJ.getValue()).LIZJ;
    }

    public static C726010STc LJIIJ() {
        return (C726010STc) LJ.getValue();
    }

    public static Integer LIZ() {
        Integer num = LJIIJ().LJJ;
        if (num != null) {
            Intrinsics.checkNotNull(num);
            return Integer.valueOf(C0SW2.LIZ(num.intValue()));
        }
        return null;
    }

    public static Integer LIZIZ() {
        Integer num = LJIIJ().LJJI;
        if (num != null) {
            Intrinsics.checkNotNull(num);
            return Integer.valueOf(C0SW2.LIZ(num.intValue()));
        }
        return null;
    }

    public static Integer LIZLLL() {
        Integer num = LJIIJ().LJJIFFI;
        if (num != null) {
            Intrinsics.checkNotNull(num);
            return Integer.valueOf(C0SW2.LIZ(num.intValue()));
        }
        return null;
    }

    public static Integer LJ() {
        Integer num = LJIIJ().LJJII;
        if (num != null) {
            Intrinsics.checkNotNull(num);
            return Integer.valueOf(C0SW2.LIZ(num.intValue()));
        }
        return null;
    }

    public static Integer LJFF() {
        Integer num = LJIIJ().LJJIIJ;
        if (num != null) {
            Intrinsics.checkNotNull(num);
            return Integer.valueOf(C0SW2.LIZ(num.intValue()));
        }
        return null;
    }

    public static Integer LJI() {
        Integer num = LJIIJ().LJJIIJZLJL;
        if (num != null) {
            Intrinsics.checkNotNull(num);
            return Integer.valueOf(C0SW2.LIZ(num.intValue()));
        }
        return null;
    }

    public static Integer LJII() {
        Integer num = LJIIJ().LJJIII;
        if (num != null) {
            Intrinsics.checkNotNull(num);
            return Integer.valueOf(C0SW2.LIZ(num.intValue()));
        }
        return null;
    }

    static {
        Lazy<EditorSDK> lazy = EditorSDK.LIZLLL;
        LIZ = C723210SIi.LIZ().LIZ().LJFF;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(435));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(434));
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(436));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(437));
    }

    public static void LJIIJJI(View target) {
        Intrinsics.checkNotNullParameter(target, "target");
        C726010STc c726010STcLJIIJ = LJIIJ();
        if (c726010STcLJIIJ.LJIJJLI != null) {
            ViewGroup.LayoutParams layoutParams = target.getLayoutParams();
            Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
            Intrinsics.checkNotNull(c726010STcLJIIJ.LJIJJLI);
            layoutParams.height = C0SW2.LIZ(r0.intValue());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(target, layoutParams);
        }
    }
}
