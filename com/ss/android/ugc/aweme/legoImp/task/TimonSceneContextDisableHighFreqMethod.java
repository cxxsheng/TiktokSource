package com.ss.android.ugc.aweme.legoImp.task;

import X.C385001Uv;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("timon_scene_context_disable_high_freq_method")
/* loaded from: classes.dex */
public final class TimonSceneContextDisableHighFreqMethod {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((TimonSceneContextDisableHighFreqMethod$mValue$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.legoImp.task.TimonSceneContextDisableHighFreqMethod$mValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = TimonSceneContextDisableHighFreqMethod.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "timon_scene_context_disable_high_freq_method", "com/ss/android/ugc/aweme/legoImp/task/TimonSceneContextDisableHighFreqMethod", "default"));
        }
    });
}
