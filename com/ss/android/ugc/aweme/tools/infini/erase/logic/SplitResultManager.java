package com.ss.android.ugc.aweme.tools.infini.erase.logic;

import X.InterfaceC1375780lnR;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class SplitResultManager {
    public final String LIZ;
    public CompositeDisposable LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public final HashMap<String, ArrayList<InterfaceC1375780lnR>> LIZIZ() {
        return (HashMap) this.LIZLLL.getValue();
    }

    public SplitResultManager(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.LIZ = creationId;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(185));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(964));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(657));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final X.C1375770lnQ r19, X.InterfaceC1375780lnR r20) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.erase.logic.SplitResultManager.LIZ(X.0lnQ, X.0lnR):void");
    }

    public final void LIZJ(int i, String str, String str2) {
        ArrayList<InterfaceC1375780lnR> arrayList = LIZIZ().get(str);
        if (arrayList != null) {
            Iterator<InterfaceC1375780lnR> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().LJLL(i, str, str2);
            }
        }
        LIZIZ().remove(str);
    }
}
