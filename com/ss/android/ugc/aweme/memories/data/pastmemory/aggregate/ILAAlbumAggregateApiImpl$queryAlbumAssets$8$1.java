package com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate;

import X.C2387109Gw;
import X.C676990QaE;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.AggregateStatus;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateApiImpl$queryAlbumAssets$8$1", f = "ILAAlbumAggregateApiImpl.kt", i = {}, l = {229}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ILAAlbumAggregateApiImpl$queryAlbumAssets$8$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C676990QaE $aggregationInfo;
    public final /* synthetic */ CancellableContinuation<C2387109Gw> $con;
    public final /* synthetic */ Ref.ObjectRef<Job> $jobRef;
    public final /* synthetic */ long $minSize;
    public final /* synthetic */ SharedFlow<Pair<C2387109Gw, AggregateStatus>> $source;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ILAAlbumAggregateApiImpl$queryAlbumAssets$8$1(SharedFlow<? extends Pair<C2387109Gw, ? extends AggregateStatus>> sharedFlow, C676990QaE c676990QaE, CancellableContinuation<? super C2387109Gw> cancellableContinuation, Ref.ObjectRef<Job> objectRef, long j, Continuation<? super ILAAlbumAggregateApiImpl$queryAlbumAssets$8$1> continuation) {
        super(2, continuation);
        this.$source = sharedFlow;
        this.$aggregationInfo = c676990QaE;
        this.$con = cancellableContinuation;
        this.$jobRef = objectRef;
        this.$minSize = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ILAAlbumAggregateApiImpl$queryAlbumAssets$8$1(this.$source, this.$aggregationInfo, this.$con, this.$jobRef, this.$minSize, continuation);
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
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            SharedFlow<Pair<C2387109Gw, AggregateStatus>> sharedFlow = this.$source;
            final C676990QaE c676990QaE = this.$aggregationInfo;
            final CancellableContinuation<C2387109Gw> cancellableContinuation = this.$con;
            final Ref.ObjectRef<Job> objectRef = this.$jobRef;
            final long j = this.$minSize;
            FlowCollector<? super Pair<C2387109Gw, AggregateStatus>> flowCollector = new FlowCollector() { // from class: X.098x
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    Pair pair = (Pair) obj2;
                    C2387109Gw c2387109Gw = (C2387109Gw) pair.getFirst();
                    Object second = pair.getSecond();
                    C1776240wDL c1776240wDL = C1776240wDL.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[ILAAlbumAggregateApi:queryAlbumAssets] collect data: key:");
                    sb.append(c2387109Gw.LIZ.LJI);
                    sb.append(" target:");
                    sb.append(c676990QaE.LJI);
                    sb.append(" size:");
                    sb.append(c2387109Gw.LIZIZ.size());
                    c1776240wDL.LIZ(StringBuilderCache.release(sb));
                    if (!Intrinsics.areEqual(c2387109Gw.LIZ.LJI, c676990QaE.LJI)) {
                        return Unit.INSTANCE;
                    }
                    if (!cancellableContinuation.isActive()) {
                        Job job = objectRef.element;
                        if (job != null && job.isActive()) {
                            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                        }
                        return Unit.INSTANCE;
                    }
                    if (c2387109Gw.LIZIZ.size() < j && second == AggregateStatus.AGGREGATING) {
                        return Unit.INSTANCE;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[ILAAlbumAggregateApi:queryAlbumAssets] collect data: key:");
                    sb2.append(c2387109Gw.LIZ.LJI);
                    sb2.append(" size:");
                    sb2.append(c2387109Gw.LIZIZ.size());
                    c1776240wDL.LJIIJ(StringBuilderCache.release(sb2));
                    CancellableContinuation<C2387109Gw> cancellableContinuation2 = cancellableContinuation;
                    Result.m1866constructorimpl(c2387109Gw);
                    cancellableContinuation2.resumeWith(c2387109Gw);
                    Job job2 = objectRef.element;
                    if (job2 != null) {
                        Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (sharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
