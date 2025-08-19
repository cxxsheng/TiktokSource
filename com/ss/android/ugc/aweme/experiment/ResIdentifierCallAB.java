package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("res_identifier_call_v1")
/* loaded from: classes.dex */
public final class ResIdentifierCallAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ResIdentifierCallAB$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.ResIdentifierCallAB$isEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = ResIdentifierCallAB.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("res_identifier_call_v1", "com/ss/android/ugc/aweme/experiment/ResIdentifierCallAB", "default", false));
        }
    });
}
