package com.ss.android.ugc.aweme.pizza_impl.strategy.common;

import X.InterfaceC1790950wb4;
import com.ss.android.ugc.aweme.pizza_impl.keva.PzKevaManager;
import java.util.Map;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pizza_impl.strategy.common.PzCurrentVersionLimit$componentLifeCycleObserver$1$onChanged$1", f = "PzCurrentVersionLimit.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class PzCurrentVersionLimit$componentLifeCycleObserver$1$onChanged$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC1790950wb4 $component;
    public int label;
    public final /* synthetic */ PzCurrentVersionLimit this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PzCurrentVersionLimit$componentLifeCycleObserver$1$onChanged$1(PzCurrentVersionLimit pzCurrentVersionLimit, InterfaceC1790950wb4 interfaceC1790950wb4, Continuation<? super PzCurrentVersionLimit$componentLifeCycleObserver$1$onChanged$1> continuation) {
        super(2, continuation);
        this.this$0 = pzCurrentVersionLimit;
        this.$component = interfaceC1790950wb4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PzCurrentVersionLimit$componentLifeCycleObserver$1$onChanged$1(this.this$0, this.$component, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ((Map) this.this$0.LIZLLL.getValue()).remove(this.$component);
            Lazy lazy = PzKevaManager.LIZ;
            PzKevaManager.LIZIZ(this.$component.id());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
