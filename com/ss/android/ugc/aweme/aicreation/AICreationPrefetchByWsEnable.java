package com.ss.android.ugc.aweme.aicreation;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("ai_creation_prefetch_by_ws_enable")
/* loaded from: classes.dex */
public final class AICreationPrefetchByWsEnable {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AICreationPrefetchByWsEnable$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.aicreation.AICreationPrefetchByWsEnable$isEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = AICreationPrefetchByWsEnable.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("ai_creation_prefetch_by_ws_enable", "com/ss/android/ugc/aweme/aicreation/AICreationPrefetchByWsEnable", "ExpGroup2", false));
        }
    });
}
