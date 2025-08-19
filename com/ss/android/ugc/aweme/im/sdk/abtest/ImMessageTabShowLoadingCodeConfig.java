package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("im_loading_status_code_to_tip_map")
/* loaded from: classes13.dex */
public final class ImMessageTabShowLoadingCodeConfig {

    @Group(isDefault = true, value = "线上")
    public static final Map<String, Double> LIZ = MapsKt__MapsKt.emptyMap();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(698));
}
