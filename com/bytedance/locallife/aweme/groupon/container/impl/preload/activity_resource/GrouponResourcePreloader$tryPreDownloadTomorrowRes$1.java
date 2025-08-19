package com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource.GrouponResourcePreloader", f = "GrouponResourcePreloader.kt", i = {0}, l = {158}, m = "tryPreDownloadTomorrowRes", n = {"$this$tryPreDownloadTomorrowRes_u24lambda_u244"}, s = {"L$0"})
/* loaded from: classes17.dex */
public final class GrouponResourcePreloader$tryPreDownloadTomorrowRes$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GrouponResourcePreloader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrouponResourcePreloader$tryPreDownloadTomorrowRes$1(GrouponResourcePreloader grouponResourcePreloader, Continuation<? super GrouponResourcePreloader$tryPreDownloadTomorrowRes$1> continuation) {
        super(continuation);
        this.this$0 = grouponResourcePreloader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJII(this);
    }
}
