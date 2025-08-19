package com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate;

import X.C1388360m7j;
import X.C676990QaE;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateRepo$startAggregate$2$1$2$onFinish$1", f = "ILAAlbumAggregateRepo.kt", i = {0}, l = {371, 372, 373, 381, 382}, m = "invokeSuspend", n = {"aggregateResult"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class ILAAlbumAggregateRepo$startAggregate$2$1$2$onFinish$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C676990QaE $aggregationInfo;
    public final /* synthetic */ CopyOnWriteArrayList<C1388360m7j> $assetsList;
    public final /* synthetic */ int $code;
    public final /* synthetic */ boolean $isSuccess;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILAAlbumAggregateRepo$startAggregate$2$1$2$onFinish$1(C676990QaE c676990QaE, CopyOnWriteArrayList<C1388360m7j> copyOnWriteArrayList, boolean z, int i, Continuation<? super ILAAlbumAggregateRepo$startAggregate$2$1$2$onFinish$1> continuation) {
        super(2, continuation);
        this.$aggregationInfo = c676990QaE;
        this.$assetsList = copyOnWriteArrayList;
        this.$isSuccess = z;
        this.$code = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ILAAlbumAggregateRepo$startAggregate$2$1$2$onFinish$1(this.$aggregationInfo, this.$assetsList, this.$isSuccess, this.$code, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0111 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateRepo$startAggregate$2$1$2$onFinish$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
