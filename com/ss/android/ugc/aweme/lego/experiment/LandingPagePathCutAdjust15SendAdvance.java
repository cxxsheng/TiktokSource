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

@ABKey(LandingPagePathCutAdjust15SendAdvance.key)
/* loaded from: classes.dex */
public final class LandingPagePathCutAdjust15SendAdvance {
    public static final String AB_REPO_COLD_BOOT = "ab_repo_cold_boot";

    @Group(isDefault = true, value = "不提前")
    public static final boolean DEFAULT = false;
    public static final LandingPagePathCutAdjust15SendAdvance INSTANCE = new LandingPagePathCutAdjust15SendAdvance();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy((LandingPagePathCutAdjust15SendAdvance$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.lego.experiment.LandingPagePathCutAdjust15SendAdvance$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = false;
            if (ProcessRuntime.INSTANCE.checkProcess(1)) {
                try {
                    z = Keva.getRepo("ab_repo_cold_boot").getBoolean(LandingPagePathCutAdjust15SendAdvance.key, false);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.ex.LandingPagePathCutAdjust15SendAdvance$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            return Boolean.valueOf(z);
        }
    });
    public static final String key = "landing_page_path_adjust_15_send_finish_advance";

    public final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }

    @JvmStatic
    public static final void update() {
        boolean booleanValue;
        if (ProcessRuntime.INSTANCE.checkProcess(1)) {
            try {
                Keva repo = Keva.getRepo("ab_repo_cold_boot");
                JsonElement preciseExpValue = LandingPagePathCutABKt.getPreciseExpValue(key);
                if (preciseExpValue != null) {
                    booleanValue = preciseExpValue.getAsBoolean();
                } else {
                    booleanValue = ABManager.getInstance().getBooleanValue(true, key, 31744, false);
                }
                repo.storeBoolean(key, booleanValue);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.ex.LandingPagePathCutAdjust15SendAdvance", "u", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
