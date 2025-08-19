package com.ss.android.ugc.aweme.homepage.operation.data;

import X.InterfaceC807002yn;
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
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.operation.data.HomeOperationDataManager$getConfigByNameAsync$1", f = "HomeOperationDataManager.kt", i = {}, l = {210}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class HomeOperationDataManager$getConfigByNameAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Object, Unit> $callback;
    public final /* synthetic */ Class<? extends InterfaceC807002yn> $configClazz;
    public final /* synthetic */ String $name;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeOperationDataManager$getConfigByNameAsync$1(Class<? extends InterfaceC807002yn> cls, Function1<Object, Unit> function1, String str, Continuation<? super HomeOperationDataManager$getConfigByNameAsync$1> continuation) {
        super(2, continuation);
        this.$configClazz = cls;
        this.$callback = function1;
        this.$name = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HomeOperationDataManager$getConfigByNameAsync$1(this.$configClazz, this.$callback, this.$name, continuation);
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
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault();
            HomeOperationDataManager$getConfigByNameAsync$1$config$1 homeOperationDataManager$getConfigByNameAsync$1$config$1 = new HomeOperationDataManager$getConfigByNameAsync$1$config$1(this.$name, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault, homeOperationDataManager$getConfigByNameAsync$1$config$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (Intrinsics.areEqual(obj.getClass(), this.$configClazz)) {
            this.$callback.invoke(obj);
        } else {
            this.$callback.invoke(null);
        }
        return Unit.INSTANCE;
    }
}
