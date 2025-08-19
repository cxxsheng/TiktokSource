package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper", f = "MemorySyncHelper.kt", i = {0, 0, 0, 0, 0}, l = {503}, m = "handleAckCMD", n = {"this", "syncEvent", "ackCMDData", "oppositeSyncTime", "selfCurrentSyncTime"}, s = {"L$0", "L$1", "L$2", "J$0", "J$1"})
/* loaded from: classes5.dex */
public final class MemorySyncHelper$handleAckCMD$1 extends ContinuationImpl {
    public long J$0;
    public long J$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MemorySyncHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemorySyncHelper$handleAckCMD$1(MemorySyncHelper memorySyncHelper, Continuation<? super MemorySyncHelper$handleAckCMD$1> continuation) {
        super(continuation);
        this.this$0 = memorySyncHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJI(null, null, this);
    }
}
