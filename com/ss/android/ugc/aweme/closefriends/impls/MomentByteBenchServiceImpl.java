package com.ss.android.ugc.aweme.closefriends.impls;

import X.InterfaceC1770910w4k;
import com.ss.android.ugc.aweme.property.bytebench.MomentCameraConfiguration;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS866S0100000_35;

/* loaded from: classes30.dex */
public final class MomentByteBenchServiceImpl implements InterfaceC1770910w4k {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(199));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 254));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 253));

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1770910w4k
    public final String getFakeDualCameraConfig() {
        T fakeDualCameraConfig;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            MomentCameraConfiguration momentCameraConfiguration = (MomentCameraConfiguration) this.LIZIZ.getValue();
            if (momentCameraConfiguration != null) {
                fakeDualCameraConfig = momentCameraConfiguration.getFakeDualCameraConfig();
            } else {
                fakeDualCameraConfig = 0;
            }
            callResult.value = fakeDualCameraConfig;
        }
        return (String) callScope.getCallResult().value;
    }
}
