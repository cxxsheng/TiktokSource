package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("aigc_fix_clear_effect_cache_bug")
/* loaded from: classes2.dex */
public final class AigcFixClearEffectCacheError {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(428));

    public static final boolean LIZIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static boolean LIZ() {
        if (AigcRefactorMultiModeEnable.LIZ()) {
            return AigcRefactorMultiModeEnable.LIZ();
        }
        if (AigcUgcFusionMainConfig.LIZ() && ((Boolean) AigcFixClearEffectCacheErrorNonMultiMode.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
