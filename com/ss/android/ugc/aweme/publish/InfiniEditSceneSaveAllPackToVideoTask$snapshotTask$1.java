package com.ss.android.ugc.aweme.publish;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveAllPackToVideoTask", f = "InfiniEditSceneSaveAllPackToVideoTask.kt", i = {0, 0, 0, 0}, l = {360}, m = "snapshotTask", n = {"this", "pack", "compiler", "start"}, s = {"L$0", "L$1", "L$2", "J$0"})
/* loaded from: classes11.dex */
public final class InfiniEditSceneSaveAllPackToVideoTask$snapshotTask$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InfiniEditSceneSaveAllPackToVideoTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniEditSceneSaveAllPackToVideoTask$snapshotTask$1(InfiniEditSceneSaveAllPackToVideoTask infiniEditSceneSaveAllPackToVideoTask, Continuation<? super InfiniEditSceneSaveAllPackToVideoTask$snapshotTask$1> continuation) {
        super(continuation);
        this.this$0 = infiniEditSceneSaveAllPackToVideoTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJJIII(null, null, this);
    }
}
