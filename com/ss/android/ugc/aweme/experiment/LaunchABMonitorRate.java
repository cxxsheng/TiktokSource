package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.ss.android.common.util.ToolUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("launch_ab_monitor_rate")
/* loaded from: classes.dex */
public final class LaunchABMonitorRate {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LaunchABMonitorRate$rate$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.LaunchABMonitorRate$rate$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int i = 0;
            if (ToolUtils.isMainProcess(ApplicationHolder.getApplication())) {
                i = Keva.getRepo("ab_repo_cold_boot").getInt("key_launch_ab_monitor_rate", 0);
            }
            return Integer.valueOf(i);
        }
    });

    @JvmStatic
    public static final void LIZ() {
        Keva.getRepo("ab_repo_cold_boot").storeInt("key_launch_ab_monitor_rate", ABManager.getInstance().getIntValue(true, "launch_ab_monitor_rate", 31744, 0));
    }
}
