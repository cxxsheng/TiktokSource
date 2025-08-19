package com.ss.android.ugc.aweme.homepage.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@SettingsKey("bottom_tab_switch_from_mainpage")
/* loaded from: classes.dex */
public final class BottomTabSwitcherFromSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.homepage.experiment.BottomTabSwitcherFromSetting$fromMainPageFrag$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = true;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("bottom_tab_switch_from_mainpage", true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.ex.BottomTabSwitcherFromSetting$fromMainPageFrag$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = BottomTabSwitcherFromSetting.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
