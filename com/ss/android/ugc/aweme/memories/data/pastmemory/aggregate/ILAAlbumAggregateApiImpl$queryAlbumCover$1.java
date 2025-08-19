package com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate;

import X.C1388360m7j;
import X.C2387109Gw;
import X.C676990QaE;
import android.content.Context;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.LocalData;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.SharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateApiImpl$queryAlbumCover$1", f = "ILAAlbumAggregateApiImpl.kt", i = {}, l = {BalanceExecutionNormalHighType0.ID}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class ILAAlbumAggregateApiImpl$queryAlbumCover$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C676990QaE $aggregationInfo;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ Function1<LocalData, Unit> $onKnown;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ILAAlbumAggregateApiImpl$queryAlbumCover$1(Context context, C676990QaE c676990QaE, Function1<? super LocalData, Unit> function1, Continuation<? super ILAAlbumAggregateApiImpl$queryAlbumCover$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$aggregationInfo = c676990QaE;
        this.$onKnown = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ILAAlbumAggregateApiImpl$queryAlbumCover$1(this.$context, this.$aggregationInfo, this.$onKnown, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        LocalData localDataLJIILJJIL;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                obj2 = this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            obj2 = ILAAlbumAggregateApiImpl.LIZIZ;
            C676990QaE c676990QaE = this.$aggregationInfo;
            ILAAlbumAggregateRepo.LIZ.getClass();
            SharedFlow sharedFlow = (SharedFlow) ILAAlbumAggregateRepo.LIZJ.getValue();
            this.L$0 = obj2;
            this.label = 1;
            obj2.getClass();
            obj = ILAAlbumAggregateApiImpl.LJIIJJI(c676990QaE, sharedFlow, 1L, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        obj2.getClass();
        C1388360m7j c1388360m7jLJIIJ = ILAAlbumAggregateApiImpl.LJIIJ((C2387109Gw) obj);
        Function1<LocalData, Unit> function1 = this.$onKnown;
        if (c1388360m7jLJIIJ != null) {
            ILAAlbumAggregateApiImpl.LIZIZ.getClass();
            localDataLJIILJJIL = ILAAlbumAggregateApiImpl.LJIILJJIL(c1388360m7jLJIIJ);
        } else {
            localDataLJIILJJIL = null;
        }
        function1.invoke(localDataLJIILJJIL);
        return Unit.INSTANCE;
    }
}
