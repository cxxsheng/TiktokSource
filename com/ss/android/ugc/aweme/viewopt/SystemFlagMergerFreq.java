package com.ss.android.ugc.aweme.viewopt;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("system_flag_merger_freq")
/* loaded from: classes.dex */
public final class SystemFlagMergerFreq {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SystemFlagMergerFreq$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.viewopt.SystemFlagMergerFreq$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 1;
            try {
                intValue = 60 / ABManager.getInstance().getIntValue(true, "system_flag_merger_freq", 31744, 60);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vie21.SystemFlagMergerFreq$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = SystemFlagMergerFreq.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });
}
