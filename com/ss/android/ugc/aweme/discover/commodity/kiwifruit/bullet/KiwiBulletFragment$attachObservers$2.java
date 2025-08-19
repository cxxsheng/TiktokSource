package com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet;

import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBulletFragment;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiBulletFragment$attachObservers$2", f = "KiwiBulletFragment.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class KiwiBulletFragment$attachObservers$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ KiwiBulletFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KiwiBulletFragment$attachObservers$2(KiwiBulletFragment kiwiBulletFragment, Continuation<? super KiwiBulletFragment$attachObservers$2> continuation) {
        super(2, continuation);
        this.this$0 = kiwiBulletFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new KiwiBulletFragment$attachObservers$2(this.this$0, continuation);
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
            SharedFlow<Unit> closeKiwiModeAction = this.this$0.uV().getCloseKiwiModeAction();
            final KiwiBulletFragment kiwiBulletFragment = this.this$0;
            FlowCollector<? super Unit> flowCollector = new FlowCollector() { // from class: X.0LSG
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    KiwiBulletFragment kiwiBulletFragment2 = kiwiBulletFragment;
                    CoroutineScope coroutineScope = kiwiBulletFragment2.e;
                    if (coroutineScope != null) {
                        CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
                    }
                    kiwiBulletFragment2.e = null;
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (closeKiwiModeAction.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
