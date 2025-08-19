package com.ss.android.ugc.aweme.im.streak.fake.process;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.fake.process.FakeStateGraph", f = "FakeStateGraph.kt", i = {0}, l = {31}, m = "match", n = {"result"}, s = {"L$0"})
/* loaded from: classes13.dex */
public final class FakeStateGraph$match$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FakeStateGraph this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FakeStateGraph$match$1(FakeStateGraph fakeStateGraph, Continuation<? super FakeStateGraph$match$1> continuation) {
        super(continuation);
        this.this$0 = fakeStateGraph;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
