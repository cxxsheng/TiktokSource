package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent", f = "AIGCUgcFusionToolsDataComponent.kt", i = {0, 0, 0}, l = {623}, m = "handleRefImageCache", n = {"presetData", "refImageResource", "localRefImage"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsDataComponent$handleRefImageCache$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AIGCUgcFusionToolsDataComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToolsDataComponent$handleRefImageCache$1(AIGCUgcFusionToolsDataComponent aIGCUgcFusionToolsDataComponent, Continuation<? super AIGCUgcFusionToolsDataComponent$handleRefImageCache$1> continuation) {
        super(continuation);
        this.this$0 = aIGCUgcFusionToolsDataComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.z0(null, this);
    }
}
