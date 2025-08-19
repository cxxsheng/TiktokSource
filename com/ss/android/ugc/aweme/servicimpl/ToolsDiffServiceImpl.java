package com.ss.android.ugc.aweme.servicimpl;

import X.InterfaceC810702zO;
import com.ss.android.ugc.aweme.port.in.diff.IntegrationDiffService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ToolsDiffServiceImpl implements InterfaceC810702zO {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(844));

    @Override // X.InterfaceC810702zO
    public final IntegrationDiffService LIZ() {
        Object value = this.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IntegrationDiffService) value;
    }
}
