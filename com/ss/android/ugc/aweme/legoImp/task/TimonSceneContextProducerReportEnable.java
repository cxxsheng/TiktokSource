package com.ss.android.ugc.aweme.legoImp.task;

import X.C385001Uv;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("timon_scene_context_producer_report_enable")
/* loaded from: classes.dex */
public final class TimonSceneContextProducerReportEnable {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((TimonSceneContextProducerReportEnable$mValue$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.legoImp.task.TimonSceneContextProducerReportEnable$mValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = TimonSceneContextProducerReportEnable.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "timon_scene_context_producer_report_enable", "com/ss/android/ugc/aweme/legoImp/task/TimonSceneContextProducerReportEnable", "default"));
        }
    });
}
