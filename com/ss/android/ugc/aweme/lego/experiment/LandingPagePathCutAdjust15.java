package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey(LandingPagePathCutAdjust15.key)
/* loaded from: classes.dex */
public final class LandingPagePathCutAdjust15 {
    public static final String AB_REPO_COLD_BOOT = "ab_repo_cold_boot";

    @Group(isDefault = true, value = "不开启")
    public static final int DEFAULT = 0;
    public static final String key = "landing_page_path_adjust_15";
    public static final LandingPagePathCutAdjust15 INSTANCE = new LandingPagePathCutAdjust15();
    public static final Lazy timeOut$delegate = LazyKt__LazyJVMKt.lazy((LandingPagePathCutAdjust15$timeOut$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.lego.experiment.LandingPagePathCutAdjust15$timeOut$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int i = 0;
            if (ProcessRuntime.INSTANCE.checkProcess(1)) {
                try {
                    i = Keva.getRepo("ab_repo_cold_boot").getInt(LandingPagePathCutAdjust15.key, 0);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.ex.LandingPagePathCutAdjust15$timeOut$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            return Integer.valueOf(i);
        }
    });

    public final int getTimeOut() {
        return ((Number) timeOut$delegate.getValue()).intValue();
    }

    @JvmStatic
    public static final void update() {
        int intValue;
        if (ProcessRuntime.INSTANCE.checkProcess(1)) {
            try {
                Keva repo = Keva.getRepo("ab_repo_cold_boot");
                JsonElement preciseExpValue = LandingPagePathCutABKt.getPreciseExpValue(key);
                if (preciseExpValue != null) {
                    intValue = preciseExpValue.getAsInt();
                } else {
                    intValue = ABManager.getInstance().getIntValue(true, key, 31744, 0);
                }
                repo.storeInt(key, intValue);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.ex.LandingPagePathCutAdjust15", "u", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
