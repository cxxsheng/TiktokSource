package com.ss.android.ugc.aweme.live.settings;

import X.C385001Uv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("live_community_smart_client_init_switch")
/* loaded from: classes.dex */
public final class ComunityPitayaInitSwitch {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ComunityPitayaInitSwitch$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.live.settings.ComunityPitayaInitSwitch$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean zLIZ = false;
            try {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                Lazy lazy = ComunityPitayaInitSwitch.LIZ;
                zLIZ = c385001UvLJ.LIZ("live_community_smart_client_init_switch", "com/ss/android/ugc/aweme/live/settings/ComunityPitayaInitSwitch", "ExpGroup1", false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.set1.ComunityPitayaInitSwitch$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Boolean.valueOf(zLIZ);
        }
    });
}
