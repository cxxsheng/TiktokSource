package com.ss.android.ugc.aweme.homepage.touch.utils;

import X.C2333321GFb;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;

@ABKey("ab_message_reach_badge_verify_process_reuse")
/* loaded from: classes47.dex */
public final class ABMessageReachBadgeVerifyProcessReuse {
    public static final ABMessageReachBadgeVerifyProcessReuse LIZ = new ABMessageReachBadgeVerifyProcessReuse();

    @Group(isDefault = true, value = "不开启")
    public static final C2333321GFb LIZIZ = new C2333321GFb(false, false, false, false, SetsKt__SetsKt.emptySet(), SetsKt__SetsKt.emptySet(), false, false, false);
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;

    public static C2333321GFb LIZ() {
        return (C2333321GFb) LJ.getValue();
    }

    public static boolean LIZIZ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    public static boolean LIZJ() {
        return ((Boolean) LIZLLL.getValue()).booleanValue();
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS348S0000000_50.get$arr$(348));
        LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS348S0000000_50.get$arr$(349));
        LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS348S0000000_50.get$arr$(347));
    }
}
