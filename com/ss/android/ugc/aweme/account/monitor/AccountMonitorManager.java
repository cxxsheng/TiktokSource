package com.ss.android.ugc.aweme.account.monitor;

import X.C01QU;
import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.account.monitor.AccountMonitorManager;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class AccountMonitorManager {
    public static final /* synthetic */ int LIZ = 0;

    @SettingsKey("account_monitor_sample_rate")
    public static final class AccountMonitorSettings {

        @Group(isDefault = true, value = "默认采样率")
        public static final C01QU LIZ = new C01QU(new LinkedHashMap());
        public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((AccountMonitorManager$AccountMonitorSettings$value$2) new Function0<C01QU>() { // from class: com.ss.android.ugc.aweme.account.monitor.AccountMonitorManager$AccountMonitorSettings$value$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C01QU invoke() {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                C01QU c01qu = AccountMonitorManager.AccountMonitorSettings.LIZ;
                C01QU c01qu2 = (C01QU) c385001UvLJ.LJII("account_monitor_sample_rate", "com/ss/android/ugc/aweme/account/monitor/AccountMonitorManager$AccountMonitorSettings", C01QU.class, c01qu, "ExpGroup1");
                if (c01qu2 != null) {
                    return c01qu2;
                }
                return c01qu;
            }
        });
    }
}
