package com.ss.android.ugc.aweme.sidebar.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("sidebar_data_request_interval")
/* loaded from: classes.dex */
public final class HomeSideBarDataReqInterval {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((HomeSideBarDataReqInterval$mInterval$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarDataReqInterval$mInterval$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 2;
            try {
                intValue = SettingsManager.getInstance().getIntValue("sidebar_data_request_interval", 2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.set.HomeSideBarDataReqInterval$mInterval$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = HomeSideBarDataReqInterval.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });
}
