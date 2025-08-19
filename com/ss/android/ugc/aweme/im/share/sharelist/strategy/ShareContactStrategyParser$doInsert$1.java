package com.ss.android.ugc.aweme.im.share.sharelist.strategy;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.share.sharelist.strategy.ShareContactStrategyParser", f = "ShareContactStrategyParser.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2}, l = {117, 125, 166}, m = "doInsert", n = {"this", "sourceMap", "filterList", "excludeContacts", "result", "it", "depth", "maxCount", "this", "sourceMap", "filterList", "excludeContacts", "result", "it", "depth", "maxCount", "start", "iteCount", "this", "sourceMap", "filterList", "excludeContacts", "result", "depth", "maxCount"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "I$0", "I$1", "J$0", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1"})
/* loaded from: classes47.dex */
public final class ShareContactStrategyParser$doInsert$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public int I$2;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ShareContactStrategyParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareContactStrategyParser$doInsert$1(ShareContactStrategyParser shareContactStrategyParser, Continuation<? super ShareContactStrategyParser$doInsert$1> continuation) {
        super(continuation);
        this.this$0 = shareContactStrategyParser;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, null, null, null, null, 0, 0, this);
    }
}
