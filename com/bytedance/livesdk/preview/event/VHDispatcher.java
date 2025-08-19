package com.bytedance.livesdk.preview.event;

import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class VHDispatcher {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(625));

    public final void onEvent(VHEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator it = ((List) this.LIZ.getValue()).iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(event);
        }
    }
}
