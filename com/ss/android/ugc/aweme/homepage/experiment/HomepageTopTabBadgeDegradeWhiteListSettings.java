package com.ss.android.ugc.aweme.homepage.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("homepage_top_tab_badge_degrade_white_list")
/* loaded from: classes.dex */
public final class HomepageTopTabBadgeDegradeWhiteListSettings {

    @Group(isDefault = true, value = "默认配置")
    public static final String[] LIZ = {"homepage_familiar"};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((HomepageTopTabBadgeDegradeWhiteListSettings$list$2) new Function0<String[]>() { // from class: com.ss.android.ugc.aweme.homepage.experiment.HomepageTopTabBadgeDegradeWhiteListSettings$list$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String[] invoke() {
            try {
                return (String[]) SettingsManager.getInstance().getValueSafely("homepage_top_tab_badge_degrade_white_list", String[].class, HomepageTopTabBadgeDegradeWhiteListSettings.LIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.ex.HomepageTopTabBadgeDegradeWhiteListSettings$list$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                String[] strArr = HomepageTopTabBadgeDegradeWhiteListSettings.LIZ;
                return HomepageTopTabBadgeDegradeWhiteListSettings.LIZ;
            }
        }
    });
}
