package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("fix_size_measure_activity_list")
/* loaded from: classes.dex */
public final class FixSizeMeasureActivityList {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FixSizeMeasureActivityList$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.experiment.FixSizeMeasureActivityList$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            try {
                return ABManager.getInstance().getStringValue(true, "fix_size_measure_activity_list", 31744, "MainActivity");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.FixSizeMeasureActivityList$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                return "";
            }
        }
    });
}
