package com.ss.android.portrait.api;

import X.AbstractC19909312oK;
import X.C19929112rW;
import X.C19931312rs;
import X.InterfaceC997203oN;
import Y.ACallableS0S1100000_1;
import bolts.Task;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public abstract class MutablePortraitProducer extends AbstractC19909312oK {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 53));

    public final C19931312rs LJI() {
        return (C19931312rs) this.b.getValue();
    }

    public void LJIIIIZZ(ConcurrentHashMap<String, String> concurrentHashMap) {
        for (Map.Entry<String, String> entry : concurrentHashMap.entrySet()) {
            LJII(entry.getKey(), entry.getValue());
        }
    }

    @Override // X.AbstractC19909312oK
    public boolean LIZ(String str, PortraitType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C19931312rs c19931312rsLJI = LJI();
        if (str == null) {
            c19931312rsLJI.getClass();
            return false;
        }
        if (!c19931312rsLJI.LIZ.containsKey(str) && !c19931312rsLJI.LIZIZ.containsKey(str)) {
            return false;
        }
        return true;
    }

    public void LJII(String str, String str2) {
        if (str != null && LJI().LJFF(str, str2)) {
            PortraitCenterService.LJIIJ.getClass();
            PortraitCenterService portraitCenterServiceLIZ = C19929112rW.LIZ();
            portraitCenterServiceLIZ.getClass();
            if (!portraitCenterServiceLIZ.LJ.isEmpty()) {
                portraitCenterServiceLIZ.LJFF.readLock().lock();
                try {
                    Iterator<InterfaceC997203oN> it = portraitCenterServiceLIZ.LJ.iterator();
                    ArrayList arrayList = null;
                    while (it.hasNext()) {
                        InterfaceC997203oN next = it.next();
                        if (next.LIZ(str)) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(next);
                        }
                    }
                    if (arrayList != null) {
                        Task.callInBackground(new ACallableS0S1100000_1(arrayList, str, 0));
                    }
                } finally {
                    portraitCenterServiceLIZ.LJFF.readLock().unlock();
                }
            }
        }
    }
}
