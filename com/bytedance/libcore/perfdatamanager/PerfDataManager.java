package com.bytedance.libcore.perfdatamanager;

import X.C1273890j96;
import X.C1274580jAD;
import X.InterfaceC1273880j95;
import com.bytedance.libcore.datastore.PerfInfoType;
import com.bytedance.libcore.perfcollector.ScalpelPerfCollectorManager;
import com.squareup.wire.Message;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class PerfDataManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(205));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(206));

    public static void LIZJ(InterfaceC1273880j95 receiver) {
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Lazy lazy = LIZ;
        if (!((CopyOnWriteArrayList) lazy.getValue()).contains(receiver)) {
            ((CopyOnWriteArrayList) lazy.getValue()).add(receiver);
        }
    }

    @JvmStatic
    public static final synchronized void LIZ(List<? extends PerfInfoType> enableTypeList) {
        Intrinsics.checkNotNullParameter(enableTypeList, "enableTypeList");
        C1273890j96.LIZ.LIZ();
        for (Map.Entry entry : ((Map) LIZIZ.getValue()).entrySet()) {
            Lazy lazy = ScalpelPerfCollectorManager.LIZ;
            int iIntValue = ((Number) entry.getKey()).intValue();
            C1274580jAD perfCollector = (C1274580jAD) entry.getValue();
            Intrinsics.checkNotNullParameter(perfCollector, "perfCollector");
            ((ConcurrentHashMap) ScalpelPerfCollectorManager.LIZ.getValue()).put(Integer.valueOf(iIntValue), perfCollector);
        }
        Iterator<T> it = enableTypeList.iterator();
        while (it.hasNext()) {
            C1274580jAD c1274580jAD = (C1274580jAD) ((Map) LIZIZ.getValue()).get(Integer.valueOf(((PerfInfoType) it.next()).getValue()));
            if (c1274580jAD != null) {
                c1274580jAD.init();
                c1274580jAD.start();
            }
        }
    }

    @JvmStatic
    public static final void LIZIZ(long j, PerfInfoType dataType, Message<?, ?> message) {
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Intrinsics.checkNotNullParameter(message, "message");
        Iterator it = ((CopyOnWriteArrayList) LIZ.getValue()).iterator();
        while (it.hasNext()) {
            ((InterfaceC1273880j95) it.next()).LIZ(j, dataType, message);
        }
    }
}
