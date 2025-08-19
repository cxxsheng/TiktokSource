package com.ss.android.ugc.aweme.album.ilasdk;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.ss.android.ugc.aweme.album.ilasdk.callback.ILAScanObserver;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.ilasdk.ILASDKExt$startScan$2", f = "ILASDKExt.kt", i = {}, l = {162}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ILASDKExt$startScan$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LifecycleOwner $lifecycleOwner;
    public final /* synthetic */ Ref.ObjectRef<Job> $observerJob;
    public final /* synthetic */ ILAScanObserver $scanObserver;
    public final /* synthetic */ SharedFlow<JediUnitEvent> $triggerEvent;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILASDKExt$startScan$2(SharedFlow<JediUnitEvent> sharedFlow, LifecycleOwner lifecycleOwner, ILAScanObserver iLAScanObserver, Ref.ObjectRef<Job> objectRef, Continuation<? super ILASDKExt$startScan$2> continuation) {
        super(2, continuation);
        this.$triggerEvent = sharedFlow;
        this.$lifecycleOwner = lifecycleOwner;
        this.$scanObserver = iLAScanObserver;
        this.$observerJob = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ILASDKExt$startScan$2(this.$triggerEvent, this.$lifecycleOwner, this.$scanObserver, this.$observerJob, continuation);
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
            SharedFlow<JediUnitEvent> sharedFlow = this.$triggerEvent;
            final LifecycleOwner lifecycleOwner = this.$lifecycleOwner;
            final ILAScanObserver iLAScanObserver = this.$scanObserver;
            final Ref.ObjectRef<Job> objectRef = this.$observerJob;
            FlowCollector<? super JediUnitEvent> flowCollector = new FlowCollector() { // from class: X.0981
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    lifecycleOwner.getLifecycle().addObserver(iLAScanObserver);
                    Job job = objectRef.element;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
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
