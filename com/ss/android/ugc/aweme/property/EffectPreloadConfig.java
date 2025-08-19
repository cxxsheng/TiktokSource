package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.EffectPreloadConfigModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("effect_preload_config")
/* loaded from: classes9.dex */
public final class EffectPreloadConfig {

    @Group(isDefault = true, value = "default")
    public static final EffectPreloadConfigModel LIZ = new EffectPreloadConfigModel();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(287));

    public static final EffectPreloadConfigModel LIZ() {
        return (EffectPreloadConfigModel) LIZIZ.getValue();
    }
}
