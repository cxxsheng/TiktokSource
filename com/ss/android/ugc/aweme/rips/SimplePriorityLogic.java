package com.ss.android.ugc.aweme.rips;

import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class SimplePriorityLogic<state extends State> extends BasicPriorityLogic<state> {
    public abstract boolean shouldShow();

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public final int checkPriorityState() {
        if (shouldShow()) {
            return 1;
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimplePriorityLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }
}
