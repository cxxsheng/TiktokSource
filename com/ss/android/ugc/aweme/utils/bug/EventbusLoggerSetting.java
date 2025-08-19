package com.ss.android.ugc.aweme.utils.bug;

import X.C385001Uv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("eventbus_logger")
/* loaded from: classes.dex */
public final class EventbusLoggerSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((EventbusLoggerSetting$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.utils.bug.EventbusLoggerSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean zLIZ = false;
            try {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                Lazy lazy = EventbusLoggerSetting.LIZ;
                zLIZ = c385001UvLJ.LIZ("eventbus_logger", "com/ss/android/ugc/aweme/utils/bug/EventbusLoggerSetting", "default", false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.bug2.EventbusLoggerSetting$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(zLIZ);
        }
    });
}
