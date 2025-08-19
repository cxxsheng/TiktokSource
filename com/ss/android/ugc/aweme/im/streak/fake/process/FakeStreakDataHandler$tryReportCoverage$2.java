package com.ss.android.ugc.aweme.im.streak.fake.process;

import com.bytedance.im.core.model.Conversation;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.fake.process.FakeStreakDataHandler$tryReportCoverage$2", f = "FakeStreakDataHandler.kt", i = {0, 1, 2}, l = {84, 85, 87, 88, 88}, m = "invokeSuspend", n = {"disruptionData", "disruptionData", "disruptionData"}, s = {"L$0", "L$0", "L$0"})
/* loaded from: classes38.dex */
public final class FakeStreakDataHandler$tryReportCoverage$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Conversation $this_tryReportCoverage;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ FakeStreakDataHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FakeStreakDataHandler$tryReportCoverage$2(Conversation conversation, FakeStreakDataHandler fakeStreakDataHandler, Continuation<? super FakeStreakDataHandler$tryReportCoverage$2> continuation) {
        super(2, continuation);
        this.$this_tryReportCoverage = conversation;
        this.this$0 = fakeStreakDataHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FakeStreakDataHandler$tryReportCoverage$2(this.$this_tryReportCoverage, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00db A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0101 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0102  */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.ss.android.ugc.aweme.im.streak.fake.report.FakeReporter] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.fake.process.FakeStreakDataHandler$tryReportCoverage$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
