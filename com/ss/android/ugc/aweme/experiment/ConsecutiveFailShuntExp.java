package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.dataplatform.client.ClientDataSource;
import com.bytedance.dataplatform.client.ClientGroup;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("consecutive_fail_shunt_exp")
/* loaded from: classes.dex */
public final class ConsecutiveFailShuntExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ConsecutiveFailShuntExp$vid$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.experiment.ConsecutiveFailShuntExp$vid$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = ConsecutiveFailShuntExp.LIZ;
            return c385001UvLJ.LJFF("consecutive_fail_shunt_exp", "com/ss/android/ugc/aweme/experiment/ConsecutiveFailShuntExp", "", "default");
        }
    });

    public static String LIZIZ() {
        String string = Keva.getRepo("consecutive_fail_shunt_vid").getString("vid", "");
        if (!Intrinsics.areEqual(string, LIZ.getValue())) {
            return "";
        }
        Intrinsics.checkNotNull(string);
        return string;
    }

    public static void LIZ() {
        ExperimentManager.getExperimentValue("consecutive_fail_shunt_exp_vid", Integer.TYPE, 0, false, true, new ClientDataSource("com.ss.android.ugc.aweme.experiment.ConsecutiveFailShuntExp", 0.0d, "launch", new String[]{"consecutive_fail_shunt_exp_vid"}, new ClientGroup(LIZIZ(), 1.0d, 0)));
    }
}
