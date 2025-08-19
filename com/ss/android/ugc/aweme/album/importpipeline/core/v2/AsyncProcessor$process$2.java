package com.ss.android.ugc.aweme.album.importpipeline.core.v2;

import X.C1880220yv3;
import X.C1880290yvA;
import X.InterfaceC376400EiZ;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* JADX INFO: Add missing generic type declarations: [T] */
@DebugMetadata(c = "com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor$process$2", f = "AsyncProcessor.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_10}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class AsyncProcessor$process$2<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
    public final /* synthetic */ List<Pair<TarotProcessorScene, Deferred<Object>>> $deferredList;
    public final /* synthetic */ T $output;
    public final /* synthetic */ C1880220yv3 $pipelineContext;
    public final /* synthetic */ InterfaceC376400EiZ<T> $processorCallback;
    public final /* synthetic */ C1880290yvA $taskContext;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AsyncProcessor<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncProcessor$process$2(AsyncProcessor<T> asyncProcessor, List<Pair<TarotProcessorScene, Deferred<Object>>> list, C1880290yvA c1880290yvA, C1880220yv3 c1880220yv3, T t2, InterfaceC376400EiZ<T> interfaceC376400EiZ, Continuation<? super AsyncProcessor$process$2> continuation) {
        super(2, continuation);
        this.this$0 = asyncProcessor;
        this.$deferredList = list;
        this.$taskContext = c1880290yvA;
        this.$pipelineContext = c1880220yv3;
        this.$output = t2;
        this.$processorCallback = interfaceC376400EiZ;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AsyncProcessor$process$2 asyncProcessor$process$2 = new AsyncProcessor$process$2(this.this$0, this.$deferredList, this.$taskContext, this.$pipelineContext, this.$output, this.$processorCallback, continuation);
        asyncProcessor$process$2.L$0 = obj;
        return asyncProcessor$process$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor$process$2$1", f = "AsyncProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor$process$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
        public final /* synthetic */ Deferred<Result<Unit>> $deferred;
        public final /* synthetic */ List<Pair<TarotProcessorScene, Deferred<Object>>> $deferredList;
        public final /* synthetic */ T $output;
        public final /* synthetic */ InterfaceC376400EiZ<T> $processorCallback;
        public int label;
        public final /* synthetic */ AsyncProcessor<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(List<Pair<TarotProcessorScene, Deferred<Object>>> list, AsyncProcessor<T> asyncProcessor, Deferred<Result<Unit>> deferred, InterfaceC376400EiZ<T> interfaceC376400EiZ, T t2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$deferredList = list;
            this.this$0 = asyncProcessor;
            this.$deferred = deferred;
            this.$processorCallback = interfaceC376400EiZ;
            this.$output = t2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$deferredList, this.this$0, this.$deferred, this.$processorCallback, this.$output, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$deferredList.add(TuplesKt.to(this.this$0.LIZ(), this.$deferred));
                this.$processorCallback.LIZ(this.this$0, this.$output);
                return this.$output;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objWithContext = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objWithContext);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objWithContext);
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new AsyncProcessor$process$2$deferred$1(this.this$0, this.$deferredList, this.$taskContext, this.$pipelineContext, this.$output, null), 3, null);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$deferredList, this.this$0, deferredAsync$default, this.$processorCallback, this.$output, null);
            this.label = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return objWithContext;
    }
}
