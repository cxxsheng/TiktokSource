package com.ss.android.ugc.aweme.shortvideo.widget;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("tools_split_shoot_click_record_time_optimize")
/* loaded from: classes.dex */
public final class SplitShootClickRecordTimeExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SplitShootClickRecordTimeExperiment$timeLimit$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.shortvideo.widget.SplitShootClickRecordTimeExperiment$timeLimit$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 350;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "tools_split_shoot_click_record_time_optimize", 31744, 350);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.w.SplitShootClickRecordTimeExperiment$timeLimit$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = SplitShootClickRecordTimeExperiment.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });
}
