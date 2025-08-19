package com.ss.android.ugc.aweme.rips;

import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class RipsViewPagerLogic<state extends State> extends NestedRipsLogic<state> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RipsViewPagerLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }
}
