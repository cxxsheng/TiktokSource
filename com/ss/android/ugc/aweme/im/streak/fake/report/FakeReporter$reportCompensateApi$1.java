package com.ss.android.ugc.aweme.im.streak.fake.report;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.fake.report.FakeReporter", f = "FakeReporter.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_13}, m = "reportCompensateApi", n = {}, s = {})
/* loaded from: classes38.dex */
public final class FakeReporter$reportCompensateApi$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FakeReporter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FakeReporter$reportCompensateApi$1(FakeReporter fakeReporter, Continuation<? super FakeReporter$reportCompensateApi$1> continuation) {
        super(continuation);
        this.this$0 = fakeReporter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, 0L, null, this);
    }
}
