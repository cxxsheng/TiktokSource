package com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate;

import X.C1776240wDL;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateKeva;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateApiImpl$initObserver$1", f = "ILAAlbumAggregateApiImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ILAAlbumAggregateApiImpl$initObserver$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public ILAAlbumAggregateApiImpl$initObserver$1(Continuation<? super ILAAlbumAggregateApiImpl$initObserver$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ILAAlbumAggregateApiImpl$initObserver$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateApiImpl$initObserver$1$1", f = "ILAAlbumAggregateApiImpl.kt", i = {}, l = {268}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateApiImpl$initObserver$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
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
                ILAAlbumAggregateRepo.LIZ.getClass();
                SharedFlow sharedFlow = (SharedFlow) ILAAlbumAggregateRepo.LIZIZ.getValue();
                FlowCollector flowCollector = new FlowCollector() { // from class: X.09Gx
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        C2387109Gw c2387109Gw = (C2387109Gw) obj2;
                        C1776240wDL c1776240wDL = C1776240wDL.LIZJ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[ILAAlbumAggregateApi:aggregatedEvent] key:");
                        sb.append(c2387109Gw.LIZ.LJI);
                        sb.append(" aggregate finish! assets size:");
                        sb.append(c2387109Gw.LIZIZ.size());
                        c1776240wDL.LJIIJ(StringBuilderCache.release(sb));
                        Lazy lazy = ILAAlbumAggregateKeva.LIZ;
                        String str = c2387109Gw.LIZ.LJI;
                        Keva kevaLIZ = ILAAlbumAggregateKeva.LIZ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("cnt_");
                        sb2.append(str);
                        kevaLIZ.storeLong(StringBuilderCache.release(sb2), c2387109Gw.LIZIZ.size());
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

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1776240wDL c1776240wDL = C1776240wDL.LIZJ;
            c1776240wDL.LJIIJ("[ILAAlbumAggregateApi:initObserver] before load class");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[ILAAlbumAggregateApi:initObserver] repo:");
            sb.append(ILAAlbumAggregateRepo.class.getName());
            sb.append(" reply cache size :");
            ILAAlbumAggregateRepo.LIZ.getClass();
            sb.append(((SharedFlow) ILAAlbumAggregateRepo.LIZIZ.getValue()).getReplayCache().size());
            c1776240wDL.LJIIJ(StringBuilderCache.release(sb));
            BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(ProcessLifecycleOwner.Companion.get().getLifecycle()), Dispatchers.getMain().getImmediate(), null, new AnonymousClass1(null), 2, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
