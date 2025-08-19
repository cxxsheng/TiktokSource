package com.ss.android.ugc.aweme.im.streak.fake.process;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.fake.process.FakeProcessor", f = "FakeProcessor.kt", i = {0, 2, 2, 2}, l = {124, 125, 219, 144}, m = "compensate", n = {"cid", "cid", "conversation", "start"}, s = {"L$0", "L$0", "L$1", "J$0"})
/* loaded from: classes38.dex */
public final class FakeProcessor$compensate$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FakeProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FakeProcessor$compensate$1(FakeProcessor fakeProcessor, Continuation<? super FakeProcessor$compensate$1> continuation) {
        super(continuation);
        this.this$0 = fakeProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, this);
    }
}
