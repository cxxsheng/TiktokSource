package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("sequence_skip_in_ms_config")
/* loaded from: classes12.dex */
public final class SequenceSkipConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(419));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
