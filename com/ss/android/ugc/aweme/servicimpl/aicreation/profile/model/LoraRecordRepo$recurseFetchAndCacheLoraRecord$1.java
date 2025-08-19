package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo", f = "LoraRecordRepo.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1}, l = {197, 236}, m = "recurseFetchAndCacheLoraRecord", n = {"this", "taskStatus", "fetchFrom", "serverCursor", "count", "recurseCount", "hasAIEffect", "startTime", "limitExceededCounts", "totalCounts", "filterRecordList"}, s = {"L$0", "L$1", "L$2", "J$0", "J$1", "I$0", "Z$0", "J$2", "L$0", "L$1", "L$2"})
/* loaded from: classes2.dex */
public final class LoraRecordRepo$recurseFetchAndCacheLoraRecord$1 extends ContinuationImpl {
    public int I$0;
    public long J$0;
    public long J$1;
    public long J$2;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LoraRecordRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoraRecordRepo$recurseFetchAndCacheLoraRecord$1(LoraRecordRepo loraRecordRepo, Continuation<? super LoraRecordRepo$recurseFetchAndCacheLoraRecord$1> continuation) {
        super(continuation);
        this.this$0 = loraRecordRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIIIZZ(0L, 0L, null, null, 0, null, false, this);
    }
}
