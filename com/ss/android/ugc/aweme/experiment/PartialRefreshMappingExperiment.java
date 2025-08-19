package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("partial_refresh_mapping")
/* loaded from: classes13.dex */
public final class PartialRefreshMappingExperiment {

    @Group(isDefault = true, value = "默认值")
    public static final Map<String, Integer> LIZ = MapsKt__MapsKt.emptyMap();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(496));
}
