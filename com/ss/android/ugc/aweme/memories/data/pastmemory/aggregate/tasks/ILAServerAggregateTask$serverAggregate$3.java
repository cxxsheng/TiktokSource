package com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks;

import X.C1388370m7k;
import com.bytedance.ilasdk.internal.ILASDKImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.ILAServerAggregateTask$serverAggregate$3$1$1;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.ILAServerAggregateTask$serverAggregate$3", f = "ILAServerAggregateTask.kt", i = {}, l = {203}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ILAServerAggregateTask$serverAggregate$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<Job> $jobRef;
    public final /* synthetic */ C1388370m7k $observer;
    public final /* synthetic */ String $taskId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILAServerAggregateTask$serverAggregate$3(String str, Ref.ObjectRef<Job> objectRef, C1388370m7k c1388370m7k, Continuation<? super ILAServerAggregateTask$serverAggregate$3> continuation) {
        super(2, continuation);
        this.$taskId = str;
        this.$jobRef = objectRef;
        this.$observer = c1388370m7k;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ILAServerAggregateTask$serverAggregate$3(this.$taskId, this.$jobRef, this.$observer, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IMemoriesService iMemoriesServiceMemoriesService;
        ILocalMemoryHelper iLocalMemoryHelperLocalMemoryHelper;
        SharedFlow<Boolean> memoriesEntranceStatusChangeEvent;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null && (iMemoriesServiceMemoriesService = orNull.memoriesService()) != null && (iLocalMemoryHelperLocalMemoryHelper = iMemoriesServiceMemoriesService.localMemoryHelper()) != null && (memoriesEntranceStatusChangeEvent = iLocalMemoryHelperLocalMemoryHelper.getMemoriesEntranceStatusChangeEvent()) != null) {
                final String str = this.$taskId;
                final Ref.ObjectRef<Job> objectRef = this.$jobRef;
                final C1388370m7k c1388370m7k = this.$observer;
                FlowCollector<? super Boolean> flowCollector = new FlowCollector() { // from class: X.0KcL
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        if (!((Boolean) obj2).booleanValue()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("change memoriesEntranceStatus cancel task:");
                            sb.append(str);
                            C1387700m6f.LJII("ILAServerAggregateTask", StringBuilderCache.release(sb));
                            ILASDKImpl iLASDKImpl = C1776050wD2.LIZ;
                            iLASDKImpl.getClass();
                            iLASDKImpl.LIZ(str);
                            Job job = objectRef.element;
                            if (job != null) {
                                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                            }
                            Object objWithContext = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new ILAServerAggregateTask$serverAggregate$3$1$1(c1388370m7k, null), continuation);
                            if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                return Unit.INSTANCE;
                            }
                            return objWithContext;
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (memoriesEntranceStatusChangeEvent.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return Unit.INSTANCE;
            }
        }
        throw new KotlinNothingValueException();
    }
}
