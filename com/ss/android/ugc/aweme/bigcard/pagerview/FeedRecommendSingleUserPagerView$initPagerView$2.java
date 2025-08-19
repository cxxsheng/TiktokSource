package com.ss.android.ugc.aweme.bigcard.pagerview;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes33.dex */
public final /* synthetic */ class FeedRecommendSingleUserPagerView$initPagerView$2 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public FeedRecommendSingleUserPagerView$initPagerView$2(Object obj) {
        super(1, obj, FeedRecommendSingleUserPagerView.class, "onLongPress", "onLongPress(Ljava/lang/String;)V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str) {
        ((FeedRecommendSingleUserPagerView) this.receiver).LJIIIIZZ(str);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }
}
