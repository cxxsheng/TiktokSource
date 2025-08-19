package com.ss.android.ugc.aweme.usercenter.internal.sync;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.usercenter.internal.sync.UCDataSyncTask", f = "UCDataSyncTask.kt", i = {0, 0, 1, 1}, l = {119, 123}, m = "fetch", n = {"this", "tables", "this", "tables"}, s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes54.dex */
public final class UCDataSyncTask$fetch$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ UCDataSyncTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UCDataSyncTask$fetch$1(UCDataSyncTask uCDataSyncTask, Continuation<? super UCDataSyncTask$fetch$1> continuation) {
        super(continuation);
        this.this$0 = uCDataSyncTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
