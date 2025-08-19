package com.ss.android.ugc.aweme.external.ability;

import X.InterfaceC1883220yzt;
import X.InterfaceC544340LGj;
import com.ss.android.ugc.aweme.property.CreativeMobSupportExternalInterceptor;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CreativeMonitorInterceptorDelegate implements InterfaceC1883220yzt {
    public static final CreativeMonitorInterceptorDelegate LIZ = new CreativeMonitorInterceptorDelegate();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(130));

    @Override // X.InterfaceC1883220yzt
    public final boolean beforeInterceptor(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (!CreativeMobSupportExternalInterceptor.LIZ()) {
            return false;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) LIZIZ.getValue();
        if (!(copyOnWriteArrayList instanceof Collection) || !copyOnWriteArrayList.isEmpty()) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC544340LGj) it.next()).beforeInterceptor(eventName);
            }
        }
        return false;
    }

    @Override // X.InterfaceC1883220yzt
    public final boolean interceptor(String eventName, Map<String, String> paramsMap) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        if (!CreativeMobSupportExternalInterceptor.LIZ()) {
            return false;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) LIZIZ.getValue();
        if (!(copyOnWriteArrayList instanceof Collection) || !copyOnWriteArrayList.isEmpty()) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC544340LGj) it.next()).interceptor(eventName, paramsMap);
            }
        }
        return false;
    }
}
