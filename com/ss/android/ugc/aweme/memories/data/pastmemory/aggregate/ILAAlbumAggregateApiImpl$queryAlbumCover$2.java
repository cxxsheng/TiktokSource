package com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate;

import X.C1388360m7j;
import X.C2387109Gw;
import X.C676990QaE;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateApiImpl$queryAlbumCover$2", f = "ILAAlbumAggregateApiImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class ILAAlbumAggregateApiImpl$queryAlbumCover$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C676990QaE $aggregationInfo;
    public final /* synthetic */ Function1<LocalData, Unit> $onKnown;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ILAAlbumAggregateApiImpl$queryAlbumCover$2(C676990QaE c676990QaE, Function1<? super LocalData, Unit> function1, Continuation<? super ILAAlbumAggregateApiImpl$queryAlbumCover$2> continuation) {
        super(2, continuation);
        this.$aggregationInfo = c676990QaE;
        this.$onKnown = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ILAAlbumAggregateApiImpl$queryAlbumCover$2(this.$aggregationInfo, this.$onKnown, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LocalData localDataLJIILJJIL;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ILAAlbumAggregateApiImpl iLAAlbumAggregateApiImpl = ILAAlbumAggregateApiImpl.LIZIZ;
            ILAAlbumAggregateRepo iLAAlbumAggregateRepo = ILAAlbumAggregateRepo.LIZ;
            C676990QaE c676990QaE = this.$aggregationInfo;
            iLAAlbumAggregateRepo.getClass();
            C2387109Gw c2387109GwLJFF = ILAAlbumAggregateRepo.LJFF(c676990QaE);
            iLAAlbumAggregateApiImpl.getClass();
            C1388360m7j c1388360m7jLJIIJ = ILAAlbumAggregateApiImpl.LJIIJ(c2387109GwLJFF);
            Function1<LocalData, Unit> function1 = this.$onKnown;
            if (c1388360m7jLJIIJ != null) {
                localDataLJIILJJIL = ILAAlbumAggregateApiImpl.LJIILJJIL(c1388360m7jLJIIJ);
            } else {
                localDataLJIILJJIL = null;
            }
            function1.invoke(localDataLJIILJJIL);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
