package com.ss.android.ugc.aweme.im.share.sharelist.fetch;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.share.sharelist.fetch.ShareContactRequestTrigger", f = "ShareContactRequestTrigger.kt", i = {0, 0, 0}, l = {122}, m = "getRetryList", n = {"lastResponse", "destination$iv$iv", "element$iv$iv"}, s = {"L$0", "L$1", "L$3"})
/* loaded from: classes31.dex */
public final class ShareContactRequestTrigger$getRetryList$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ShareContactRequestTrigger this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareContactRequestTrigger$getRetryList$1(ShareContactRequestTrigger shareContactRequestTrigger, Continuation<? super ShareContactRequestTrigger$getRetryList$1> continuation) {
        super(continuation);
        this.this$0 = shareContactRequestTrigger;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
