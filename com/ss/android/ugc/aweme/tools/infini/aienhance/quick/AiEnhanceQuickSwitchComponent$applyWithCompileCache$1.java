package com.ss.android.ugc.aweme.tools.infini.aienhance.quick;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.aienhance.quick.AiEnhanceQuickSwitchComponent", f = "AiEnhanceQuickSwitchComponent.kt", i = {0, 0, 0, 0, 1, 1, 1}, l = {134, 135}, m = "applyWithCompileCache", n = {"this", "cacheCompilePath", "traceId", "startTime", "this", "traceId", "startTime"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "J$0"})
/* loaded from: classes24.dex */
public final class AiEnhanceQuickSwitchComponent$applyWithCompileCache$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AiEnhanceQuickSwitchComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiEnhanceQuickSwitchComponent$applyWithCompileCache$1(AiEnhanceQuickSwitchComponent aiEnhanceQuickSwitchComponent, Continuation<? super AiEnhanceQuickSwitchComponent$applyWithCompileCache$1> continuation) {
        super(continuation);
        this.this$0 = aiEnhanceQuickSwitchComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.s0(null, null, null, this);
    }
}
