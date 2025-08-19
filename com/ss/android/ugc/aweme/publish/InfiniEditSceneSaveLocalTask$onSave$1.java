package com.ss.android.ugc.aweme.publish;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveLocalTask", f = "InfiniEditSceneSaveLocalTask.kt", i = {0, 0, 0}, l = {95}, m = "onSave", n = {"this", "creationData", "startCompile"}, s = {"L$0", "L$1", "J$0"})
/* loaded from: classes11.dex */
public final class InfiniEditSceneSaveLocalTask$onSave$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InfiniEditSceneSaveLocalTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniEditSceneSaveLocalTask$onSave$1(InfiniEditSceneSaveLocalTask infiniEditSceneSaveLocalTask, Continuation<? super InfiniEditSceneSaveLocalTask$onSave$1> continuation) {
        super(continuation);
        this.this$0 = infiniEditSceneSaveLocalTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIILL(null, this);
    }
}
