package com.ss.android.ugc.aweme.plugin.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("plugin_trigger_monitor")
/* loaded from: classes.dex */
public final class PluginTriggerMonitorExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PluginTriggerMonitorExp$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.plugin.experiment.PluginTriggerMonitorExp$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = PluginTriggerMonitorExp.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("plugin_trigger_monitor", "com/ss/android/ugc/aweme/plugin/experiment/PluginTriggerMonitorExp", "default", false));
        }
    });
}
