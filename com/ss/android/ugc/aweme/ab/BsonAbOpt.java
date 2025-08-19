package com.ss.android.ugc.aweme.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("bson_ab_config_v3_opt")
/* loaded from: classes21.dex */
public final class BsonAbOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(381));

    @JvmStatic
    public static final void LIZ() {
        Keva.getRepo("ab_repo_cold_boot").storeInt("bson_ab_config_v4_opt_key", ABManager.getInstance().getIntValue(true, "bson_ab_config_v3_opt", 31744, 0));
        Lazy lazy = BsonReflexCacheOpt.LIZ;
        Keva.getRepo("ab_repo_cold_boot").storeInt("bson_reflex_cache_opt_key", ABManager.getInstance().getIntValue(true, "bson_reflex_cache_opt", 31744, 0));
        Lazy lazy2 = BsonClearCacheOpt.LIZ;
        Keva.getRepo("ab_repo_cold_boot").storeInt("bson_clear_cache_opt_key", ABManager.getInstance().getIntValue(true, "bson_clear_cache_opt", 31744, 0));
    }
}
