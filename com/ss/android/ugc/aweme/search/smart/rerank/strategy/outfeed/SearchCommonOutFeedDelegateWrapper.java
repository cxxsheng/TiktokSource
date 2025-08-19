package com.ss.android.ugc.aweme.search.smart.rerank.strategy.outfeed;

import X.InterfaceC1211170hVw;
import com.ss.android.ugc.aweme.search.smart.rerank.strategy.SearchSmartTrigger;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchCommonOutFeedDelegateWrapper implements InterfaceC1211170hVw {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(807));

    @Override // X.InterfaceC1211170hVw
    public final void LIZ(SearchSmartTrigger trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Iterator it = ((Map) this.LIZ.getValue()).entrySet().iterator();
        while (it.hasNext()) {
            ((InterfaceC1211170hVw) ((Map.Entry) it.next()).getValue()).LIZ(trigger);
        }
    }
}
