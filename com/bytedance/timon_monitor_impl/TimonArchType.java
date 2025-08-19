package com.bytedance.timon_monitor_impl;

import X.C0ITF;
import X.C1246150iQM;
import X.InterfaceC1246220iQT;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class TimonArchType implements InterfaceC1246220iQT {
    public final C0ITF[] LIZ;
    public final Lazy LIZIZ;

    public TimonArchType() {
        C0ITF[] c0itfArr = new C0ITF[6];
        int i = 0;
        do {
            c0itfArr[i] = null;
            i++;
        } while (i < 6);
        this.LIZ = c0itfArr;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(345));
    }

    @Override // X.InterfaceC1246220iQT
    public final boolean LIZIZ(Class<? extends C0ITF> cls) {
        int iLIZ = C1246150iQM.LIZ(cls);
        if (iLIZ != -1) {
            if (this.LIZ[iLIZ] != null) {
                return true;
            }
            return false;
        }
        return ((ConcurrentHashMap) this.LIZIZ.getValue()).contains(cls);
    }

    @Override // X.InterfaceC1246220iQT
    public final C0ITF get(Class<? extends C0ITF> cls) {
        int iLIZ = C1246150iQM.LIZ(cls);
        if (iLIZ != -1) {
            return this.LIZ[iLIZ];
        }
        return (C0ITF) ((ConcurrentHashMap) this.LIZIZ.getValue()).get(cls);
    }

    @Override // X.InterfaceC1246220iQT
    public final void LIZ(Class<? extends C0ITF> cls, C0ITF c0itf) {
        int iLIZ = C1246150iQM.LIZ(cls);
        if (iLIZ != -1) {
            this.LIZ[iLIZ] = c0itf;
        } else {
            ((ConcurrentHashMap) this.LIZIZ.getValue()).put(cls, c0itf);
        }
    }
}
