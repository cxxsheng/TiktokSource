package com.bytedance.android.shopping.abscontainer.commonbiz.module;

import X.C354960Dp5;
import X.C354970Dp6;
import X.C355810DqS;
import X.C356730Drw;
import X.InterfaceC355890Dqa;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.bytedance.android.shopping.abscontainer.commonbiz.module.CoreFlowModule$onFakeRetry$1", f = "CoreFlowModule.kt", i = {}, l = {253}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes53.dex */
public final class CoreFlowModule$onFakeRetry$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C354960Dp5 $lastErrorViewModel;
    public int label;
    public final /* synthetic */ CoreFlowModule<InterfaceC355890Dqa, C355810DqS> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoreFlowModule$onFakeRetry$1(CoreFlowModule<InterfaceC355890Dqa, C355810DqS> coreFlowModule, C354960Dp5 c354960Dp5, Continuation<? super CoreFlowModule$onFakeRetry$1> continuation) {
        super(2, continuation);
        this.this$0 = coreFlowModule;
        this.$lastErrorViewModel = c354960Dp5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CoreFlowModule$onFakeRetry$1(this.this$0, this.$lastErrorViewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C354960Dp5 c354960Dp5;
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
            this.label = 1;
            if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        ((InterfaceC355890Dqa) this.this$0.LIZ.LIZ).LJIIL().LIZJ(new C354970Dp6(false, false, false, false, 14));
        C356730Drw<C354960Dp5> c356730DrwLIZIZ = ((InterfaceC355890Dqa) this.this$0.LIZ.LIZ).LIZIZ();
        C354960Dp5 c354960Dp52 = this.$lastErrorViewModel;
        if (c354960Dp52 != null) {
            c354960Dp5 = new C354960Dp5(c354960Dp52.LIZJ, c354960Dp52.LIZLLL, c354960Dp52.LJ, c354960Dp52.LJFF, c354960Dp52.LJI, true, c354960Dp52.LIZIZ);
        } else {
            c354960Dp5 = null;
        }
        c356730DrwLIZIZ.LIZJ(c354960Dp5);
        return Unit.INSTANCE;
    }
}
