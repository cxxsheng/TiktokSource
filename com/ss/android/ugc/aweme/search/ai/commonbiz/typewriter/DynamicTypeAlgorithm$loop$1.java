package com.ss.android.ugc.aweme.search.ai.commonbiz.typewriter;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.commonbiz.typewriter.DynamicTypeAlgorithm", f = "DynamicTypeAlgorithm.kt", i = {0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2}, l = {157, 194, 212}, m = "loop", n = {"this", "this", "defaultTime", "time", "realDelay", "curSplitByteCount", "isEnd", "this", "defaultTime", "time", "realDelay"}, s = {"L$0", "L$0", "D$0", "D$1", "D$2", "I$0", "I$1", "L$0", "D$0", "D$1", "D$2"})
/* loaded from: classes6.dex */
public final class DynamicTypeAlgorithm$loop$1 extends ContinuationImpl {
    public double D$0;
    public double D$1;
    public double D$2;
    public int I$0;
    public int I$1;
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DynamicTypeAlgorithm this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicTypeAlgorithm$loop$1(DynamicTypeAlgorithm dynamicTypeAlgorithm, Continuation<? super DynamicTypeAlgorithm$loop$1> continuation) {
        super(continuation);
        this.this$0 = dynamicTypeAlgorithm;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIJJI(this);
    }
}
