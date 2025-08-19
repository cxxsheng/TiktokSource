package com.ss.android.ugc.aweme.tools.infini.toolbar.guide;

import X.C425570Gfg;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

/* loaded from: classes11.dex */
public final class IMShareMsgGuideManger {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(673));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(674));
    public static C425570Gfg LIZJ;

    public static boolean LIZ(boolean z) {
        if (z) {
            return ((Keva) LIZIZ.getValue()).getBoolean("key_show", false);
        }
        return ((Keva) LIZ.getValue()).getBoolean("key_show", false);
    }
}
