package com.ss.android.ugc.aweme.im.streak.fake.process;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.fake.process.FakeStreakDataHandler", f = "FakeStreakDataHandler.kt", i = {0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 6, 6}, l = {50, 53, 56, 58, 64, 66, 72}, m = "fetchStreakFakeData", n = {"this", "cid", "this", "cid", "conversation", "externalResponse", "externalData", "this", "cid", "conversation", "externalData", "fakeData", "this", "cid", "conversation", "externalData", "result", "this", "cid", "externalData", "result", "this", "cid", "externalData", "cid", "externalData"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$0", "L$1"})
/* loaded from: classes38.dex */
public final class FakeStreakDataHandler$fetchStreakFakeData$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FakeStreakDataHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FakeStreakDataHandler$fetchStreakFakeData$1(FakeStreakDataHandler fakeStreakDataHandler, Continuation<? super FakeStreakDataHandler$fetchStreakFakeData$1> continuation) {
        super(continuation);
        this.this$0 = fakeStreakDataHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, this);
    }
}
