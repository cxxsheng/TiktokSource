package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo", f = "LoraRecordRepo.kt", i = {0, 0, 1, 1, 1}, l = {97, 394}, m = "removeLoraRecord", n = {"this", "list", "this", "list", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1", "L$3"})
/* loaded from: classes2.dex */
public final class LoraRecordRepo$removeLoraRecord$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LoraRecordRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoraRecordRepo$removeLoraRecord$1(LoraRecordRepo loraRecordRepo, Continuation<? super LoraRecordRepo$removeLoraRecord$1> continuation) {
        super(continuation);
        this.this$0 = loraRecordRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIJ(null, this);
    }
}
