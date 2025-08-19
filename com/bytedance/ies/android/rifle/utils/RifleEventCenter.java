package com.bytedance.ies.android.rifle.utils;

import X.C1515000pPz;
import X.InterfaceC1513470pNW;
import X.InterfaceC1515020pQ1;
import com.bytedance.ies.android.rifle.initializer.bridge.EventType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes26.dex */
public final class RifleEventCenter {
    public static final /* synthetic */ KProperty[] LIZIZ;
    public static final Lazy LIZJ;
    public static final C1515000pPz LIZLLL;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 16));

    public final Map<EventType, ArrayList<InterfaceC1515020pQ1<InterfaceC1513470pNW>>> LIZIZ() {
        Lazy lazy = this.LIZ;
        KProperty[] kPropertyArr = LIZIZ;
        return (Map) lazy.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(RifleEventCenter.class), "eventObserverMap", "getEventObserverMap()Ljava/util/Map;");
        Reflection.property1(propertyReference1Impl);
        LIZIZ = new KProperty[]{propertyReference1Impl};
        LIZLLL = new C1515000pPz();
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(138));
    }

    public final synchronized void LIZLLL(EventType eventType, InterfaceC1515020pQ1<InterfaceC1513470pNW> interfaceC1515020pQ1) {
        ArrayList<InterfaceC1515020pQ1<InterfaceC1513470pNW>> arrayList = LIZIZ().get(eventType);
        if (arrayList != null) {
            if (arrayList.contains(interfaceC1515020pQ1)) {
                arrayList.remove(interfaceC1515020pQ1);
            }
        }
    }

    public final synchronized boolean LIZ(EventType eventType, InterfaceC1513470pNW interfaceC1513470pNW) {
        ArrayList<InterfaceC1515020pQ1<InterfaceC1513470pNW>> arrayList = LIZIZ().get(eventType);
        if (arrayList == null || arrayList.size() <= 0) {
            return false;
        }
        ArrayList<InterfaceC1515020pQ1<InterfaceC1513470pNW>> arrayList2 = LIZIZ().get(eventType);
        if (arrayList2 != null) {
            Iterator<InterfaceC1515020pQ1<InterfaceC1513470pNW>> it = arrayList2.iterator();
            while (it.hasNext()) {
                it.next().LIZ(interfaceC1513470pNW);
            }
        }
        return true;
    }

    public final synchronized void LIZJ(EventType eventType, InterfaceC1515020pQ1<InterfaceC1513470pNW> interfaceC1515020pQ1, Map<EventType, ArrayList<InterfaceC1515020pQ1<InterfaceC1513470pNW>>> map) {
        ArrayList<InterfaceC1515020pQ1<InterfaceC1513470pNW>> arrayList = map.get(eventType);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            map.put(eventType, arrayList);
        }
        if (!arrayList.contains(interfaceC1515020pQ1)) {
            arrayList.add(interfaceC1515020pQ1);
        }
    }
}
