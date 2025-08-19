package com.ss.android.ugc.aweme.kiwi.redux;

import X.C0M4N;
import X.C934030aIw;
import X.InterfaceC23656098p;
import X.InterfaceC934050aIy;
import androidx.core.view.MotionEventCompat;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.kiwi.redux.QMiddlewareDelegate$processAsync$3", f = "Middleware.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_7}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes16.dex */
public final class QMiddlewareDelegate$processAsync$3 extends SuspendLambda implements Function2<InterfaceC23656098p, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Object $data;
    public final /* synthetic */ C0M4N $dispatcher;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C934030aIw<Object, InterfaceC23656098p> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QMiddlewareDelegate$processAsync$3(C934030aIw<Object, InterfaceC23656098p> c934030aIw, C0M4N c0m4n, Object obj, Continuation<? super QMiddlewareDelegate$processAsync$3> continuation) {
        super(2, continuation);
        this.this$0 = c934030aIw;
        this.$dispatcher = c0m4n;
        this.$data = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        QMiddlewareDelegate$processAsync$3 qMiddlewareDelegate$processAsync$3 = new QMiddlewareDelegate$processAsync$3(this.this$0, this.$dispatcher, this.$data, continuation);
        qMiddlewareDelegate$processAsync$3.L$0 = obj;
        return qMiddlewareDelegate$processAsync$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC23656098p interfaceC23656098p, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(interfaceC23656098p, continuation)).invokeSuspend(Unit.INSTANCE);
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
            InterfaceC23656098p interfaceC23656098p = (InterfaceC23656098p) this.L$0;
            InterfaceC934050aIy<Object, TargetAction> interfaceC934050aIy = this.this$0.LIZ;
            C0M4N c0m4n = this.$dispatcher;
            Object obj2 = this.$data;
            this.label = 1;
            if (interfaceC934050aIy.LIZIZ(c0m4n, obj2, interfaceC23656098p, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
