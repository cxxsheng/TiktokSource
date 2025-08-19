package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("profile_post_hot_sort_exposed")
/* loaded from: classes.dex */
public final class ProfileHotFilterExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ProfileHotFilterExperiment$enabled$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.ProfileHotFilterExperiment$enabled$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = false;
            try {
                int intValue = ABManager.getInstance().getIntValue(true, "profile_post_hot_sort_exposed", 31744, 0);
                Lazy lazy = ProfileHotFilterExperiment.LIZ;
                if (intValue != 0) {
                    z = true;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.ProfileHotFilterExperiment$enabled$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(z);
        }
    });

    public static final boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
