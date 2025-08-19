package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo", f = "LoraRecordRepo.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1}, l = {381, 89}, m = "fetchLoraRecordWithLock", n = {"this", "taskStatus", "modelIdList", "fetchFrom", "$this$withLock_u24default$iv", "localCursor", "count", "forceRefresh", "hasAIEffect", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "Z$0", "Z$1", "L$0"})
/* loaded from: classes2.dex */
public final class LoraRecordRepo$fetchLoraRecordWithLock$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public boolean Z$0;
    public boolean Z$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LoraRecordRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoraRecordRepo$fetchLoraRecordWithLock$1(LoraRecordRepo loraRecordRepo, Continuation<? super LoraRecordRepo$fetchLoraRecordWithLock$1> continuation) {
        super(continuation);
        this.this$0 = loraRecordRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(0, 0, null, null, false, null, false, this);
    }
}
