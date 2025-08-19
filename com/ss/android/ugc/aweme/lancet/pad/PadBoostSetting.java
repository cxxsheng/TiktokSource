package com.ss.android.ugc.aweme.lancet.pad;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;

@SettingsKey("pad_hardware_boost_factor")
/* loaded from: classes46.dex */
public final class PadBoostSetting {
    public static final PadBoostSetting INSTANCE = new PadBoostSetting();

    @Group
    public static final PadBoostConfig DEFAULT = new PadBoostConfig(1.0f, 1.0f);
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(144));

    public final PadBoostConfig getDEFAULT() {
        return DEFAULT;
    }

    public final PadBoostConfig getConfig() {
        return (PadBoostConfig) config$delegate.getValue();
    }
}
