package com.ss.android.ugc.aweme.detail.ultra.component.arch.context;

import com.ss.android.ugc.aweme.detail.ultra.context.LoadingState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.detail.ultra.component.arch.context.RepositoryComponent$observeLoadingState$1", f = "RepositoryComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class RepositoryComponent$observeLoadingState$1 extends SuspendLambda implements Function2<LoadingState, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<LoadingState, Unit> $action;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RepositoryComponent$observeLoadingState$1(Function1<? super LoadingState, Unit> function1, Continuation<? super RepositoryComponent$observeLoadingState$1> continuation) {
        super(2, continuation);
        this.$action = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RepositoryComponent$observeLoadingState$1 repositoryComponent$observeLoadingState$1 = new RepositoryComponent$observeLoadingState$1(this.$action, continuation);
        repositoryComponent$observeLoadingState$1.L$0 = obj;
        return repositoryComponent$observeLoadingState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(LoadingState loadingState, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(loadingState, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.$action.invoke(this.L$0);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
