package com.ss.android.ugc.aweme.payment.experiment;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@SettingsKey("enable_playlet_reward_auto_unlock_in_inner_feed")
/* loaded from: classes28.dex */
public final class SeriesAutoUnlockExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(655));

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
