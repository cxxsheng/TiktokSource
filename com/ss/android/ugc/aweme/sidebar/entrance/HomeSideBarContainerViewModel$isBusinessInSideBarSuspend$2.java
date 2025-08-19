package com.ss.android.ugc.aweme.sidebar.entrance;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarContainerViewModel$isBusinessInSideBarSuspend$2", f = "HomeSideBarContainerViewModel.kt", i = {}, l = {241}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class HomeSideBarContainerViewModel$isBusinessInSideBarSuspend$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $businessId;
    public final /* synthetic */ Function1<Boolean, Unit> $callback;
    public int label;
    public final /* synthetic */ HomeSideBarContainerViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HomeSideBarContainerViewModel$isBusinessInSideBarSuspend$2(HomeSideBarContainerViewModel homeSideBarContainerViewModel, String str, Function1<? super Boolean, Unit> function1, Continuation<? super HomeSideBarContainerViewModel$isBusinessInSideBarSuspend$2> continuation) {
        super(2, continuation);
        this.this$0 = homeSideBarContainerViewModel;
        this.$businessId = str;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HomeSideBarContainerViewModel$isBusinessInSideBarSuspend$2(this.this$0, this.$businessId, this.$callback, continuation);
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
            HomeSideBarContainerViewModel homeSideBarContainerViewModel = this.this$0;
            String str = this.$businessId;
            Function1<Boolean, Unit> function1 = this.$callback;
            this.label = 1;
            if (homeSideBarContainerViewModel.jl1(str, function1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
