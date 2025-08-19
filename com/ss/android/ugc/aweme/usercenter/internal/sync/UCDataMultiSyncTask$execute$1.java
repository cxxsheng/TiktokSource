package com.ss.android.ugc.aweme.usercenter.internal.sync;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.usercenter.internal.sync.UCDataMultiSyncTask", f = "UCDataMultiSyncTask.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {95, 137}, m = "execute", n = {"this", "tempSyncParam", "tempReportParam", "needLoop", "retryTimes", "syncFinished", "currentRequestSource", "reportSet", "syncTableList", "requestCount", "targetUid", "startTime", "this", "tempSyncParam", "tempReportParam", "needLoop", "retryTimes", "syncFinished", "currentRequestSource", "reportSet", "syncTableList", "requestCount"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9"})
/* loaded from: classes54.dex */
public final class UCDataMultiSyncTask$execute$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$10;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public Object L$9;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ UCDataMultiSyncTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UCDataMultiSyncTask$execute$1(UCDataMultiSyncTask uCDataMultiSyncTask, Continuation<? super UCDataMultiSyncTask$execute$1> continuation) {
        super(continuation);
        this.this$0 = uCDataMultiSyncTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(this);
    }
}
