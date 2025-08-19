package com.ss.android.ugc.aweme.profile.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("life_ab_profile_craftsman_switch")
/* loaded from: classes.dex */
public final class CraftsmanSwitchExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((CraftsmanSwitchExperiment$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.profile.settings.CraftsmanSwitchExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "life_ab_profile_craftsman_switch", 31744, true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.set1.CraftsmanSwitchExperiment$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = CraftsmanSwitchExperiment.LIZ;
                booleanValue = false;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
