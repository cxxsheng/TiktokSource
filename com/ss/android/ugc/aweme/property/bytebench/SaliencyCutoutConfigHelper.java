package com.ss.android.ugc.aweme.property.bytebench;

import X.C743850Szs;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;

/* loaded from: classes42.dex */
public final class SaliencyCutoutConfigHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(433));

    public static String LIZJ(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "server" : "default" : "mobile_l" : "mobile_m" : "mobile_s";
    }

    public static SaliencyCutoutConfig LIZIZ() {
        return (SaliencyCutoutConfig) LIZ.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, java.lang.Integer] */
    public static boolean LIZ() {
        int iSaliencyCutoutType;
        long jCurrentTimeMillis = System.currentTimeMillis();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        boolean z = false;
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            SaliencyCutoutConfig saliencyCutoutConfigLIZIZ = LIZIZ();
            if (saliencyCutoutConfigLIZIZ != null) {
                iSaliencyCutoutType = saliencyCutoutConfigLIZIZ.saliencyCutoutType();
            } else {
                iSaliencyCutoutType = 0;
            }
            callResult.value = Integer.valueOf(iSaliencyCutoutType);
        }
        int iIntValue = ((Number) callScope.getCallResult().value).intValue();
        if (iIntValue == 1 || iIntValue == 2 || iIntValue == 3) {
            z = true;
        }
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("strategy:");
        sb.append(iIntValue);
        sb.append(" enable:");
        sb.append(z);
        sb.append(", cost=");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        c743850Szs.LJIILIIL("SaliencyCutout", "enableDownloadSaliencyCutout", StringBuilderCache.release(sb));
        return z;
    }
}
