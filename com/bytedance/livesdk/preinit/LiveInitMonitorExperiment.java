package com.bytedance.livesdk.preinit;

import X.C385001Uv;
import com.bytedance.android.livesdkapi.init.LiveInitLoggerConfig;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("live_init_monitor_experiment")
/* loaded from: classes.dex */
public final class LiveInitMonitorExperiment {

    @Group(isDefault = true, value = "默认")
    public static final LiveInitLoggerConfig LIZ = new LiveInitLoggerConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((LiveInitMonitorExperiment$value$2) new Function0<LiveInitLoggerConfig>() { // from class: com.bytedance.livesdk.preinit.LiveInitMonitorExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LiveInitLoggerConfig invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            LiveInitLoggerConfig liveInitLoggerConfig = LiveInitMonitorExperiment.LIZ;
            LiveInitLoggerConfig liveInitLoggerConfig2 = (LiveInitLoggerConfig) c385001UvLJ.LJII("live_init_monitor_experiment", "com/bytedance/livesdk/preinit/LiveInitMonitorExperiment", LiveInitLoggerConfig.class, liveInitLoggerConfig, "ExpGroup1");
            if (liveInitLoggerConfig2 == null) {
                LiveInitLoggerConfig liveInitLoggerConfig3 = LiveInitMonitorExperiment.LIZ;
                return liveInitLoggerConfig;
            }
            return liveInitLoggerConfig2;
        }
    });
}
