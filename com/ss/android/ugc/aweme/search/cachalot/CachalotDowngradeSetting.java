package com.ss.android.ugc.aweme.search.cachalot;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("cachalot_downgrade")
/* loaded from: classes.dex */
public final class CachalotDowngradeSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((CachalotDowngradeSetting$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.search.cachalot.CachalotDowngradeSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue;
            try {
                intValue = SettingsManager.getInstance().getIntValue("cachalot_downgrade", 1);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.cac.CachalotDowngradeSetting$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                intValue = 0;
            }
            return Integer.valueOf(intValue);
        }
    });
}
