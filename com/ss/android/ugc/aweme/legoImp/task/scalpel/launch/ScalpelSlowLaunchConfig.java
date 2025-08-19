package com.ss.android.ugc.aweme.legoImp.task.scalpel.launch;

import X.C1273210j80;
import X.InterfaceC1273250j84;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes21.dex */
public final class ScalpelSlowLaunchConfig implements InterfaceC1273250j84 {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1289));

    @Override // X.InterfaceC1273250j84
    public final int LIZ() {
        return ((C1273210j80) this.LIZ.getValue()).LIZIZ();
    }

    @Override // X.InterfaceC1273250j84
    public final long LIZIZ() {
        return ((C1273210j80) this.LIZ.getValue()).LIZJ();
    }

    @Override // X.InterfaceC1273250j84
    public final long LIZJ() {
        return ((C1273210j80) this.LIZ.getValue()).LIZ();
    }

    public final long LJ() {
        return ((C1273210j80) this.LIZ.getValue()).LIZLLL();
    }

    public final boolean LIZLLL() {
        if (!StringsKt__StringsJVMKt.endsWith$default(String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode()), "9900", false, 2, null)) {
            return false;
        }
        return true;
    }
}
