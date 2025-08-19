package com.bytedance.sdk.xbridge.cn.websocket.utils;

import X.InterfaceC518480KEx;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class SocketManager {
    public static final HashMap<String, HashMap<String, ? super InterfaceC518480KEx>> LIZ = new HashMap<>();
    public static final Lazy<SocketManager> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(38));

    public static void LIZIZ(String str, String str2) {
        HashMap<String, HashMap<String, ? super InterfaceC518480KEx>> map = LIZ;
        synchronized (map) {
            HashMap<String, ? super InterfaceC518480KEx> map2 = map.get(str);
            if (map2 != null) {
                map2.remove(str2);
            }
            HashMap<String, ? super InterfaceC518480KEx> map3 = map.get(str);
            if (map3 != null && map3.isEmpty()) {
                map.remove(str);
            }
        }
    }

    public static List LIZ(String str, String str2) {
        Unit unit;
        InterfaceC518480KEx interfaceC518480KEx;
        HashMap<String, HashMap<String, ? super InterfaceC518480KEx>> map = LIZ;
        synchronized (map) {
            ArrayList arrayList = new ArrayList();
            if (str2 != null) {
                HashMap<String, ? super InterfaceC518480KEx> map2 = map.get(str);
                if (map2 == null) {
                    return null;
                }
                InterfaceC518480KEx interfaceC518480KEx2 = map2.get(str2);
                if (interfaceC518480KEx2 instanceof InterfaceC518480KEx) {
                    interfaceC518480KEx = interfaceC518480KEx2;
                } else {
                    interfaceC518480KEx = null;
                }
                if (interfaceC518480KEx == null) {
                    return null;
                }
                arrayList.add(interfaceC518480KEx);
            } else {
                HashMap<String, ? super InterfaceC518480KEx> map3 = map.get(str);
                if (map3 != null) {
                    for (InterfaceC518480KEx interfaceC518480KEx3 : map3.values()) {
                        Intrinsics.checkNotNull(interfaceC518480KEx3, "null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.websocket.utils.IWebSocketTask");
                        arrayList.add(interfaceC518480KEx3);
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
