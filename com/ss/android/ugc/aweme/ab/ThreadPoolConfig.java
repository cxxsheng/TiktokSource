package com.ss.android.ugc.aweme.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("thread_pool_group_config")
/* loaded from: classes36.dex */
public final class ThreadPoolConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(94));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(98));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(95));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(96));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(97));

    public static void LIZ() {
        Lazy lazy = LIZIZ;
        ((Keva) lazy.getValue()).storeInt("thread_pool_group_config", ABManager.getInstance().getIntValue(true, "thread_pool_group_config", 31744, 0));
        ((Keva) lazy.getValue()).storeInt("thread_pool_detail_config", ABManager.getInstance().getIntValue(true, "thread_pool_detail_config", 31744, 30050100));
        ((Keva) lazy.getValue()).storeInt("huawei_thread_pool_config", ABManager.getInstance().getIntValue(true, "huawei_thread_pool_config", 31744, -1));
    }
}
