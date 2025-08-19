package com.ss.android.ugc.aweme.challenge.record;

import com.bytedance.ies.ugc.aweme.category.utils.LazySuspend;
import com.bytedance.ies.ugc.aweme.category.utils.ServiceUtilsKt;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.ss.android.ugc.aweme.challenge.record.ChallengeRecordManager$asyncAVService$1", f = "ChallengeRecordManager.kt", i = {}, l = {69, 69}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ChallengeRecordManager$asyncAVService$1 extends SuspendLambda implements Function1<Continuation<? super AsyncAVService>, Object> {
    public int label;

    public ChallengeRecordManager$asyncAVService$1(Continuation<? super ChallengeRecordManager$asyncAVService$1> continuation) {
        super(1, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ChallengeRecordManager$asyncAVService$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super AsyncAVService> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            LazySuspend<IExternalService> lazySuspend = ChallengeRecordManager.LIZIZ;
            this.label = 1;
            obj = lazySuspend.LIZ(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        IExternalService iExternalService = (IExternalService) obj;
        if (iExternalService != null) {
            this.label = 2;
            obj = ServiceUtilsKt.LIZ(iExternalService, "ChallengeDetail", this);
            if (obj != coroutine_suspended) {
                return obj;
            }
            return coroutine_suspended;
        }
        return null;
    }
}
