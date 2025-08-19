package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("mem_opt_trim_threshold")
/* loaded from: classes.dex */
public final class MemOptTrimThreshold {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MemOptTrimThreshold$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.MemOptTrimThreshold$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int i = 99999;
            try {
                i = Keva.getRepo("ab_repo_cold_boot").getInt("MEM_OPT_TRIM_THRESHOLD", 99999);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.MemOptTrimThreshold$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                ALog.e("MemOptTrimThreshold", "MemOptTrimThreshold get value error ");
            }
            return Integer.valueOf(i);
        }
    });
}
