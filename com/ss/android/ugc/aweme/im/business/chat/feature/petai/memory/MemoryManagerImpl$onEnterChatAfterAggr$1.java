package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl", f = "MemoryManagerImpl.kt", i = {0, 0}, l = {498, LivePhotoEditExperiments.DEFAULT}, m = "onEnterChatAfterAggr", n = {"this", "convShortId"}, s = {"L$0", "J$0"})
/* loaded from: classes5.dex */
public final class MemoryManagerImpl$onEnterChatAfterAggr$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MemoryManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoryManagerImpl$onEnterChatAfterAggr$1(MemoryManagerImpl memoryManagerImpl, Continuation<? super MemoryManagerImpl$onEnterChatAfterAggr$1> continuation) {
        super(continuation);
        this.this$0 = memoryManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJJII(null, this);
    }
}
