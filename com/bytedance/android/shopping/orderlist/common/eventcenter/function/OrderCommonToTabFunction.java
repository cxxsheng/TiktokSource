package com.bytedance.android.shopping.orderlist.common.eventcenter.function;

import X.C0E16;
import X.C0E62;
import X.C0E64;
import X.C0E66;
import X.C0E67;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes53.dex */
public final class OrderCommonToTabFunction extends C0E64 {
    public final C0E16 LIZ;

    public OrderCommonToTabFunction(C0E16 ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.LIZ = ability;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlin.Pair] */
    @Override // X.C0E64
    public final C0E66 LIZJ(C0E62 input) {
        Intrinsics.checkNotNullParameter(input, "input");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new Pair(Boolean.TRUE, null);
        OrderCommonErrorMonitorKt.LIZJ(this.LIZ.LJI(), "OrderCommonToTabFunction-doExecuteSync", new ALambdaS281S0300000_7(input, (C0E62) this, (OrderCommonToTabFunction) objectRef, (Ref.ObjectRef<Pair<Boolean, String>>) 50));
        if (((Boolean) ((Pair) objectRef.element).getFirst()).booleanValue()) {
            return C0E67.LIZJ(false, null, null, 7);
        }
        return C0E67.LIZ(false, false, (String) ((Pair) objectRef.element).getSecond(), null, null, 57);
    }
}
