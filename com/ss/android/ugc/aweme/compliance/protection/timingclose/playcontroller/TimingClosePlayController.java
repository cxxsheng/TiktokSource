package com.ss.android.ugc.aweme.compliance.protection.timingclose.playcontroller;

import X.InterfaceC1319060kJx;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

/* loaded from: classes22.dex */
public final class TimingClosePlayController {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(114));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(247));

    public final boolean LIZ() {
        List list = (List) this.LIZ.getValue();
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((InterfaceC1319060kJx) it.next()).LIZ()) {
                return true;
            }
        }
        return false;
    }

    public final void LIZIZ() {
        for (InterfaceC1319060kJx interfaceC1319060kJx : (List) this.LIZ.getValue()) {
            if (interfaceC1319060kJx.tryPause()) {
                ((HashSet) this.LIZIZ.getValue()).add(interfaceC1319060kJx);
            }
        }
    }
}
