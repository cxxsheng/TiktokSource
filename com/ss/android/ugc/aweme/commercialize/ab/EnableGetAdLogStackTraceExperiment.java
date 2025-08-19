package com.ss.android.ugc.aweme.commercialize.ab;

import X.C19818312Ze;
import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("enable_ad_log_debug_exp")
/* loaded from: classes.dex */
public final class EnableGetAdLogStackTraceExperiment {

    @Group(isDefault = true, value = "关闭")
    public static final C19818312Ze LIZ = new C19818312Ze(false, null, null, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((EnableGetAdLogStackTraceExperiment$adLogModel$2) new Function0<C19818312Ze>() { // from class: com.ss.android.ugc.aweme.commercialize.ab.EnableGetAdLogStackTraceExperiment$adLogModel$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C19818312Ze invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            C19818312Ze c19818312Ze = EnableGetAdLogStackTraceExperiment.LIZ;
            C19818312Ze c19818312Ze2 = (C19818312Ze) c385001UvLJ.LJII("enable_ad_log_debug_exp", "com/ss/android/ugc/aweme/commercialize/ab/EnableGetAdLogStackTraceExperiment", C19818312Ze.class, c19818312Ze, "ExpGroup1");
            if (c19818312Ze2 != null) {
                return c19818312Ze2;
            }
            return c19818312Ze;
        }
    });

    public static C19818312Ze LIZ() {
        return (C19818312Ze) LIZIZ.getValue();
    }
}
