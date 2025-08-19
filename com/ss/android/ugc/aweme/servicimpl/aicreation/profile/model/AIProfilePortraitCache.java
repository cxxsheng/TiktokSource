package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

/* loaded from: classes2.dex */
public final class AIProfilePortraitCache {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(499));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(497));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(498));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(496));

    public static List LIZIZ() {
        return (List) LIZIZ.getValue();
    }

    public static List LIZJ() {
        return (List) LIZ.getValue();
    }

    public static void LIZ() {
        LIZIZ().clear();
        LIZJ().clear();
        ((List) LIZJ.getValue()).clear();
        ((List) LIZLLL.getValue()).clear();
    }
}
