package com.ss.android.ugc.aweme.im.streak.fake;

import X.C15NO;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.fake.StreakFake$fetchStreakFakeData$1", f = "StreakFake.kt", i = {}, l = {82}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class StreakFake$fetchStreakFakeData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $cid;
    public final /* synthetic */ Function1<List<C15NO>, Unit> $resultCallback;
    public int label;
    public final /* synthetic */ StreakFake this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StreakFake$fetchStreakFakeData$1(StreakFake streakFake, String str, Function1<? super List<C15NO>, Unit> function1, Continuation<? super StreakFake$fetchStreakFakeData$1> continuation) {
        super(2, continuation);
        this.this$0 = streakFake;
        this.$cid = str;
        this.$resultCallback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StreakFake$fetchStreakFakeData$1(this.this$0, this.$cid, this.$resultCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L34
            if (r0 != r2) goto L48
            kotlin.ResultKt.throwOnFailure(r5)
        Le:
            kotlin.jvm.functions.Function1<java.util.List<X.15NO>, kotlin.Unit> r2 = r4.$resultCallback
            if (r5 == 0) goto L32
            kotlin.Lazy r1 = com.ss.android.ugc.aweme.im.streak.fake.config.ConsecutiveChatFakeControl.LIZIZ
            java.lang.Object r0 = r1.getValue()
            X.0Uwt r0 = (X.C792960Uwt) r0
            boolean r0 = r0.LIZJ()
            if (r0 == 0) goto L32
            java.lang.Object r0 = r1.getValue()
            X.0Uwt r0 = (X.C792960Uwt) r0
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto L32
        L2c:
            r2.invoke(r5)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L32:
            r5 = 0
            goto L2c
        L34:
            kotlin.ResultKt.throwOnFailure(r5)
            com.ss.android.ugc.aweme.im.streak.fake.StreakFake r0 = r4.this$0
            com.ss.android.ugc.aweme.im.streak.fake.process.FakeProcessor r0 = r0.b
            com.ss.android.ugc.aweme.im.streak.fake.process.FakeStreakDataHandler r1 = r0.LIZ
            java.lang.String r0 = r4.$cid
            r4.label = r2
            java.lang.Object r5 = r1.LIZJ(r0, r4)
            if (r5 != r3) goto Le
            return r3
        L48:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.fake.StreakFake$fetchStreakFakeData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
