package com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate;

import X.C1388360m7j;
import X.C2387109Gw;
import X.C676990QaE;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateRepo$startAggregate$2$1$2$onFinish$2", f = "ILAAlbumAggregateRepo.kt", i = {}, l = {399}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ILAAlbumAggregateRepo$startAggregate$2$1$2$onFinish$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C676990QaE $aggregationInfo;
    public final /* synthetic */ CopyOnWriteArrayList<C1388360m7j> $assetsList;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILAAlbumAggregateRepo$startAggregate$2$1$2$onFinish$2(C676990QaE c676990QaE, CopyOnWriteArrayList<C1388360m7j> copyOnWriteArrayList, Continuation<? super ILAAlbumAggregateRepo$startAggregate$2$1$2$onFinish$2> continuation) {
        super(2, continuation);
        this.$aggregationInfo = c676990QaE;
        this.$assetsList = copyOnWriteArrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ILAAlbumAggregateRepo$startAggregate$2$1$2$onFinish$2(this.$aggregationInfo, this.$assetsList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int size;
        List<C1388360m7j> list;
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
            if (ILAAlbumAggregateRepo.LJII.containsKey(this.$aggregationInfo.LJI)) {
                ILAAlbumAggregateRepo.LJIIIIZZ.remove(this.$aggregationInfo.LJI);
                return Unit.INSTANCE;
            }
            Map<String, C2387109Gw> map = ILAAlbumAggregateRepo.LJIIIIZZ;
            C2387109Gw c2387109Gw = map.get(this.$aggregationInfo.LJI);
            int size2 = this.$assetsList.size();
            if (c2387109Gw != null && (list = c2387109Gw.LIZIZ) != null) {
                size = list.size();
            } else {
                size = 0;
            }
            if (size2 > size) {
                C2387109Gw c2387109Gw2 = new C2387109Gw(this.$aggregationInfo, this.$assetsList);
                map.put(this.$aggregationInfo.LJI, c2387109Gw2);
                ILAAlbumAggregateRepo.LIZ.getClass();
                MutableSharedFlow mutableSharedFlowLIZLLL = ILAAlbumAggregateRepo.LIZLLL();
                Pair pair = TuplesKt.to(c2387109Gw2, AggregateStatus.AGGREGATING);
                this.label = 1;
                if (mutableSharedFlowLIZLLL.emit(pair, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
