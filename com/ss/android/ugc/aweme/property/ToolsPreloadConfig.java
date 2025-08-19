package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;

@ABKey("tools_preload_config")
/* loaded from: classes47.dex */
public final class ToolsPreloadConfig {

    @Group(isDefault = true, value = "default")
    public static final ToolsPreloadConfigModel LIZ = new ToolsPreloadConfigModel();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(429));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(430));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(431));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(432));

    public static final ToolsPreloadConfigModel LIZLLL() {
        return (ToolsPreloadConfigModel) LIZIZ.getValue();
    }

    @JvmStatic
    public static final boolean LIZ() {
        if (LIZLLL().getDelayInitVESDK() && ((Number) LJ.getValue()).intValue() == 2) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ(boolean z, boolean z2) {
        if (((Number) LIZLLL.getValue()).intValue() <= -1) {
            return false;
        }
        if (z) {
            return LIZLLL().getEnableGestureNitaView();
        }
        if (z2) {
            return LIZLLL().getEnableItemNitaView();
        }
        return LIZLLL().getEnableMainNitaView();
    }
}
