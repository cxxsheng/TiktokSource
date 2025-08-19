package com.ss.android.ugc.aweme.sidebar.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("home_sidebar_enable")
/* loaded from: classes.dex */
public final class HomeSideBarEnableSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((HomeSideBarEnableSetting$mEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarEnableSetting$mEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = true;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("home_sidebar_enable", true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.set.HomeSideBarEnableSetting$mEnable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = HomeSideBarEnableSetting.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
