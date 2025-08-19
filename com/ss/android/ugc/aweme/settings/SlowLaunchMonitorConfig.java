package com.ss.android.ugc.aweme.settings;

import X.C1273210j80;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@SettingsKey("slow_launch_monitor_config")
/* loaded from: classes21.dex */
public final class SlowLaunchMonitorConfig {

    @Group(isDefault = true)
    public static final C1273210j80 LIZ = new C1273210j80(100, 5, 4000, PageSessionHandleDelay.DEFAULT, 1, 2);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1373));

    public static Keva LIZ() {
        return (Keva) LIZIZ.getValue();
    }

    public static void LIZIZ() {
        C1273210j80 c1273210j80;
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            c1273210j80 = LIZ;
            C1273210j80 c1273210j802 = (C1273210j80) settingsManager.getValueSafely("slow_launch_monitor_config", C1273210j80.class, c1273210j80);
            if (c1273210j802 != null) {
                c1273210j80 = c1273210j802;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set1.slo3", "u", "java/lang/Exception", ProfileManager.VERSION);
            c1273210j80 = LIZ;
        }
        LIZ().storeLong("key_slow_stack_interval", c1273210j80.LIZ());
        LIZ().storeInt("key_slow_stack_count", c1273210j80.LIZIZ());
        LIZ().storeLong("key_slow_a_create_2_focus_limit", c1273210j80.LIZJ());
        LIZ().storeLong("key_slow_application_limit", c1273210j80.LIZLLL());
        LIZ().storeLong("key_slow_min_binder_limit", c1273210j80.LJ());
        LIZ().storeLong("key_slow_min_lock_limit", c1273210j80.LJFF());
    }
}
