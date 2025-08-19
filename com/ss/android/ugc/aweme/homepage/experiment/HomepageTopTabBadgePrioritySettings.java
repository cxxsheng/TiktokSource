package com.ss.android.ugc.aweme.homepage.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("homepage_top_tab_badge_priority")
/* loaded from: classes.dex */
public final class HomepageTopTabBadgePrioritySettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((HomepageTopTabBadgePrioritySettings$mPriority$2) new Function0<Map<String, ? extends Double>>() { // from class: com.ss.android.ugc.aweme.homepage.experiment.HomepageTopTabBadgePrioritySettings$mPriority$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends Double> invoke() {
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                Lazy lazy = HomepageTopTabBadgePrioritySettings.LIZ;
                return (Map) settingsManager.getValueSafely("homepage_top_tab_badge_priority", Map.class, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.ex.HomepageTopTabBadgePrioritySettings$mPriority$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy2 = HomepageTopTabBadgePrioritySettings.LIZ;
                return null;
            }
        }
    });
}
