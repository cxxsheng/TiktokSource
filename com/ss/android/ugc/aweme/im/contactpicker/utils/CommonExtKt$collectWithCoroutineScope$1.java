package com.ss.android.ugc.aweme.im.contactpicker.utils;

import X.C2320208wH;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.utils.CommonExtKt$collectWithCoroutineScope$1", f = "CommonExt.kt", i = {}, l = {21}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CommonExtKt$collectWithCoroutineScope$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<Object, Continuation<? super Unit>, Object> $action;
    public final /* synthetic */ Flow<Object> $this_collectWithCoroutineScope;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CommonExtKt$collectWithCoroutineScope$1(Flow<Object> flow, Function2<Object, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super CommonExtKt$collectWithCoroutineScope$1> continuation) {
        super(2, continuation);
        this.$this_collectWithCoroutineScope = flow;
        this.$action = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommonExtKt$collectWithCoroutineScope$1(this.$this_collectWithCoroutineScope, this.$action, continuation);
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
            Flow<Object> flow = this.$this_collectWithCoroutineScope;
            C2320208wH c2320208wH = new C2320208wH(this.$action);
            this.label = 1;
            if (flow.collect(c2320208wH, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
