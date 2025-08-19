package com.ss.android.ugc.aweme.im.streak.fake.process;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.fake.process.FakeStreakDataHandler", f = "FakeStreakDataHandler.kt", i = {0, 0}, l = {31}, m = "registerFakeDataUpdateListener", n = {"this", "listener"}, s = {"L$0", "L$1"})
/* loaded from: classes38.dex */
public final class FakeStreakDataHandler$registerFakeDataUpdateListener$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FakeStreakDataHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FakeStreakDataHandler$registerFakeDataUpdateListener$1(FakeStreakDataHandler fakeStreakDataHandler, Continuation<? super FakeStreakDataHandler$registerFakeDataUpdateListener$1> continuation) {
        super(continuation);
        this.this$0 = fakeStreakDataHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(null, this);
    }
}
