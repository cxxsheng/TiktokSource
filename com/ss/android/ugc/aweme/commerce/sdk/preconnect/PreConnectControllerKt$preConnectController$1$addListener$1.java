package com.ss.android.ugc.aweme.commerce.sdk.preconnect;

import X.InterfaceC415580GBd;
import X.InterfaceC415790GBy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectControllerKt$preConnectController$1$addListener$1", f = "PreConnectController.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PreConnectControllerKt$preConnectController$1$addListener$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC415790GBy $listener;
    public int label;
    public final /* synthetic */ PreConnectControllerKt$preConnectController$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreConnectControllerKt$preConnectController$1$addListener$1(PreConnectControllerKt$preConnectController$1 preConnectControllerKt$preConnectController$1, InterfaceC415790GBy interfaceC415790GBy, Continuation<? super PreConnectControllerKt$preConnectController$1$addListener$1> continuation) {
        super(2, continuation);
        this.this$0 = preConnectControllerKt$preConnectController$1;
        this.$listener = interfaceC415790GBy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PreConnectControllerKt$preConnectController$1$addListener$1(this.this$0, this.$listener, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC415580GBd interfaceC415580GBd;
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
            PreConnectControllerKt$preConnectController$1 preConnectControllerKt$preConnectController$1 = this.this$0;
            this.label = 1;
            obj = preConnectControllerKt$preConnectController$1.LIZIZ(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if ((obj instanceof InterfaceC415580GBd) && (interfaceC415580GBd = (InterfaceC415580GBd) obj) != null) {
            Boxing.boxBoolean(interfaceC415580GBd.LIZ(this.$listener));
        }
        return Unit.INSTANCE;
    }
}
