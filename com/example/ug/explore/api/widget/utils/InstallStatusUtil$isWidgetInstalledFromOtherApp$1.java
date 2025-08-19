package com.example.ug.explore.api.widget.utils;

import com.example.ug.explore.api.widget.AppWidgetKey;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.example.ug.explore.api.widget.utils.InstallStatusUtil$isWidgetInstalledFromOtherApp$1", f = "AppWidgetUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class InstallStatusUtil$isWidgetInstalledFromOtherApp$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Boolean, Unit> $callback;
    public final /* synthetic */ AppWidgetKey $key;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InstallStatusUtil$isWidgetInstalledFromOtherApp$1(AppWidgetKey appWidgetKey, Function1<? super Boolean, Unit> function1, Continuation<? super InstallStatusUtil$isWidgetInstalledFromOtherApp$1> continuation) {
        super(2, continuation);
        this.$key = appWidgetKey;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InstallStatusUtil$isWidgetInstalledFromOtherApp$1(this.$key, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            InstallStatusUtil installStatusUtil = InstallStatusUtil.LIZ;
            AppWidgetKey appWidgetKey = this.$key;
            installStatusUtil.getClass();
            this.$callback.invoke(Boxing.boxBoolean(InstallStatusUtil.LIZIZ(appWidgetKey)));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
