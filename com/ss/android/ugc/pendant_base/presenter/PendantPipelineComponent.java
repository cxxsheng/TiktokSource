package com.ss.android.ugc.pendant_base.presenter;

import X.AbstractC1133610fUq;
import X.C1126400fJD;
import X.C1133640fUt;
import X.C1133650fUu;
import X.C537801wT;
import X.InterfaceC1125270fHO;
import X.InterfaceC1130990fQc;
import Y.ACallableS412S0100000_25;
import bolts.Task;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PendantPipelineComponent extends AbstractC1133610fUq implements InterfaceC1130990fQc {
    @Override // X.AbstractC1133610fUq
    public final void LLJJJIL() {
        List<InterfaceC1125270fHO> listLIZLLL = this.a.LIZLLL();
        if (listLIZLLL != null) {
            for (Object obj : listLIZLLL) {
                if (!Intrinsics.areEqual(obj, this) && (obj instanceof AbstractC1133610fUq)) {
                    ((AbstractC1133610fUq) obj).LLJJJIL();
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PendantPipelineComponent(C1126400fJD pContext_) {
        super(pContext_);
        Intrinsics.checkNotNullParameter(pContext_, "pContext_");
    }

    @Override // X.AbstractC1133610fUq
    public final void LJLLJ(C1133640fUt c1133640fUt) {
        ALambdaS550S0200000_25 aLambdaS550S0200000_25 = new ALambdaS550S0200000_25(this, c1133640fUt, 93);
        if (C537801wT.LIZ()) {
            aLambdaS550S0200000_25.invoke();
        } else {
            Task.call(new ACallableS412S0100000_25((Function0) aLambdaS550S0200000_25, 37), Task.UI_THREAD_EXECUTOR);
        }
    }

    @Override // X.AbstractC1133610fUq
    public final void LLJJIII(C1133650fUu c1133650fUu) {
        ALambdaS550S0200000_25 aLambdaS550S0200000_25 = new ALambdaS550S0200000_25(this, c1133650fUu, 92);
        if (C537801wT.LIZ()) {
            aLambdaS550S0200000_25.invoke();
        } else {
            Task.call(new ACallableS412S0100000_25((Function0) aLambdaS550S0200000_25, 37), Task.UI_THREAD_EXECUTOR);
        }
    }

    @Override // X.InterfaceC1130990fQc
    public final void LJLJLJ(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        List<InterfaceC1125270fHO> listLIZLLL = this.a.LIZLLL();
        if (listLIZLLL != null) {
            for (InterfaceC1125270fHO interfaceC1125270fHO : listLIZLLL) {
                if (!Intrinsics.areEqual(interfaceC1125270fHO, this) && (interfaceC1125270fHO instanceof AbstractC1133610fUq)) {
                    interfaceC1125270fHO.getClass();
                }
            }
        }
    }
}
