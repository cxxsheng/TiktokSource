package com.bytedance.android.shopping.abscontainer.commonbiz.customevent;

import X.C355400Dpn;
import X.C355810DqS;
import X.C355860DqX;
import X.C356350DrK;
import X.InterfaceC355460Dpt;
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

@DebugMetadata(c = "com.bytedance.android.shopping.abscontainer.commonbiz.customevent.SelfSubmitEvent$handleOrderFail$1", f = "SelfSubmitEvent.kt", i = {}, l = {166}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes53.dex */
public final class SelfSubmitEvent$handleOrderFail$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C355860DqX $response;
    public int label;
    public final /* synthetic */ C355400Dpn<InterfaceC355460Dpt, C355810DqS> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelfSubmitEvent$handleOrderFail$1(C355860DqX c355860DqX, C355400Dpn<InterfaceC355460Dpt, C355810DqS> c355400Dpn, Continuation<? super SelfSubmitEvent$handleOrderFail$1> continuation) {
        super(2, continuation);
        this.$response = c355860DqX;
        this.this$0 = c355400Dpn;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SelfSubmitEvent$handleOrderFail$1(this.$response, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long jLongValue;
        Long lLIZ;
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
            C356350DrK c356350DrKLJI = this.$response.LJI();
            if (c356350DrKLJI != null && (lLIZ = c356350DrKLJI.LIZ()) != null) {
                jLongValue = lLIZ.longValue();
            } else {
                jLongValue = 0;
            }
            this.label = 1;
            if (DelayKt.delay(jLongValue, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        ((InterfaceC355460Dpt) this.this$0.LIZ.LIZ).LJFF(true);
        return Unit.INSTANCE;
    }
}
