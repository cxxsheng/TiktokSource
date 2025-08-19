package com.bytedance.android.shopping.abscontainer.commonbiz.module;

import X.C355020DpB;
import X.C355810DqS;
import X.InterfaceC355000Dp9;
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

@DebugMetadata(c = "com.bytedance.android.shopping.abscontainer.commonbiz.module.CheckPayStatusModule$closePage$1", f = "CheckPayStatusModule.kt", i = {}, l = {418}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes53.dex */
public final class CheckPayStatusModule$closePage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $closeMethod;
    public int label;
    public final /* synthetic */ C355020DpB<InterfaceC355460Dpt, C355810DqS> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckPayStatusModule$closePage$1(C355020DpB<InterfaceC355460Dpt, C355810DqS> c355020DpB, String str, Continuation<? super CheckPayStatusModule$closePage$1> continuation) {
        super(2, continuation);
        this.this$0 = c355020DpB;
        this.$closeMethod = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CheckPayStatusModule$closePage$1(this.this$0, this.$closeMethod, continuation);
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
            this.label = 1;
            if (DelayKt.delay(400L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        ((InterfaceC355000Dp9) this.this$0.LIZ.LIZ).setCloseMethod(this.$closeMethod);
        this.this$0.LIZ.LJFF.closeContainer();
        return Unit.INSTANCE;
    }
}
