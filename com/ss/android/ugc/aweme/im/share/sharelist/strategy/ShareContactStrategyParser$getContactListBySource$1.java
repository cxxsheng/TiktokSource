package com.ss.android.ugc.aweme.im.share.sharelist.strategy;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.share.sharelist.strategy.ShareContactStrategyParser", f = "ShareContactStrategyParser.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 2, 2}, l = {218, 221, 226}, m = "getContactListBySource", n = {"this", "source", "excludeContacts", "filterList", "sourceMap", "count", "source", "sourceMap", "count", "result", "errorInfo"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1"})
/* loaded from: classes47.dex */
public final class ShareContactStrategyParser$getContactListBySource$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ShareContactStrategyParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareContactStrategyParser$getContactListBySource$1(ShareContactStrategyParser shareContactStrategyParser, Continuation<? super ShareContactStrategyParser$getContactListBySource$1> continuation) {
        super(continuation);
        this.this$0 = shareContactStrategyParser;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(null, 0, null, null, null, null, 0, this);
    }
}
