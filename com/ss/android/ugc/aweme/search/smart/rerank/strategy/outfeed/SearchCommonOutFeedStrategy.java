package com.ss.android.ugc.aweme.search.smart.rerank.strategy.outfeed;

import X.C1212840hYd;
import X.InterfaceC1211170hVw;
import X.InterfaceC1212850hYe;
import com.ss.android.ugc.aweme.search.smart.rerank.strategy.SearchSmartTrigger;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchCommonOutFeedStrategy implements InterfaceC1211170hVw {
    public final C1212840hYd LIZ;
    public final Lazy LIZIZ;

    public SearchCommonOutFeedStrategy(C1212840hYd searchSmartConfig) {
        Intrinsics.checkNotNullParameter(searchSmartConfig, "searchSmartConfig");
        this.LIZ = searchSmartConfig;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 950));
    }

    @Override // X.InterfaceC1211170hVw
    public final void LIZ(SearchSmartTrigger trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        List<SearchSmartTrigger> list = this.LIZ.LJFF;
        if (list != null && list.contains(trigger)) {
            ((InterfaceC1212850hYe) this.LIZIZ.getValue()).LIZIZ();
        }
        List<SearchSmartTrigger> list2 = this.LIZ.LJ;
        if (list2 != null && list2.contains(trigger)) {
            ((InterfaceC1212850hYe) this.LIZIZ.getValue()).LIZ(trigger.getTrigger());
        }
    }
}
