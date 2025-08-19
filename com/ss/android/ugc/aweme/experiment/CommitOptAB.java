package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("commit_opt_ab")
/* loaded from: classes.dex */
public final class CommitOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.CommitOptAB$commitConfig$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "commit_opt_ab", 31744, 0));
        }
    });
}
