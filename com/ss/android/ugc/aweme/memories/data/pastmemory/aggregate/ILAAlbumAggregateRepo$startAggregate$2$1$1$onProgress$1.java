package com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate;

import X.C676990QaE;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateRepo$startAggregate$2$1$1$onProgress$1", f = "ILAAlbumAggregateRepo.kt", i = {}, l = {292}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ILAAlbumAggregateRepo$startAggregate$2$1$1$onProgress$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C676990QaE $aggregationInfo;
    public final /* synthetic */ int $cur;
    public final /* synthetic */ int $total;
    public int label;
    public final /* synthetic */ ILAAlbumAggregateRepo$startAggregate$2$1$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILAAlbumAggregateRepo$startAggregate$2$1$1$onProgress$1(C676990QaE c676990QaE, ILAAlbumAggregateRepo$startAggregate$2$1$1 iLAAlbumAggregateRepo$startAggregate$2$1$1, int i, int i2, Continuation<? super ILAAlbumAggregateRepo$startAggregate$2$1$1$onProgress$1> continuation) {
        super(2, continuation);
        this.$aggregationInfo = c676990QaE;
        this.this$0 = iLAAlbumAggregateRepo$startAggregate$2$1$1;
        this.$cur = i;
        this.$total = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ILAAlbumAggregateRepo$startAggregate$2$1$1$onProgress$1(this.$aggregationInfo, this.this$0, this.$cur, this.$total, continuation);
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
            if (ILAAlbumAggregateRepo.LJII.containsKey(this.$aggregationInfo.LJI)) {
                return Unit.INSTANCE;
            }
            ILAAlbumAggregateRepo$startAggregate$2$1$1 iLAAlbumAggregateRepo$startAggregate$2$1$1 = this.this$0;
            iLAAlbumAggregateRepo$startAggregate$2$1$1.LIZ = Math.max(iLAAlbumAggregateRepo$startAggregate$2$1$1.LIZ, (this.$cur / this.$total) - 0.01d);
            ILAAlbumAggregateRepo.LIZ.getClass();
            MutableSharedFlow mutableSharedFlowLJ = ILAAlbumAggregateRepo.LJ();
            Pair pair = TuplesKt.to(this.$aggregationInfo, Boxing.boxDouble(this.this$0.LIZ));
            this.label = 1;
            if (mutableSharedFlowLJ.emit(pair, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
