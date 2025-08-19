package com.ss.android.ugc.aweme.tools.infini.livephoto;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent", f = "InfiniAILivePhotoComponent.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 2, 2, 3, 3, 3}, l = {1282, 1096, 1119, 1292}, m = "bindStaticTaskWithDraft", n = {"this", "fromTaskId", "liveTaskId", "fromTaskInfo", "draft", "$this$withLock_u24default$iv", "this", "fromTaskId", "liveTaskId", "this", "fromTaskId", "this", "fromTaskId", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1", "L$2"})
/* loaded from: classes2.dex */
public final class InfiniAILivePhotoComponent$bindStaticTaskWithDraft$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InfiniAILivePhotoComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAILivePhotoComponent$bindStaticTaskWithDraft$1(InfiniAILivePhotoComponent infiniAILivePhotoComponent, Continuation<? super InfiniAILivePhotoComponent$bindStaticTaskWithDraft$1> continuation) {
        super(continuation);
        this.this$0 = infiniAILivePhotoComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.s0(false, this);
    }
}
