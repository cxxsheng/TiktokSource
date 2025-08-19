package com.ss.android.ugc.aweme.memories.settings;

import X.C0LCS;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;

@ABKey("annual_memory_authority_config")
/* loaded from: classes5.dex */
public final class AnnualMemoryAggregateConfig {

    @Group(isDefault = true, value = "默认")
    public static final C0LCS LIZ = new C0LCS(null, null, null, null, 60, 12, 20, Boolean.FALSE, 1440, CollectionsKt__CollectionsKt.arrayListOf("tt_porn_classifier", "tt_face"), 3, Boolean.FALSE, Boolean.FALSE, Boolean.TRUE);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(318));

    public static C0LCS LIZ() {
        return (C0LCS) LIZIZ.getValue();
    }
}
