package com.ss.android.ugc.aweme.im.streak.fake.report;

import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.fake.report.FakeReporter", f = "FakeReporter.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3}, l = {88, 92, BalanceExecutionNormalHighType0.ID, 100, 105}, m = "reportStreakDataUse", n = {"this", "conversationId", "useFakeData", "externalState", "fakeState", "conversationId", "useFakeData", "externalState", "fakeState", "conversationId", "useFakeData", "externalState", "fakeState", "$this$reportStreakDataUse_u24lambda_u244", "useFakeData", "externalState", "fakeState"}, s = {"L$0", "L$1", "Z$0", "I$0", "I$1", "L$0", "Z$0", "I$0", "I$1", "L$0", "Z$0", "I$0", "I$1", "L$1", "Z$0", "I$0", "I$1"})
/* loaded from: classes38.dex */
public final class FakeReporter$reportStreakDataUse$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FakeReporter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FakeReporter$reportStreakDataUse$1(FakeReporter fakeReporter, Continuation<? super FakeReporter$reportStreakDataUse$1> continuation) {
        super(continuation);
        this.this$0 = fakeReporter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJI(null, false, 0, 0, this);
    }
}
