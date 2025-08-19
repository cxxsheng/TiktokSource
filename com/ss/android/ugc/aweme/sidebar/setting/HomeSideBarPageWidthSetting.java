package com.ss.android.ugc.aweme.sidebar.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@SettingsKey("home_sidebar_page_max_width")
/* loaded from: classes.dex */
public final class HomeSideBarPageWidthSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarPageWidthSetting$maxWidth$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 343;
            try {
                intValue = SettingsManager.getInstance().getIntValue("home_sidebar_page_max_width", 343);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.set.HomeSideBarPageWidthSetting$maxWidth$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = HomeSideBarPageWidthSetting.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });
}
