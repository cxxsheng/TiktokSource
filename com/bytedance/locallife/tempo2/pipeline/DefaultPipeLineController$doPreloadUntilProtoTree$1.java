package com.bytedance.locallife.tempo2.pipeline;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.locallife.tempo2.pipeline.DefaultPipeLineController", f = "DefaultPipeLineController.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {616, 633}, m = "doPreloadUntilProtoTree", n = {"loadResource", "tempoRuntime", "loadConfig", "engine", "beforePreloadTimeStamps", "loadResource", "tempoRuntime", "loadConfig", "engine", "resVersion", "beforePreloadTimeStamps", "afterResourceLoadTimeStamps"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1"})
/* loaded from: classes32.dex */
public final class DefaultPipeLineController$doPreloadUntilProtoTree$1 extends ContinuationImpl {
    public long J$0;
    public long J$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DefaultPipeLineController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultPipeLineController$doPreloadUntilProtoTree$1(DefaultPipeLineController defaultPipeLineController, Continuation<? super DefaultPipeLineController$doPreloadUntilProtoTree$1> continuation) {
        super(continuation);
        this.this$0 = defaultPipeLineController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, null, null, this);
    }
}
