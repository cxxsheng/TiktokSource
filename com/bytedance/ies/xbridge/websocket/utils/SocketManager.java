package com.bytedance.ies.xbridge.websocket.utils;

import X.InterfaceC1507040pD9;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class SocketManager {
    public static final HashMap<String, HashMap<String, ? super InterfaceC1507040pD9>> LIZ = new HashMap<>();
    public static final Lazy<SocketManager> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(181));

    public static void LIZIZ(String str, String str2) {
        HashMap<String, HashMap<String, ? super InterfaceC1507040pD9>> map = LIZ;
        synchronized (map) {
            HashMap<String, ? super InterfaceC1507040pD9> map2 = map.get(str);
            if (map2 != null) {
                map2.remove(str2);
            }
            HashMap<String, ? super InterfaceC1507040pD9> map3 = map.get(str);
            if (map3 != null && map3.isEmpty()) {
                map.remove(str);
            }
        }
    }

    public static List LIZ(String str, String str2) {
        Unit unit;
        InterfaceC1507040pD9 interfaceC1507040pD9;
        HashMap<String, HashMap<String, ? super InterfaceC1507040pD9>> map = LIZ;
        synchronized (map) {
            ArrayList arrayList = new ArrayList();
            if (str2 != null) {
                HashMap<String, ? super InterfaceC1507040pD9> map2 = map.get(str);
                if (map2 == null) {
                    return null;
                }
                InterfaceC1507040pD9 interfaceC1507040pD92 = map2.get(str2);
                if (interfaceC1507040pD92 instanceof InterfaceC1507040pD9) {
                    interfaceC1507040pD9 = interfaceC1507040pD92;
                } else {
                    interfaceC1507040pD9 = null;
                }
                if (interfaceC1507040pD9 == null) {
                    return null;
                }
                arrayList.add(interfaceC1507040pD9);
            } else {
                HashMap<String, ? super InterfaceC1507040pD9> map3 = map.get(str);
                if (map3 != null) {
                    for (InterfaceC1507040pD9 interfaceC1507040pD93 : map3.values()) {
                        Intrinsics.checkNotNull(interfaceC1507040pD93, "null cannot be cast to non-null type com.bytedance.ies.xbridge.websocket.utils.IWebSocketTask");
                        arrayList.add(interfaceC1507040pD93);
                    }
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    return null;
                }
            }
            return arrayList;
        }
    }
}
