package com.ss.android.ugc.aweme.rips;

import X.InterfaceC1738350vEE;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class NestedRipsLogic<state extends State> extends BasicRipsLogic<state> {
    public void onAllChildrenActive() {
    }

    public void onChildrenActive(InterfaceC1738350vEE logic, int i, DisplayTiming displayTiming) {
        Intrinsics.checkNotNullParameter(logic, "logic");
        Intrinsics.checkNotNullParameter(displayTiming, "displayTiming");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedRipsLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }
}
