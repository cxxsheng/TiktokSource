package com.ss.android.ugc.gamora.editor.nle;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.nle.CloudCompilerTask", f = "CloudCompilerTask.kt", i = {0, 0, 0, 0}, l = {76}, m = "doShareToStoryCloudCompiler", n = {"this", "nleModel", "originVideoResourceId", "videoCacheKey"}, s = {"L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes47.dex */
public final class CloudCompilerTask$doShareToStoryCloudCompiler$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CloudCompilerTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudCompilerTask$doShareToStoryCloudCompiler$1(CloudCompilerTask cloudCompilerTask, Continuation<? super CloudCompilerTask$doShareToStoryCloudCompiler$1> continuation) {
        super(continuation);
        this.this$0 = cloudCompilerTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, null, this);
    }
}
