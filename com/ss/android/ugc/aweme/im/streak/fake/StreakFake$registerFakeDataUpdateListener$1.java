package com.ss.android.ugc.aweme.im.streak.fake;

import X.InterfaceC20582815Zf;
import com.ss.android.ugc.aweme.im.streak.fake.process.FakeStreakDataHandler;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.fake.StreakFake$registerFakeDataUpdateListener$1", f = "StreakFake.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class StreakFake$registerFakeDataUpdateListener$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC20582815Zf $listener;
    public int label;
    public final /* synthetic */ StreakFake this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreakFake$registerFakeDataUpdateListener$1(StreakFake streakFake, InterfaceC20582815Zf interfaceC20582815Zf, Continuation<? super StreakFake$registerFakeDataUpdateListener$1> continuation) {
        super(2, continuation);
        this.this$0 = streakFake;
        this.$listener = interfaceC20582815Zf;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StreakFake$registerFakeDataUpdateListener$1(this.this$0, this.$listener, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            FakeStreakDataHandler fakeStreakDataHandler = this.this$0.b.LIZ;
            InterfaceC20582815Zf interfaceC20582815Zf = this.$listener;
            this.label = 1;
            if (fakeStreakDataHandler.LIZLLL(interfaceC20582815Zf, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
