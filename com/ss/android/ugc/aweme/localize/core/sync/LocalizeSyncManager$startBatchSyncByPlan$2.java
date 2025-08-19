package com.ss.android.ugc.aweme.localize.core.sync;

import X.C376740Ej7;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.core.sync.LocalizeSyncManager$startBatchSyncByPlan$2", f = "LocalizeSyncManager.kt", i = {}, l = {29, 30}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LocalizeSyncManager$startBatchSyncByPlan$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C376740Ej7 $syncContext;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalizeSyncManager$startBatchSyncByPlan$2(C376740Ej7 c376740Ej7, Continuation<? super LocalizeSyncManager$startBatchSyncByPlan$2> continuation) {
        super(2, continuation);
        this.$syncContext = c376740Ej7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalizeSyncManager$startBatchSyncByPlan$2(this.$syncContext, continuation);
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
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            LocalizeSyncManager localizeSyncManager = LocalizeSyncManager.LIZ;
            C376740Ej7 c376740Ej7 = this.$syncContext;
            this.label = 1;
            if (localizeSyncManager.LIZIZ(c376740Ej7, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        LocalizeSyncManager localizeSyncManager2 = LocalizeSyncManager.LIZ;
        this.label = 2;
        if (Unit.INSTANCE == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
