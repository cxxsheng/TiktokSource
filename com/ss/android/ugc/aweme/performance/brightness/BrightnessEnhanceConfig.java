package com.ss.android.ugc.aweme.performance.brightness;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("tools_brightness_enhance_config")
/* loaded from: classes9.dex */
public final class BrightnessEnhanceConfig {

    @Group(isDefault = true, value = "default")
    public static final StrategyConfig LIZ = new StrategyConfig(CollectionsKt__CollectionsKt.emptyList(), false, -1, false);
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;

    public static boolean LIZ() {
        return LIZJ;
    }

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(253));
        LIZIZ = lazy;
        List<StrategyRule> rules = ((StrategyConfig) lazy.getValue()).getRules();
        if (rules != null) {
            z = !rules.isEmpty();
        } else {
            z = false;
        }
        LIZJ = z;
    }
}
