package com.bytedance.ies.ugc.aha.util.coroutines;

import X.C09FG;
import X.C09I9;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aha.util.coroutines.UseCase$invoke$2", f = "CoroutineUseCase.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class UseCase$invoke$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C09I9<Object>>, Object> {
    public final /* synthetic */ Object $parameters;
    public int label;
    public final /* synthetic */ C09FG<Object, Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UseCase$invoke$2(C09FG<Object, Object> c09fg, Object obj, Continuation<? super UseCase$invoke$2> continuation) {
        super(2, continuation);
        this.this$0 = c09fg;
        this.$parameters = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UseCase$invoke$2(this.this$0, this.$parameters, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C09I9<Object>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                kotlin.ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            kotlin.ResultKt.throwOnFailure(obj);
            C09FG<Object, Object> c09fg = this.this$0;
            Object obj2 = this.$parameters;
            this.label = 1;
            obj = c09fg.LIZ(obj2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return new C09I9(obj);
    }
}
