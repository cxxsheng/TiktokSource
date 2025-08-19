package com.ss.android.ugc.aweme.shortvideo;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

@ABKey("tool_preset_prepare_max_wait_time")
/* loaded from: classes32.dex */
public final class PresetPrepareMaxWaitTimeConfig {
    public static final Lazy LIZ;

    public static final int getValue() {
        return ((Number) LIZ.getValue()).intValue();
    }

    static {
        new PresetPrepareMaxWaitTimeConfig();
        LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(655));
    }
}
