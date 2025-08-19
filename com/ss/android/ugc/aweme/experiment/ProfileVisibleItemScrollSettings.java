package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("profile_visible_items_freq_settings")
/* loaded from: classes.dex */
public final class ProfileVisibleItemScrollSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ProfileVisibleItemScrollSettings$period$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.experiment.ProfileVisibleItemScrollSettings$period$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            long longValue = 500;
            try {
                longValue = SettingsManager.getInstance().getLongValue("profile_visible_items_freq_settings", 500L);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.ProfileVisibleItemScrollSettings$period$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Long.valueOf(longValue);
        }
    });
}
