package com.ss.android.ugc.aweme.relation.mate.operate;

import X.C19311410a5;
import X.C556160Lkp;
import X.InterfaceC19311910aA;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.ApplyMateEvent;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.BatchAddMateResponse;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.relation.mate.operate.MateOperator$addMates$1$3$5", f = "MateOperator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes33.dex */
public final class MateOperator$addMates$1$3$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC19311910aA<BatchAddMateResponse> $callback;
    public final /* synthetic */ BatchAddMateResponse $it;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateOperator$addMates$1$3$5(BatchAddMateResponse batchAddMateResponse, InterfaceC19311910aA<BatchAddMateResponse> interfaceC19311910aA, Continuation<? super MateOperator$addMates$1$3$5> continuation) {
        super(2, continuation);
        this.$it = batchAddMateResponse;
        this.$callback = interfaceC19311910aA;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateOperator$addMates$1$3$5(this.$it, this.$callback, continuation);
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
            List<C19311410a5> mateCommitResult = this.$it.getMateCommitResult();
            if (mateCommitResult != null) {
                for (C19311410a5 c19311410a5 : mateCommitResult) {
                    Integer numLIZ = c19311410a5.LIZ();
                    if (numLIZ != null) {
                        IUserService iUserService = C556160Lkp.LIZ;
                        String strLIZLLL = c19311410a5.LIZLLL();
                        if (strLIZLLL == null) {
                            strLIZLLL = "";
                        }
                        iUserService.LJJII(new FollowStatus(strLIZLLL, numLIZ.intValue()));
                    }
                }
            }
            List<C19311410a5> mateCommitResult2 = this.$it.getMateCommitResult();
            if (mateCommitResult2 != null) {
                EventBusWrapper.post(new ApplyMateEvent(mateCommitResult2));
            }
            InterfaceC19311910aA<BatchAddMateResponse> interfaceC19311910aA = this.$callback;
            if (interfaceC19311910aA != null) {
                interfaceC19311910aA.LIZ(this.$it);
                return Unit.INSTANCE;
            }
            return null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
