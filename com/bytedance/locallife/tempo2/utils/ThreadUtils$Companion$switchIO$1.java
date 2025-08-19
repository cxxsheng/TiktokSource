package com.bytedance.locallife.tempo2.utils;

import com.bytedance.locallife.tempo2.utils.ThreadUtils;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.locallife.tempo2.utils.ThreadUtils$Companion", f = "ThreadUtils.kt", i = {0}, l = {61}, m = "switchIO", n = {"threadSwitchCallback"}, s = {"L$0"})
/* loaded from: classes32.dex */
public final class ThreadUtils$Companion$switchIO$1<R> extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ThreadUtils.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadUtils$Companion$switchIO$1(ThreadUtils.Companion companion, Continuation<? super ThreadUtils$Companion$switchIO$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, null, this);
    }
}
