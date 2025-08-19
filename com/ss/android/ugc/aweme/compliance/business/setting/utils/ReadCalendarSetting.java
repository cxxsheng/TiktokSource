package com.ss.android.ugc.aweme.compliance.business.setting.utils;

import X.C356901Ka;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LaunchABCallOpt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("timon_read_calendar_v2")
/* loaded from: classes.dex */
public final class ReadCalendarSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ReadCalendarSetting$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.compliance.business.setting.utils.ReadCalendarSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue;
            if (LaunchABCallOpt.LIZ()) {
                try {
                    booleanValue = ((C356901Ka) LaunchABCallOpt.LIZ.getValue()).LJ;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.bu.set.ut.ReadCalendarSetting$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    booleanValue = SettingsManager.getInstance().getBooleanValue("timon_read_calendar_v2", true);
                }
            } else {
                booleanValue = SettingsManager.getInstance().getBooleanValue("timon_read_calendar_v2", true);
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
