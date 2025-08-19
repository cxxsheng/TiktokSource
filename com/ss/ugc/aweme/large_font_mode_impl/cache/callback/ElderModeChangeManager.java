package com.ss.ugc.aweme.large_font_mode_impl.cache.callback;

import X.C0IVA;
import X.InterfaceC1243530iM8;
import com.bytedance.timonbase.scene.ScenesDetector;
import com.bytedance.timonbase.scene.SensesUpdateBroadcastReceiver;
import com.bytedance.timonkit.Timon;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

/* loaded from: classes21.dex */
public final class ElderModeChangeManager {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(988));

    public final void LIZ(boolean z) {
        Iterator it = ((List) this.LIZ.getValue()).iterator();
        while (it.hasNext()) {
            ((InterfaceC1243530iM8) it.next()).LIZ(z);
        }
        boolean z2 = Timon.LIZ;
        boolean z3 = ScenesDetector.LIZ;
        if (ScenesDetector.LJIIIZ()) {
            C0IVA c0iva = SensesUpdateBroadcastReceiver.LIZJ;
            Boolean boolValueOf = Boolean.valueOf(z);
            c0iva.getClass();
            C0IVA.LIZ(4, boolValueOf);
        }
    }
}
