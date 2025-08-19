package com.ss.android.ugc.aweme.feed.danmaku.ultra.compat;

import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$timeoutInsertNull$1", f = "DanmakuMaskCompat.kt", i = {0}, l = {101}, m = "invokeSuspend", n = {"timeoutJob"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class DanmakuMaskCompat$timeoutInsertNull$1 extends SuspendLambda implements Function2<ProducerScope<Object>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Flow<Object> $this_timeoutInsertNull;
    public final /* synthetic */ long $timeoutMillis;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuMaskCompat$timeoutInsertNull$1(Flow<Object> flow, long j, Continuation<? super DanmakuMaskCompat$timeoutInsertNull$1> continuation) {
        super(2, continuation);
        this.$this_timeoutInsertNull = flow;
        this.$timeoutMillis = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DanmakuMaskCompat$timeoutInsertNull$1 danmakuMaskCompat$timeoutInsertNull$1 = new DanmakuMaskCompat$timeoutInsertNull$1(this.$this_timeoutInsertNull, this.$timeoutMillis, continuation);
        danmakuMaskCompat$timeoutInsertNull$1.L$0 = obj;
        return danmakuMaskCompat$timeoutInsertNull$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope<Object> producerScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Job jobLaunch$default;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                jobLaunch$default = (Job) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, 1, (Object) null);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, 1, (Object) null);
                    throw th;
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.currentTimeMillis();
        jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(producerScope, null, null, new DanmakuMaskCompat$timeoutInsertNull$1$timeoutJob$1(this.$timeoutMillis, longRef, producerScope, null), 3, null);
        try {
            Flow<Object> flow = this.$this_timeoutInsertNull;
            FlowCollector<? super Object> flowCollector = new FlowCollector() { // from class: X.08wY
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(T t2, Continuation<? super Unit> continuation) {
                    longRef.element = System.currentTimeMillis();
                    Object objSend = producerScope.send(t2, continuation);
                    if (objSend == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objSend;
                    }
                    return Unit.INSTANCE;
                }
            };
            this.L$0 = jobLaunch$default;
            this.label = 1;
            if (flow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, 1, (Object) null);
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            th = th2;
            Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, 1, (Object) null);
            throw th;
        }
    }
}
