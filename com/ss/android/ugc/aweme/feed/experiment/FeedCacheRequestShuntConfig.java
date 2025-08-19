package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("feed_cache_request_shunt_config")
/* loaded from: classes21.dex */
public final class FeedCacheRequestShuntConfig {

    @Group(isDefault = true, value = "失败后不进行重试")
    public static final ShuntConfig LIZ = new ShuntConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(856));

    public static boolean LIZ() {
        List<String> stage;
        ShuntConfig shuntConfig = (ShuntConfig) LIZIZ.getValue();
        if (shuntConfig != null && (stage = shuntConfig.getStage()) != null && (!stage.isEmpty())) {
            return true;
        }
        return false;
    }
}
