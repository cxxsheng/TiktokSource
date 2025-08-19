package com.bytedance.lynx.hybrid.service.impl;

import X.C1563860qgn;
import X.C1563870qgo;
import X.InterfaceC1563890qgq;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class HybridService {
    public final ConcurrentHashMap<String, C1563870qgo> LIZ = new ConcurrentHashMap<>();
    public static final C1563860qgn LIZJ = new C1563860qgn();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<HybridService>() { // from class: com.bytedance.lynx.hybrid.service.impl.HybridService$Companion$service$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ HybridService invoke() {
            return new HybridService();
        }
    });

    public final InterfaceC1563890qgq LIZIZ(Class cls, String str) {
        C1563860qgn c1563860qgn = LIZJ;
        ConcurrentHashMap<String, C1563870qgo> concurrentHashMap = this.LIZ;
        c1563860qgn.getClass();
        C1563870qgo c1563870qgoLIZ = C1563860qgn.LIZ(str, concurrentHashMap);
        String name = cls.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "clazz.name");
        InterfaceC1563890qgq interfaceC1563890qgq = c1563870qgoLIZ.LIZ.get(name);
        if (interfaceC1563890qgq == null) {
            C1563870qgo c1563870qgoLIZ2 = C1563860qgn.LIZ("hybridkit_default_bid", this.LIZ);
            String name2 = cls.getName();
            Intrinsics.checkExpressionValueIsNotNull(name2, "clazz.name");
            InterfaceC1563890qgq interfaceC1563890qgq2 = c1563870qgoLIZ2.LIZ.get(name2);
            if (!(interfaceC1563890qgq2 instanceof InterfaceC1563890qgq)) {
                return null;
            }
            return interfaceC1563890qgq2;
        }
        return interfaceC1563890qgq;
    }

    public final void LIZ(String str, Class cls, InterfaceC1563890qgq interfaceC1563890qgq) {
        C1563860qgn c1563860qgn = LIZJ;
        ConcurrentHashMap<String, C1563870qgo> concurrentHashMap = this.LIZ;
        c1563860qgn.getClass();
        C1563870qgo c1563870qgoLIZ = C1563860qgn.LIZ(str, concurrentHashMap);
        String name = cls.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "clazz.name");
        InterfaceC1563890qgq interfaceC1563890qgq2 = c1563870qgoLIZ.LIZ.get(name);
        if (interfaceC1563890qgq2 != null) {
            interfaceC1563890qgq2.onUnRegister();
        }
        String str2 = c1563870qgoLIZ.LIZIZ;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bid");
        }
        interfaceC1563890qgq.onRegister(str2);
        c1563870qgoLIZ.LIZ.put(name, interfaceC1563890qgq);
    }
}
