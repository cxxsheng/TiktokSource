package com.ss.android.ugc.aweme.im.share.sharelist.strategy;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.share.sharelist.strategy.ShareContactStrategyParser", f = "ShareContactStrategyParser.kt", i = {0, 1}, l = {248, 253}, m = "loadMoreInternal", n = {"this", "this"}, s = {"L$0", "L$0"})
/* loaded from: classes47.dex */
public final class ShareContactStrategyParser$loadMoreInternal$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ShareContactStrategyParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareContactStrategyParser$loadMoreInternal$1(ShareContactStrategyParser shareContactStrategyParser, Continuation<? super ShareContactStrategyParser$loadMoreInternal$1> continuation) {
        super(continuation);
        this.this$0 = shareContactStrategyParser;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJI(this);
    }
}
