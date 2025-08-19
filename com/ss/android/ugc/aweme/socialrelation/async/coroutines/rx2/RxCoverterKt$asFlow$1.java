package com.ss.android.ugc.aweme.socialrelation.async.coroutines.rx2;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;

@DebugMetadata(c = "com.ss.android.ugc.aweme.socialrelation.async.coroutines.rx2.RxCoverterKt$asFlow$1", f = "RxCoverter.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class RxCoverterKt$asFlow$1 extends SuspendLambda implements Function2<ProducerScope<Object>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ObservableSource<Object> $this_asFlow;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RxCoverterKt$asFlow$1(ObservableSource<Object> observableSource, Continuation<? super RxCoverterKt$asFlow$1> continuation) {
        super(2, continuation);
        this.$this_asFlow = observableSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RxCoverterKt$asFlow$1 rxCoverterKt$asFlow$1 = new RxCoverterKt$asFlow$1(this.$this_asFlow, continuation);
        rxCoverterKt$asFlow$1.L$0 = obj;
        return rxCoverterKt$asFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope<Object> producerScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            final AtomicReference atomicReference = new AtomicReference();
            this.$this_asFlow.subscribe(new Observer<Object>() { // from class: X.0FGV
                @Override // io.reactivex.Observer
                public final void onComplete() {
                    SendChannel.DefaultImpls.close$default(producerScope, null, 1, null);
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    producerScope.close(e);
                }

                @Override // io.reactivex.Observer
                public final void onNext(Object t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    try {
                        ChannelResult.m3534isSuccessimpl(producerScope.mo3514trySendJP2dKIU(t2));
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc7.asy.coroutines.rx2.RxCoverterKt$asFlow$1$observer$1", "onex", "java/lang/InterruptedException", ProfileManager.VERSION);
                    }
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    AtomicReference<Disposable> atomicReference2 = atomicReference;
                    while (!atomicReference2.compareAndSet(null, d)) {
                        if (atomicReference2.get() != null) {
                            d.dispose();
                            return;
                        }
                    }
                }
            });
            ALambdaS863S0100000_32 aLambdaS863S0100000_32 = new ALambdaS863S0100000_32(atomicReference, (AtomicReference<Disposable>) 387);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, aLambdaS863S0100000_32, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
