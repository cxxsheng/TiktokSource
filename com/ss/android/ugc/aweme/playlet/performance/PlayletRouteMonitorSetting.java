package com.ss.android.ugc.aweme.playlet.performance;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("playlet_route_monitor_previous_page")
/* loaded from: classes.dex */
public final class PlayletRouteMonitorSetting {

    @Group(isDefault = true)
    public static final String[] LIZ = {"toufanglahuo"};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((PlayletRouteMonitorSetting$list$2) new Function0<String[]>() { // from class: com.ss.android.ugc.aweme.playlet.performance.PlayletRouteMonitorSetting$list$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String[] invoke() {
            String[] strArr;
            try {
                strArr = (String[]) SettingsManager.getInstance().getValueSafely("playlet_route_monitor_previous_page", String[].class, PlayletRouteMonitorSetting.LIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.pe.PlayletRouteMonitorSetting$list$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                strArr = null;
            }
            if (strArr == null) {
                return PlayletRouteMonitorSetting.LIZ;
            }
            return strArr;
        }
    });
}
