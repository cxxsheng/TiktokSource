package com.bytedance.android.shopping.mall.feed;

import X.C284880AzL;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;

/* loaded from: classes52.dex */
public final class ECMallFeedLocalStorageConfig {
    public static final Lazy<ECMallFeedLocalStorageConfig> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(234));

    @SerializedName("forbidden_time_ranges")
    public final Map<String, List<C284880AzL>> LIZ;

    public final Map<String, List<C284880AzL>> LIZ() {
        return this.LIZ;
    }
}
