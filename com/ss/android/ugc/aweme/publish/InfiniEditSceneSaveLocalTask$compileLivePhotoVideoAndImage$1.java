package com.ss.android.ugc.aweme.publish;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveLocalTask", f = "InfiniEditSceneSaveLocalTask.kt", i = {0}, l = {721}, m = "compileLivePhotoVideoAndImage", n = {"videoPack"}, s = {"L$0"})
/* loaded from: classes11.dex */
public final class InfiniEditSceneSaveLocalTask$compileLivePhotoVideoAndImage$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InfiniEditSceneSaveLocalTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniEditSceneSaveLocalTask$compileLivePhotoVideoAndImage$1(InfiniEditSceneSaveLocalTask infiniEditSceneSaveLocalTask, Continuation<? super InfiniEditSceneSaveLocalTask$compileLivePhotoVideoAndImage$1> continuation) {
        super(continuation);
        this.this$0 = infiniEditSceneSaveLocalTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJJ(null, null, this);
    }
}
