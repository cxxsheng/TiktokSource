package com.ss.android.ugc.aweme.homepage.operation.data;

import X.InterfaceC807002yn;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.operation.data.HomeOperationDataManager$getConfigByNameAsync$1$config$1", f = "HomeOperationDataManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class HomeOperationDataManager$getConfigByNameAsync$1$config$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InterfaceC807002yn>, Object> {
    public final /* synthetic */ String $name;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeOperationDataManager$getConfigByNameAsync$1$config$1(String str, Continuation<? super HomeOperationDataManager$getConfigByNameAsync$1$config$1> continuation) {
        super(2, continuation);
        this.$name = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HomeOperationDataManager$getConfigByNameAsync$1$config$1(this.$name, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InterfaceC807002yn> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            HomeOperationDataManager homeOperationDataManager = HomeOperationDataManager.LIZ;
            String str = this.$name;
            homeOperationDataManager.getClass();
            return HomeOperationDataManager.LIZLLL(str);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
