package com.ss.android.ugc.aweme.basic.experiment;

import X.C1003960c7j;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("nearby_multi_poi_detail_card_config")
/* loaded from: classes17.dex */
public final class NearbyFeedMultiPoiDetailCardConfigExperiment {

    @Group(isDefault = true, value = "默认配置")
    public static final C1003960c7j LIZ = new C1003960c7j(3, 7, 3, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(164));

    public static C1003960c7j LIZ() {
        return (C1003960c7j) LIZIZ.getValue();
    }
}
