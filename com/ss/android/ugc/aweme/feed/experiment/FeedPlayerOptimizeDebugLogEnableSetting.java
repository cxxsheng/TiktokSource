package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("aweme_player_optimize_phase_three_debug_log_enable")
/* loaded from: classes13.dex */
public final class FeedPlayerOptimizeDebugLogEnableSetting {
    public static final FeedPlayerOptimizeDebugLogEnableSetting LIZ = new FeedPlayerOptimizeDebugLogEnableSetting();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FeedPlayerOptimizeDebugLogEnableSetting$LOG_ENABLE_OPT$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.experiment.FeedPlayerOptimizeDebugLogEnableSetting$LOG_ENABLE_OPT$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            FeedPlayerOptimizeDebugLogEnableSetting.LIZ.getClass();
            return Boolean.valueOf(FeedPlayerOptimizeDebugLogEnableSetting.LIZ());
        }
    });

    public static boolean LIZ() {
        Integer numValueOf = Integer.valueOf(SettingsManager.getInstance().getIntValue("aweme_player_optimize_phase_three_debug_log_enable", 0));
        if (numValueOf == null || numValueOf.intValue() != 1) {
            return false;
        }
        return true;
    }
}
