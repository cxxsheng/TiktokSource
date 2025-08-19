package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("open_dex_thresholder")
/* loaded from: classes.dex */
public final class OpenDexThresholdExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((OpenDexThresholdExperiment$threshold$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.experiment.OpenDexThresholdExperiment$threshold$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            long longValue;
            try {
                longValue = ABManager.getInstance().getLongValue(true, "open_dex_thresholder", 31744, PageSessionHandleDelay.DEFAULT);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.OpenDexThresholdExperiment$threshold$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                longValue = PageSessionHandleDelay.DEFAULT;
            }
            return Long.valueOf(longValue);
        }
    });
}
