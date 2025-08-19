package com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes44.dex */
public final /* synthetic */ class FeedIMGreetSingleCardPagerView$initView$2 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public FeedIMGreetSingleCardPagerView$initView$2(Object obj) {
        super(1, obj, FeedIMGreetSingleCardPagerView.class, "onLongPress", "onLongPress(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str) {
        ((AbsFeedIMGreetPagerView) this.receiver).LJII();
    }
}
