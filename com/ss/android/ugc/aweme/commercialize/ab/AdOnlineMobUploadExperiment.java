package com.ss.android.ugc.aweme.commercialize.ab;

import X.C385001Uv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("ad_mob_upload_switch")
/* loaded from: classes.dex */
public final class AdOnlineMobUploadExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AdOnlineMobUploadExperiment$enabled$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.commercialize.ab.AdOnlineMobUploadExperiment$enabled$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int iLIZJ = 0;
            try {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                Lazy lazy = AdOnlineMobUploadExperiment.LIZ;
                iLIZJ = c385001UvLJ.LIZJ(0, "ad_mob_upload_switch", "com/ss/android/ugc/aweme/commercialize/ab/AdOnlineMobUploadExperiment", "ExpGroup1");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ab.AdOnlineMobUploadExperiment$enabled$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy2 = AdOnlineMobUploadExperiment.LIZ;
            }
            return Integer.valueOf(iLIZJ);
        }
    });
}
