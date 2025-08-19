package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("feed_refresh_animation_optimize")
/* loaded from: classes.dex */
public final class FeedRefreshAnimOptExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedRefreshAnimOptExperiment$open$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.FeedRefreshAnimOptExperiment$open$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Boolean] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_refresh_animation_optimize", 31744, false));
            }
            return (Boolean) callScope.getCallResult().value;
        }
    });

    @JvmStatic
    public static final boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
