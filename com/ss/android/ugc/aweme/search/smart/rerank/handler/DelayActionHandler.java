package com.ss.android.ugc.aweme.search.smart.rerank.handler;

import X.AbstractC1213220hZF;
import X.C1212920hYl;
import X.C1213000hYt;
import X.C1213190hZC;
import X.InterfaceC1213200hZD;
import X.InterfaceC1213230hZG;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes19.dex */
public final class DelayActionHandler extends AbstractC1213220hZF<C1213000hYt> {
    public final InterfaceC1213200hZD LIZ;
    public final long LIZIZ;

    public DelayActionHandler(C1212920hYl c1212920hYl, long j) {
        this.LIZ = c1212920hYl;
        this.LIZIZ = j;
    }

    @Override // X.AbstractC1213220hZF
    public final void LIZ(C1213190hZC<C1213000hYt> chain, InterfaceC1213230hZG<C1213190hZC<C1213000hYt>> interfaceC1213230hZG) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        InterfaceC1213200hZD interfaceC1213200hZD = this.LIZ;
        if (interfaceC1213200hZD != null) {
            interfaceC1213200hZD.LIZ();
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new DelayActionHandler$handle$1(this, chain, interfaceC1213230hZG, null), 3, null);
    }
}
