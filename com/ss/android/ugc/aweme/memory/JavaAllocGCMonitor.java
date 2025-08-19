package com.ss.android.ugc.aweme.memory;

import X.C1261920ipn;
import X.C1261950ipq;
import X.C1262160iqB;
import X.C969020bDN;
import com.ss.android.ugc.aweme.experiment.JavaAllocGCMonitorAB;
import com.ss.android.ugc.aweme.interfaces.IMemoryMonitor;
import java.util.HashSet;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes21.dex */
public final class JavaAllocGCMonitor extends C1261920ipn {
    public static final HashSet<String> LIZIZ = new HashSet<String>() { // from class: com.ss.android.ugc.aweme.memory.JavaAllocGCMonitor.1
        {
            add("gc");
        }
    };

    @Override // X.C1261920ipn, X.InterfaceC1262360iqV
    public final IMemoryMonitor.Type getType() {
        return IMemoryMonitor.Type.JavaAllocGC;
    }

    @Override // X.C1261920ipn, X.InterfaceC1262360iqV
    public final void stop() {
        super.stop();
        C1261950ipq.LIZ = "gc";
    }

    @Override // X.C1261920ipn, X.InterfaceC1262360iqV
    public final C969020bDN LIZJ() {
        return JavaAllocGCMonitorAB.LIZ().LIZ();
    }

    @Override // X.C1261920ipn
    public final C1262160iqB LIZLLL() {
        return new C1262160iqB(true, JavaAllocGCMonitorAB.LIZ().LIZIZ(), JavaAllocGCMonitorAB.LIZ().LIZJ(), JavaAllocGCMonitorAB.LIZ().LJII(), JavaAllocGCMonitorAB.LIZ().LJIIIIZZ());
    }

    @Override // X.C1261920ipn, X.InterfaceC1262360iqV
    public final boolean isEnable(String str) {
        if (!((Boolean) JavaAllocGCMonitorAB.LIZJ.getValue()).booleanValue() || RangesKt___RangesKt.random(new IntRange(0, 10000), Random.Default) >= JavaAllocGCMonitorAB.LIZ().LJI()) {
            return false;
        }
        if (!LIZIZ.contains(str) && (str == null || !str.startsWith("gc_"))) {
            return false;
        }
        return true;
    }
}
