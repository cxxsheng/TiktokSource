package com.ss.android.ugc.aweme.sidebar.entrance;

import android.os.Looper;
import com.GlobalProxyLancet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarContainerViewModel$isBusinessInSideBar$1", f = "HomeSideBarContainerViewModel.kt", i = {}, l = {229}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class HomeSideBarContainerViewModel$isBusinessInSideBar$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $businessId;
    public final /* synthetic */ Function1<Boolean, Unit> $callback;
    public int label;
    public final /* synthetic */ HomeSideBarContainerViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HomeSideBarContainerViewModel$isBusinessInSideBar$1(HomeSideBarContainerViewModel homeSideBarContainerViewModel, String str, Function1<? super Boolean, Unit> function1, Continuation<? super HomeSideBarContainerViewModel$isBusinessInSideBar$1> continuation) {
        super(2, continuation);
        this.this$0 = homeSideBarContainerViewModel;
        this.$businessId = str;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HomeSideBarContainerViewModel$isBusinessInSideBar$1(this.this$0, this.$businessId, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objJl1;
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
            homeSideBarContainerViewModel.getClass();
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                objJl1 = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new HomeSideBarContainerViewModel$isBusinessInSideBarSuspend$2(homeSideBarContainerViewModel, str, function1, null), this);
                if (objJl1 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objJl1 = Unit.INSTANCE;
                }
            } else {
                objJl1 = homeSideBarContainerViewModel.jl1(str, function1, this);
                if (objJl1 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objJl1 = Unit.INSTANCE;
                }
            }
            if (objJl1 == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
