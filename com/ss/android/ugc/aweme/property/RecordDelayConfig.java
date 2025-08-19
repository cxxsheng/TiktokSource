package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("record_delay_config")
/* loaded from: classes9.dex */
public final class RecordDelayConfig {

    @Group(isDefault = true, value = "default")
    public static final RecordDelayConfigModel LIZ = new RecordDelayConfigModel();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(335));

    public static final RecordDelayConfigModel LIZ() {
        return (RecordDelayConfigModel) LIZIZ.getValue();
    }
}
