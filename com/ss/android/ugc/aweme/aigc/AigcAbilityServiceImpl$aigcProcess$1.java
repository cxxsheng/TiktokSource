package com.ss.android.ugc.aweme.aigc;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AigcAbilityServiceImpl", f = "AigcAbilityServiceImpl.kt", i = {0, 0, 0, 0, 0}, l = {324}, m = "aigcProcess", n = {"this", "config", "isReview", "isTaskAsync", "startTime"}, s = {"L$0", "L$1", "Z$0", "Z$1", "J$0"})
/* loaded from: classes2.dex */
public final class AigcAbilityServiceImpl$aigcProcess$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public boolean Z$0;
    public boolean Z$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AigcAbilityServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AigcAbilityServiceImpl$aigcProcess$1(AigcAbilityServiceImpl aigcAbilityServiceImpl, Continuation<? super AigcAbilityServiceImpl$aigcProcess$1> continuation) {
        super(continuation);
        this.this$0 = aigcAbilityServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJ(null, null, false, false, this);
    }
}
