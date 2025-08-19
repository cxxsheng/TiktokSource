package com.bytedance.tools.kcp.modelx.runtime.internal.util;

import X.C21247217yd;
import X.InterfaceC21248117ym;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class FlexMutableMapProxy<K, V> extends MutableMapProxy<FlexDataNode, K, V> {
    public static FlexDataNode lambda$semisugar$_init_$lambda$1$0(Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return C21247217yd.LIZ(it);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FlexMutableMapProxy(Map<K, FlexDataNode> map, InterfaceC21248117ym<?> valueMeta) {
        this(map, new AObjectS332S0100000_43(valueMeta, 164), new AObjectS134S0000000_43(89));
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(valueMeta, "valueMeta");
    }

    public static Object lambda$semisugar$_init_$lambda$0$0(InterfaceC21248117ym interfaceC21248117ym, FlexDataNode it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof ReflectiveFlexDataNode) {
            ReflectiveFlexDataNode reflectiveFlexDataNode = (ReflectiveFlexDataNode) it;
            if (interfaceC21248117ym.LIZ().isAssignableFrom(reflectiveFlexDataNode.flexInstance.getClass())) {
                Object obj = reflectiveFlexDataNode.flexInstance;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type V of com.bytedance.tools.kcp.modelx.runtime.internal.util.FlexMutableMapProxy");
                return obj;
            }
            Object objLIZLLL = interfaceC21248117ym.LIZLLL(it);
            Intrinsics.checkNotNull(objLIZLLL, "null cannot be cast to non-null type V of com.bytedance.tools.kcp.modelx.runtime.internal.util.FlexMutableMapProxy");
            return objLIZLLL;
        }
        Object objLIZLLL2 = interfaceC21248117ym.LIZLLL(it);
        Intrinsics.checkNotNull(objLIZLLL2, "null cannot be cast to non-null type V of com.bytedance.tools.kcp.modelx.runtime.internal.util.FlexMutableMapProxy");
        return objLIZLLL2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlexMutableMapProxy(Map<K, FlexDataNode> map, Function1<? super FlexDataNode, ? extends V> mapElement, Function1<? super V, ? extends FlexDataNode> unmapElement) {
        super(map, mapElement, unmapElement);
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(mapElement, "mapElement");
        Intrinsics.checkNotNullParameter(unmapElement, "unmapElement");
    }
}
