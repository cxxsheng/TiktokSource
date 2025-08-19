package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("lego_inflate_additional_count")
/* loaded from: classes.dex */
public final class LegoInflateAdditionalCount {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LegoInflateAdditionalCount$countValue$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.LegoInflateAdditionalCount$countValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "lego_inflate_additional_count", 31744, 0);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.LegoInflateAdditionalCount$countValue$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = LegoInflateAdditionalCount.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });
}
