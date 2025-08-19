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

@ABKey(LandingPagePathCutGetMsgTimes.key)
/* loaded from: classes.dex */
public final class LandingPagePathCutGetMsgTimes {
    public static final String AB_REPO_COLD_BOOT = "ab_repo_cold_boot";

    @Group(isDefault = true, value = "遍历一次")
    public static final int DEFAULT = 1;
    public static final String key = "landing_page_path_cut_get_msg_times";
    public static final LandingPagePathCutGetMsgTimes INSTANCE = new LandingPagePathCutGetMsgTimes();
    public static final Lazy times$delegate = LazyKt__LazyJVMKt.lazy((LandingPagePathCutGetMsgTimes$times$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.lego.experiment.LandingPagePathCutGetMsgTimes$times$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int i = 1;
            if (ProcessRuntime.INSTANCE.checkProcess(1)) {
                try {
                    i = Keva.getRepo("ab_repo_cold_boot").getInt(LandingPagePathCutGetMsgTimes.key, 1);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.ex.LandingPagePathCutGetMsgTimes$times$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            return Integer.valueOf(i);
        }
    });

    public final int getTimes() {
        return ((Number) times$delegate.getValue()).intValue();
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
                    intValue = ABManager.getInstance().getIntValue(true, key, 31744, 1);
                }
                repo.storeInt(key, intValue);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.ex.lan28", "u", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
