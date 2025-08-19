package com.bytedance.tools.kcp.modelx.runtime.internal.util;

import X.C21247217yd;
import X.InterfaceC21248117ym;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class FlexMutableListProxy<E> extends MutableListProxy<FlexDataNode, E> {
    public FlexMutableListProxy() {
        throw null;
    }

    public static FlexDataNode lambda$semisugar$_init_$lambda$1$0(Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return C21247217yd.LIZ(it);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlexMutableListProxy(List<FlexDataNode> list, InterfaceC21248117ym<?> meta) {
        super(list, new AObjectS332S0100000_43(meta, 163), new AObjectS134S0000000_43(88));
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(meta, "meta");
    }

    public static Object lambda$semisugar$_init_$lambda$0$0(InterfaceC21248117ym interfaceC21248117ym, FlexDataNode it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof ReflectiveFlexDataNode) {
            ReflectiveFlexDataNode reflectiveFlexDataNode = (ReflectiveFlexDataNode) it;
            if (interfaceC21248117ym.LIZ().isAssignableFrom(reflectiveFlexDataNode.flexInstance.getClass())) {
                Object obj = reflectiveFlexDataNode.flexInstance;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type E of com.bytedance.tools.kcp.modelx.runtime.internal.util.FlexMutableListProxy");
                return obj;
            }
            Object objLIZLLL = interfaceC21248117ym.LIZLLL(it);
            Intrinsics.checkNotNull(objLIZLLL, "null cannot be cast to non-null type E of com.bytedance.tools.kcp.modelx.runtime.internal.util.FlexMutableListProxy");
            return objLIZLLL;
        }
        Object objLIZLLL2 = interfaceC21248117ym.LIZLLL(it);
        Intrinsics.checkNotNull(objLIZLLL2, "null cannot be cast to non-null type E of com.bytedance.tools.kcp.modelx.runtime.internal.util.FlexMutableListProxy");
        return objLIZLLL2;
    }
}
