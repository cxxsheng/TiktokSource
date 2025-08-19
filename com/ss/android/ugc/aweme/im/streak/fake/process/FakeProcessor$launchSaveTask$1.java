package com.ss.android.ugc.aweme.im.streak.fake.process;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.fake.process.FakeProcessor", f = "FakeProcessor.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2}, l = {69, 70, 77}, m = "launchSaveTask", n = {"this", "cid", "promotedInfo", "achieveInfo", "this", "cid", "promotedInfo", "achieveInfo", "this", "cid", "achieveInfo"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
/* loaded from: classes38.dex */
public final class FakeProcessor$launchSaveTask$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FakeProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FakeProcessor$launchSaveTask$1(FakeProcessor fakeProcessor, Continuation<? super FakeProcessor$launchSaveTask$1> continuation) {
        super(continuation);
        this.this$0 = fakeProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJ(null, null, this);
    }
}
