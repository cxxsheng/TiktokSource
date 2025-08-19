package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo", f = "LoraRecordRepo.kt", i = {}, l = {69}, m = "fetchLoraWallData", n = {}, s = {})
/* loaded from: classes2.dex */
public final class LoraRecordRepo$fetchLoraWallData$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LoraRecordRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoraRecordRepo$fetchLoraWallData$1(LoraRecordRepo loraRecordRepo, Continuation<? super LoraRecordRepo$fetchLoraWallData$1> continuation) {
        super(continuation);
        this.this$0 = loraRecordRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(null, this);
    }
}
