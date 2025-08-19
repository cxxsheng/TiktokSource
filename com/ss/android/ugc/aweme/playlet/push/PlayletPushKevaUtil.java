package com.ss.android.ugc.aweme.playlet.push;

import X.C1B2U;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

/* loaded from: classes42.dex */
public final class PlayletPushKevaUtil {
    public static final int LIZ;
    public static final int LIZIZ;
    public static final int LIZJ;
    public static final Lazy LIZLLL;

    public static Keva LIZ() {
        return (Keva) LIZLLL.getValue();
    }

    static {
        Lazy lazy = PlayletCustomPushSetting.LIZIZ;
        LIZ = ((C1B2U) lazy.getValue()).LIZIZ();
        LIZIZ = ((C1B2U) lazy.getValue()).LIZ();
        LIZJ = ((C1B2U) lazy.getValue()).LIZJ();
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(532));
    }
}
