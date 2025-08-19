package com.ss.android.sdk.app;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@SettingsKey("ab_vid_strategy")
/* loaded from: classes21.dex */
public final class ABVidStrategyExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(377));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if (LIZ() == 0 || LIZ() == 1) {
            return true;
        }
        return false;
    }
}
