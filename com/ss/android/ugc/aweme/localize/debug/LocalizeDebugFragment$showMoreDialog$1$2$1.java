package com.ss.android.ugc.aweme.localize.debug;

import com.ss.android.ugc.aweme.localize.debug.history.LocalizeLogDatabaseInfoWindowKt;
import com.ss.android.ugc.aweme.localize.debug.history.State;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.debug.LocalizeDebugFragment$showMoreDialog$1$2$1", f = "LocalizeDebugFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LocalizeDebugFragment$showMoreDialog$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public LocalizeDebugFragment$showMoreDialog$1$2$1(Continuation<? super LocalizeDebugFragment$showMoreDialog$1$2$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalizeDebugFragment$showMoreDialog$1$2$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (LocalizeLogDatabaseInfoWindowKt.LIZLLL() != State.CLOSE) {
                return Unit.INSTANCE;
            }
            LocalizeLogDatabaseInfoWindowKt.LIZIZ(State.NORMAL);
            LocalizeLogDatabaseInfoWindowKt.LIZJ();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
