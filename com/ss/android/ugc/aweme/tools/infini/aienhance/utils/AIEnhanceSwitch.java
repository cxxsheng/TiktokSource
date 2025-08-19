package com.ss.android.ugc.aweme.tools.infini.aienhance.utils;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

@ABKey("edit_ai_enhance_config")
/* loaded from: classes24.dex */
public final class AIEnhanceSwitch {

    @Group("默认不开启")
    public static final CreativeAIEnhanceConfig LIZ = new CreativeAIEnhanceConfig(true, new EnhanceBasicCommonConfig(false, "quick_switch", 50), new EnhanceBasicCommonConfig(false, "quick_switch", 50), 360, 4096, "", 30, false, false, false, false, 2097152, "无合法标签", "画质提升", false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS327S0000000_29.get$arr$(617));

    public static CreativeAIEnhanceConfig LIZ() {
        return (CreativeAIEnhanceConfig) LIZIZ.getValue();
    }

    public static String LIZJ() {
        String enhanceFuncName = LIZ().getEnhanceFuncName();
        if (enhanceFuncName == null) {
            return "画质提升";
        }
        return enhanceFuncName;
    }

    public static boolean LJ() {
        return LIZ().getTotalEnabled();
    }

    public static boolean LIZLLL() {
        if (LJ() && LIZ().getEditConfig().getEnable()) {
            return true;
        }
        if (LJ() && LIZ().getNoteConfig().getEnable()) {
            return true;
        }
        return false;
    }

    public static EnhanceBasicCommonConfig LIZIZ(boolean z) {
        if (z) {
            return LIZ().getNoteConfig();
        }
        return LIZ().getEditConfig();
    }
}
