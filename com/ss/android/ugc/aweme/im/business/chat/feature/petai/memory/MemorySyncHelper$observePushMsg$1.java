package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper", f = "MemorySyncHelper.kt", i = {}, l = {186}, m = "observePushMsg", n = {}, s = {})
/* loaded from: classes5.dex */
public final class MemorySyncHelper$observePushMsg$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MemorySyncHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemorySyncHelper$observePushMsg$1(MemorySyncHelper memorySyncHelper, Continuation<? super MemorySyncHelper$observePushMsg$1> continuation) {
        super(continuation);
        this.this$0 = memorySyncHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIILIIL(this);
    }
}
