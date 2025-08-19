package com.ss.android.ugc.aweme.shortvideo.creation_jumper;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCUgcFusionToEditPageJumper", f = "AIGCUgcFusionToEditPageJumper.kt", i = {0, 1, 1}, l = {320, 325}, m = "getInfiniFileUrl", n = {"creationId", "this", "creationId"}, s = {"L$0", "L$0", "L$1"})
/* loaded from: classes2.dex */
public final class AIGCUgcFusionToEditPageJumper$getInfiniFileUrl$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AIGCUgcFusionToEditPageJumper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToEditPageJumper$getInfiniFileUrl$1(AIGCUgcFusionToEditPageJumper aIGCUgcFusionToEditPageJumper, Continuation<? super AIGCUgcFusionToEditPageJumper$getInfiniFileUrl$1> continuation) {
        super(continuation);
        this.this$0 = aIGCUgcFusionToEditPageJumper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
