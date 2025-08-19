package com.ss.aweme.paas;

import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class AwemePaasTargetUtilsKt {
    public static final int getCurrentAppTarget() {
        IAwemePaasTarget iAwemePaasTargetLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAwemePaasTarget.class, false);
        if (serviceFromMap != null) {
            iAwemePaasTargetLIZIZ = (IAwemePaasTarget) serviceFromMap;
        } else {
            iAwemePaasTargetLIZIZ = APDouyinTarget.LIZIZ();
        }
        iAwemePaasTargetLIZIZ.LIZ();
        return 1;
    }

    public static final <T> T call(Function1<? super CallScope<T>, ? extends CallResult<T>> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return block.invoke(new CallScope()).value;
    }
}
