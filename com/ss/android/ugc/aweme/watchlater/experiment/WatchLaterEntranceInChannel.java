package com.ss.android.ugc.aweme.watchlater.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("watch_later_enable_in_channel")
/* loaded from: classes36.dex */
public final class WatchLaterEntranceInChannel {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(898));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(900));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(899));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(901));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(897));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy((WatchLaterEntranceInChannel$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.watchlater.experiment.WatchLaterEntranceInChannel$value$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Integer] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = ABManager.getInstance().getIntValue(true, "watch_later_enable_in_channel", 31744, -1);
            if (intValue == -1) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = 0;
                }
                intValue = ((Number) callScope.getCallResult().value).intValue();
            }
            return Integer.valueOf(intValue);
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZLLL.getValue()).booleanValue();
    }
}
