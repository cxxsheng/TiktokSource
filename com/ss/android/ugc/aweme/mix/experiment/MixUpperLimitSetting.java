package com.ss.android.ugc.aweme.mix.experiment;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@SettingsKey("mix_upper_limit_count")
/* loaded from: classes37.dex */
public final class MixUpperLimitSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(481));

    @JvmStatic
    public static final int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
