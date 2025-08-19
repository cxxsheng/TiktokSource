package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper", f = "MemoryStorageHelper.kt", i = {0, 0}, l = {167}, m = "getMemoryData", n = {"this", "shortId"}, s = {"L$0", "L$1"})
/* loaded from: classes5.dex */
public final class MemoryStorageHelper$getMemoryData$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MemoryStorageHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoryStorageHelper$getMemoryData$1(MemoryStorageHelper memoryStorageHelper, Continuation<? super MemoryStorageHelper$getMemoryData$1> continuation) {
        super(continuation);
        this.this$0 = memoryStorageHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJ(null, false, false, this);
    }
}
