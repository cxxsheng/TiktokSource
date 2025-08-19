package com.ss.android.ugc.aweme.commercialize.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("feed_ad_preload_sdk_config")
/* loaded from: classes13.dex */
public final class FeedAdLandPageExp {

    @Group(isDefault = true, value = "默认")
    public static final HashMap<String, Object> LIZ;
    public static final Lazy LIZIZ;

    static {
        HashMap<String, Object> map = new HashMap<>();
        map.put("allowed_preload_type", CollectionsKt__CollectionsJVMKt.listOf("image"));
        LIZ = map;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(425));
    }
}
