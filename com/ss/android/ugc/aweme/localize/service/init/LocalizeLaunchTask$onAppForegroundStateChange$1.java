package com.ss.android.ugc.aweme.localize.service.init;

import X.C376740Ej7;
import com.GlobalProxyLancet;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.service.init.LocalizeLaunchTask$onAppForegroundStateChange$1", f = "LocalizeLaunchTask.kt", i = {}, l = {119, BuildConfig.VERSION_CODE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LocalizeLaunchTask$onAppForegroundStateChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ LocalizeLaunchTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalizeLaunchTask$onAppForegroundStateChange$1(LocalizeLaunchTask localizeLaunchTask, Continuation<? super LocalizeLaunchTask$onAppForegroundStateChange$1> continuation) {
        super(2, continuation);
        this.this$0 = localizeLaunchTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalizeLaunchTask$onAppForegroundStateChange$1(this.this$0, continuation);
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
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            LocalizeLaunchTask localizeLaunchTask = this.this$0;
            if (localizeLaunchTask.LIZ) {
                C376740Ej7 c376740Ej7 = new C376740Ej7(5);
                LocalizeLaunchTask localizeLaunchTask2 = this.this$0;
                this.label = 1;
                if (localizeLaunchTask2.LIZ(c376740Ej7, false, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                InitTaskFrom initTaskFrom = InitTaskFrom.HotLaunch;
                this.label = 2;
                Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new LocalizeLaunchTask$initData$2(localizeLaunchTask, initTaskFrom, false, null), this);
                if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objWithContext = Unit.INSTANCE;
                }
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
