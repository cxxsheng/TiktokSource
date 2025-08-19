package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper$observePushMsg$2", f = "MemorySyncHelper.kt", i = {}, l = {193}, m = "emit", n = {}, s = {})
/* loaded from: classes5.dex */
public final class MemorySyncHelper$observePushMsg$2$emit$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MemorySyncHelper$observePushMsg$2<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MemorySyncHelper$observePushMsg$2$emit$1(MemorySyncHelper$observePushMsg$2<? super T> memorySyncHelper$observePushMsg$2, Continuation<? super MemorySyncHelper$observePushMsg$2$emit$1> continuation) {
        super(continuation);
        this.this$0 = memorySyncHelper$observePushMsg$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
