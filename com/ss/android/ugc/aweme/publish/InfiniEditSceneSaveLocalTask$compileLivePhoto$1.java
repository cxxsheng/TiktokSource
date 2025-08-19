package com.ss.android.ugc.aweme.publish;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveLocalTask", f = "InfiniEditSceneSaveLocalTask.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3}, l = {243, 253, 266, 275}, m = "compileLivePhoto", n = {"this", "pack", "creationData", "this", "pack", "creationData", "videoPath", "this", "pack", "creationData", "videoPath", "this", "pack", "creationData", "videoPath"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes11.dex */
public final class InfiniEditSceneSaveLocalTask$compileLivePhoto$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InfiniEditSceneSaveLocalTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniEditSceneSaveLocalTask$compileLivePhoto$1(InfiniEditSceneSaveLocalTask infiniEditSceneSaveLocalTask, Continuation<? super InfiniEditSceneSaveLocalTask$compileLivePhoto$1> continuation) {
        super(continuation);
        this.this$0 = infiniEditSceneSaveLocalTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIJI(null, null, this);
    }
}
