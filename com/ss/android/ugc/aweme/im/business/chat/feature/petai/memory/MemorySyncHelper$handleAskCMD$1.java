package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper", f = "MemorySyncHelper.kt", i = {0, 0, 0, 3, 3, 3}, l = {233, 249, 246, 299, 322}, m = "handleAskCMD", n = {"this", "syncEvent", "askCMDData", "this", "syncEvent", "mergeRespCmd"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
/* loaded from: classes5.dex */
public final class MemorySyncHelper$handleAskCMD$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MemorySyncHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemorySyncHelper$handleAskCMD$1(MemorySyncHelper memorySyncHelper, Continuation<? super MemorySyncHelper$handleAskCMD$1> continuation) {
        super(continuation);
        this.this$0 = memorySyncHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJII(null, null, this);
    }
}
