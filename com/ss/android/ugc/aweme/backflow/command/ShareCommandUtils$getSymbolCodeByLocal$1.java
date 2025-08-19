package com.ss.android.ugc.aweme.backflow.command;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils", f = "ShareCommandUtils.kt", i = {0, 0, 0, 1, 1}, l = {212, 215}, m = "getSymbolCodeByLocal", n = {"this", "text", "stubResult", "text", "stubResult"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
/* loaded from: classes38.dex */
public final class ShareCommandUtils$getSymbolCodeByLocal$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ShareCommandUtils this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareCommandUtils$getSymbolCodeByLocal$1(ShareCommandUtils shareCommandUtils, Continuation<? super ShareCommandUtils$getSymbolCodeByLocal$1> continuation) {
        super(continuation);
        this.this$0 = shareCommandUtils;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJ(null, this);
    }
}
