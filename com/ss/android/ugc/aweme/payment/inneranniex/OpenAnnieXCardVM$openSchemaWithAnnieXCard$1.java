package com.ss.android.ugc.aweme.payment.inneranniex;

import X.C1573880qwx;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.inneranniex.OpenAnnieXCardVM$openSchemaWithAnnieXCard$1", f = "OpenAnnieXCardVM.kt", i = {}, l = {28}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class OpenAnnieXCardVM$openSchemaWithAnnieXCard$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1573880qwx $data;
    public int label;
    public final /* synthetic */ OpenAnnieXCardVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenAnnieXCardVM$openSchemaWithAnnieXCard$1(OpenAnnieXCardVM openAnnieXCardVM, C1573880qwx c1573880qwx, Continuation<? super OpenAnnieXCardVM$openSchemaWithAnnieXCard$1> continuation) {
        super(2, continuation);
        this.this$0 = openAnnieXCardVM;
        this.$data = c1573880qwx;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OpenAnnieXCardVM$openSchemaWithAnnieXCard$1(this.this$0, this.$data, continuation);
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
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            MutableSharedFlow<C1573880qwx> mutableSharedFlow = this.this$0.c;
            C1573880qwx c1573880qwx = this.$data;
            this.label = 1;
            if (mutableSharedFlow.emit(c1573880qwx, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
