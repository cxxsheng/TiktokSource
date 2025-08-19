package com.ss.android.ugc.aweme.ml.video.channel.newarch.repository;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class OutFlowCoverDowngradeManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((OutFlowCoverDowngradeManager$deviceScore$2) new Function0<Float>() { // from class: com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.OutFlowCoverDowngradeManager$deviceScore$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Float invoke() {
            return Float.valueOf(Keva.getRepo("ab_repo_cold_boot").getFloat("performance_device_overall_score", -1.0f));
        }
    });
}
