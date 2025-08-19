package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

@ABKey("im_format_fps_opt")
/* loaded from: classes32.dex */
public final class IMFormatFpsOptExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(485));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(483));
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final boolean LJ;
    public static final Lazy LJFF;

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public static boolean LIZIZ() {
        if ((LIZ() & 2) == 2) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    public static boolean LIZLLL() {
        if ((LIZ() & 1) == 1) {
            return true;
        }
        return false;
    }

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(482));
        LIZJ = lazy;
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(484));
        LJ = ((Boolean) lazy.getValue()).booleanValue();
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(481));
    }
}
