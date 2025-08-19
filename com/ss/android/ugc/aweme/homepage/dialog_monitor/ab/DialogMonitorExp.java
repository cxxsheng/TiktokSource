package com.ss.android.ugc.aweme.homepage.dialog_monitor.ab;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("global_alert_tracker_enabled")
/* loaded from: classes.dex */
public final class DialogMonitorExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DialogMonitorExp$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.homepage.dialog_monitor.ab.DialogMonitorExp$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = DialogMonitorExp.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("global_alert_tracker_enabled", "com/ss/android/ugc/aweme/homepage/dialog_monitor/ab/DialogMonitorExp", "ExpGroup2", false));
        }
    });
}
