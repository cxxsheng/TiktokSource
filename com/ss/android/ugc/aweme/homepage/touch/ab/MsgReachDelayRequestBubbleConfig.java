package com.ss.android.ugc.aweme.homepage.touch.ab;

import X.C966460b9F;
import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("aweme_homepage_reach_key_delay_request_bubble_config")
/* loaded from: classes17.dex */
public final class MsgReachDelayRequestBubbleConfig {
    public static final Lazy LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;

    public static boolean LIZIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        LIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS321S0000000_23.get$arr$(601));
        LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS321S0000000_23.get$arr$(598));
        LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS321S0000000_23.get$arr$(599));
        LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS321S0000000_23.get$arr$(600));
    }

    public static boolean LIZ(String str) {
        C966460b9F c966460b9F;
        Set<String> setLIZIZ;
        if (str == null || !LIZIZ() || (c966460b9F = (C966460b9F) LIZ.getValue()) == null || (setLIZIZ = c966460b9F.LIZIZ()) == null || !setLIZIZ.contains(str)) {
            return false;
        }
        return true;
    }
}
