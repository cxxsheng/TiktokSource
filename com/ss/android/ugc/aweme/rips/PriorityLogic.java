package com.ss.android.ugc.aweme.rips;

import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class PriorityLogic<state extends State> extends BasicPriorityLogic<state> {
    public int priorityState;

    public static /* synthetic */ void getPriorityState$annotations() {
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public final int checkPriorityState() {
        return this.priorityState;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic
    public boolean requestToHide() {
        this.priorityState = 0;
        return requestCheckPriority();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic
    public boolean requestToShow() {
        this.priorityState = 1;
        return requestCheckPriority();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PriorityLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.priorityState = -1;
    }
}
