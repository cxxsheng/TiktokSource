package com.ss.android.ugc.aweme.sticker.perf;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("effect_memory_preload_config")
/* loaded from: classes9.dex */
public final class EffectMemoryPreloadConfig {

    @Group(isDefault = true, value = "default")
    public static final EffectMemoryPreloadConfigModel LIZ = new EffectMemoryPreloadConfigModel();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(668));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(669));

    public static EffectMemoryPreloadConfigModel LIZ() {
        return (EffectMemoryPreloadConfigModel) LIZIZ.getValue();
    }
}
