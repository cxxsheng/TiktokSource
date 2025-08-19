package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;

@ABKey("tools_storage_clean_config_m")
/* loaded from: classes35.dex */
public final class CleanToolsStorageConfigM {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(484));
    public static final long LIZIZ;

    static {
        long jIntValue = ((Number) r0.getValue()).intValue() * 24;
        long j = 60;
        LIZIZ = jIntValue * j * j * 1000;
    }
}
