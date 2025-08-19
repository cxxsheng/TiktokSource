package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Add missing generic type declarations: [R] */
@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chatthemesettingpge.UseCase$invoke$2", f = "ChatThemeDataUseCase.kt", i = {}, l = {129}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class UseCase$invoke$2<R> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends R>>, Object> {
    public final /* synthetic */ P $parameters;
    public int label;
    public final /* synthetic */ UseCase<P, R> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UseCase$invoke$2(UseCase<? super P, R> useCase, P p, Continuation<? super UseCase$invoke$2> continuation) {
        super(2, continuation);
        this.this$0 = useCase;
        this.$parameters = p;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UseCase$invoke$2(this.this$0, this.$parameters, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends R>> continuation) {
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
            UseCase<P, R> useCase = this.this$0;
            P p = this.$parameters;
            this.label = 1;
            obj = useCase.LIZ(p, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Result.m1866constructorimpl(obj);
        return Result.m1865boximpl(obj);
    }
}
