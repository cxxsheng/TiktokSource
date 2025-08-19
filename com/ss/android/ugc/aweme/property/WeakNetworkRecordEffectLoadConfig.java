package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("weak_network_record_effect_load_config")
/* loaded from: classes2.dex */
public final class WeakNetworkRecordEffectLoadConfig {

    @Group(isDefault = true, value = "default")
    public static final WeakNetworkRecordEffectLoadConfigModel LIZ = new WeakNetworkRecordEffectLoadConfigModel();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(453));

    public static final WeakNetworkRecordEffectLoadConfigModel LIZ() {
        return (WeakNetworkRecordEffectLoadConfigModel) LIZIZ.getValue();
    }
}
