package com.ss.android.ugc.aweme.feed.experiment;

import X.C385001Uv;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class FeedApiUsePostExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedApiUsePostExp$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.experiment.FeedApiUsePostExp$enable$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Boolean] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                boolean z = true;
                if (C385001Uv.LJ("ab_repo_cold_boot").LIZJ(1, "feed_use_post", "com/ss/android/ugc/aweme/feed/experiment/FeedApiUsePostExp$FeedApiUsePostExpAweme", "default") != 1) {
                    z = false;
                }
                callResult.value = Boolean.valueOf(z);
            }
            return (Boolean) callScope.getCallResult().value;
        }
    });
}
