package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.feedview;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes20.dex */
public final /* synthetic */ class SearchAiLegacyFeedViewModule$lastCardListener$2$1 extends FunctionReferenceImpl implements Function3<Integer, Integer, Integer, Unit> {
    public SearchAiLegacyFeedViewModule$lastCardListener$2$1(Object obj) {
        super(3, obj, SearchAiLegacyFeedViewModule.class, "lastCardListener", "lastCardListener(III)V", 0);
    }

    public final void invoke(int i, int i2, int i3) {
        ((SearchAiLegacyFeedViewModule) this.receiver).T0();
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Integer num3) {
        invoke(num.intValue(), num2.intValue(), num3.intValue());
        return Unit.INSTANCE;
    }
}
