package com.bytedance.aweme.smart_client_api.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("pitaya_preload_opt")
/* loaded from: classes21.dex */
public final class SmartClientPitayaPreloadOpt {
    public static final Lazy LIZ;

    public static final boolean getValue() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    static {
        new SmartClientPitayaPreloadOpt();
        LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(10));
    }
}
