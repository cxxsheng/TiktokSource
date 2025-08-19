package com.bytedance.android.window.shop.eventcard.handler;

import O.O;
import X.C026F;
import X.InterfaceC610270Npu;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LynxABReadHandler implements InterfaceC610270Npu {
    public static final LynxABReadHandler LIZ = new LynxABReadHandler();

    @Override // X.InterfaceC610270Npu
    public final void release() {
    }

    @Override // X.InterfaceC610270Npu
    public final Map<String, Object> LIZ(int i, Map<String, ? extends Object> params) {
        String str;
        Function1 lynxABReadHandler$handleEvent$reader$2;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params.get("ab_type");
        if ((obj instanceof String) && (str = (String) obj) != null) {
            Object obj2 = params.get("ab_keys");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.List<*>");
            List list = (List) obj2;
            if (!list.isEmpty()) {
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (!(it.next() instanceof String)) {
                        }
                    }
                }
                if (Intrinsics.areEqual(str, "host")) {
                    lynxABReadHandler$handleEvent$reader$2 = new LynxABReadHandler$handleEvent$reader$1(C026F.LIZ);
                } else if (Intrinsics.areEqual(str, "shopping")) {
                    lynxABReadHandler$handleEvent$reader$2 = new LynxABReadHandler$handleEvent$reader$2(C026F.LIZ);
                } else {
                    ECExceptionMonitor.ensureNotReachHere(new Exception(O.C("abType ", str, " not expected")));
                    return MapsKt__MapsKt.emptyMap();
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj3 : list) {
                    linkedHashMap.put(obj3, lynxABReadHandler$handleEvent$reader$2.invoke(obj3));
                }
                return linkedHashMap;
            }
            return MapsKt__MapsKt.emptyMap();
        }
        return MapsKt__MapsKt.emptyMap();
    }
}
