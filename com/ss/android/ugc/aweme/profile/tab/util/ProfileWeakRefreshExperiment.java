package com.ss.android.ugc.aweme.profile.tab.util;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("profile_weak_refresh_experiment")
/* loaded from: classes.dex */
public final class ProfileWeakRefreshExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ProfileWeakRefreshExperiment$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.profile.tab.util.ProfileWeakRefreshExperiment$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "profile_weak_refresh_experiment", 31744, false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.tab.uti.ProfileWeakRefreshExperiment$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = ProfileWeakRefreshExperiment.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
