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

@ABKey(LandingPagePathCutCloseInterceptTime.key)
/* loaded from: classes.dex */
public final class LandingPagePathCutCloseInterceptTime {
    public static final String AB_REPO_COLD_BOOT = "ab_repo_cold_boot";

    @Group(isDefault = true, value = "不关闭")
    public static final int DEFAULT = 0;
    public static final String key = "landing_page_path_cut_close_intercept_time";
    public static final LandingPagePathCutCloseInterceptTime INSTANCE = new LandingPagePathCutCloseInterceptTime();
    public static final Lazy time$delegate = LazyKt__LazyJVMKt.lazy((LandingPagePathCutCloseInterceptTime$time$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.lego.experiment.LandingPagePathCutCloseInterceptTime$time$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int i = 0;
            if (ProcessRuntime.INSTANCE.checkProcess(1)) {
                try {
                    i = Keva.getRepo("ab_repo_cold_boot").getInt(LandingPagePathCutCloseInterceptTime.key, 0);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.ex.LandingPagePathCutCloseInterceptTime$time$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            return Integer.valueOf(i);
        }
    });

    public final int getTime() {
        return ((Number) time$delegate.getValue()).intValue();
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.ex.lan40", "u", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
