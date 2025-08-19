package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.context;

import com.ss.android.ugc.aweme.c2page.common.newarchitecture.context.RefreshStatus;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.context.C2StateContextImpl$observeRefreshStatus$1", f = "C2StateContextImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class C2StateContextImpl$observeRefreshStatus$1 extends SuspendLambda implements Function2<RefreshStatus, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<RefreshStatus, Unit> $action;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2StateContextImpl$observeRefreshStatus$1(Function1<? super RefreshStatus, Unit> function1, Continuation<? super C2StateContextImpl$observeRefreshStatus$1> continuation) {
        super(2, continuation);
        this.$action = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C2StateContextImpl$observeRefreshStatus$1 c2StateContextImpl$observeRefreshStatus$1 = new C2StateContextImpl$observeRefreshStatus$1(this.$action, continuation);
        c2StateContextImpl$observeRefreshStatus$1.L$0 = obj;
        return c2StateContextImpl$observeRefreshStatus$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(RefreshStatus refreshStatus, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(refreshStatus, continuation)).invokeSuspend(Unit.INSTANCE);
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
