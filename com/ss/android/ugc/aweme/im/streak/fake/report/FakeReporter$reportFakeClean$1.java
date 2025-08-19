package com.ss.android.ugc.aweme.im.streak.fake.report;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.fake.report.FakeReporter", f = "FakeReporter.kt", i = {}, l = {74}, m = "reportFakeClean", n = {}, s = {})
/* loaded from: classes38.dex */
public final class FakeReporter$reportFakeClean$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FakeReporter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FakeReporter$reportFakeClean$1(FakeReporter fakeReporter, Continuation<? super FakeReporter$reportFakeClean$1> continuation) {
        super(continuation);
        this.this$0 = fakeReporter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(null, null, 0L, 0, 0, this);
    }
}
