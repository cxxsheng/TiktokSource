package com.ss.android.ugc.aweme.imgtemplate;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.imgtemplate.FakeProgress", f = "FakeProgress.kt", i = {0}, l = {94}, m = "fastIncreaseToMax", n = {"this"}, s = {"L$0"})
/* loaded from: classes24.dex */
public final class FakeProgress$fastIncreaseToMax$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FakeProgress this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FakeProgress$fastIncreaseToMax$1(FakeProgress fakeProgress, Continuation<? super FakeProgress$fastIncreaseToMax$1> continuation) {
        super(continuation);
        this.this$0 = fakeProgress;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(this);
    }
}
