package com.ss.android.ugc.aweme.publish;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveAllPackToVideoTask", f = "InfiniEditSceneSaveAllPackToVideoTask.kt", i = {0, 0, 0, 1, 1, 1}, l = {112, 114}, m = "onSave$suspendImpl", n = {"$this", "creationData", "startCompile", "$this", "creationData", "startCompile"}, s = {"L$0", "L$1", "J$0", "L$0", "L$1", "J$0"})
/* loaded from: classes11.dex */
public final class InfiniEditSceneSaveAllPackToVideoTask$onSave$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InfiniEditSceneSaveAllPackToVideoTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniEditSceneSaveAllPackToVideoTask$onSave$1(InfiniEditSceneSaveAllPackToVideoTask infiniEditSceneSaveAllPackToVideoTask, Continuation<? super InfiniEditSceneSaveAllPackToVideoTask$onSave$1> continuation) {
        super(continuation);
        this.this$0 = infiniEditSceneSaveAllPackToVideoTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return InfiniEditSceneSaveAllPackToVideoTask.LJJIFFI(this.this$0, null, this);
    }
}
