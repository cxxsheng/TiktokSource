package com.ss.android.ugc.aweme.tools.infini.aienhance.quick;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.aienhance.quick.AiEnhanceQuickSwitchComponent", f = "AiEnhanceQuickSwitchComponent.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {181, 192, 193}, m = "applyWithNoCompileCache", n = {"this", "originPath", "surfaceRect", "traceId", "perfInfo", "startTime", "isAipCacheReady", "beforeRequestTime", "this", "originPath", "traceId", "perfInfo", "applyResult", "startTime", "isAipCacheReady", "waitEffectTime", "this", "originPath", "traceId", "perfInfo", "applyResult", "startTime", "isAipCacheReady", "waitEffectTime"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "Z$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "Z$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "Z$0", "J$1"})
/* loaded from: classes24.dex */
public final class AiEnhanceQuickSwitchComponent$applyWithNoCompileCache$1 extends ContinuationImpl {
    public long J$0;
    public long J$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AiEnhanceQuickSwitchComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiEnhanceQuickSwitchComponent$applyWithNoCompileCache$1(AiEnhanceQuickSwitchComponent aiEnhanceQuickSwitchComponent, Continuation<? super AiEnhanceQuickSwitchComponent$applyWithNoCompileCache$1> continuation) {
        super(continuation);
        this.this$0 = aiEnhanceQuickSwitchComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.t0(null, null, this);
    }
}
