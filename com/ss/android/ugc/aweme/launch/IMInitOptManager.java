package com.ss.android.ugc.aweme.launch;

import android.util.ArrayMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class IMInitOptManager {
    public static final IMInitOptManager LIZ = new IMInitOptManager();
    public static final ArrayMap<Integer, Boolean> LIZIZ = new ArrayMap<>();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(973));

    public static final DelayWorkManager LIZ() {
        return (DelayWorkManager) LIZJ.getValue();
    }
}
