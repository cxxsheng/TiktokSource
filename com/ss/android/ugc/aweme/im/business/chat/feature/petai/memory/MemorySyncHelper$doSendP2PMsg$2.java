package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper", f = "MemorySyncHelper.kt", i = {0, 0}, l = {826}, m = "doSendP2PMsg", n = {"conversation", "cmd"}, s = {"L$0", "L$1"})
/* loaded from: classes5.dex */
public final class MemorySyncHelper$doSendP2PMsg$2 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MemorySyncHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemorySyncHelper$doSendP2PMsg$2(MemorySyncHelper memorySyncHelper, Continuation<? super MemorySyncHelper$doSendP2PMsg$2> continuation) {
        super(continuation);
        this.this$0 = memorySyncHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, null, null, 0L, null, null, null, null, this);
    }
}
