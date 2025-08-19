package com.ss.android.ugc.aweme.homepage.operation.data;

import X.InterfaceC561470LtO;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.operation.data.HomeOperationDataManager$setOperationReqState$1", f = "HomeOperationDataManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class HomeOperationDataManager$setOperationReqState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ OperationDataReqState $state;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeOperationDataManager$setOperationReqState$1(OperationDataReqState operationDataReqState, Continuation<? super HomeOperationDataManager$setOperationReqState$1> continuation) {
        super(2, continuation);
        this.$state = operationDataReqState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HomeOperationDataManager$setOperationReqState$1(this.$state, continuation);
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
            HomeOperationDataManager homeOperationDataManager = HomeOperationDataManager.LIZ;
            OperationDataReqState operationDataReqState = this.$state;
            homeOperationDataManager.getClass();
            if (!HomeOperationDataManager.LJII && operationDataReqState.isFinished()) {
                HomeOperationDataManager.LJII = true;
                Iterator<InterfaceC561470LtO> it = HomeOperationDataManager.LJI.iterator();
                while (it.hasNext()) {
                    it.next().onFinished();
                }
                HomeOperationDataManager.LJI.clear();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
