package com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.ui;

import X.InterfaceC384440EvX;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightEnvironment;
import com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.vm.SkyLightOftenWatchViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.ui.SkyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$1$1$2$1", f = "SkyLightOftenWatchComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SkyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$1$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ SkyLightOftenWatchViewModel $oftenWatchVm;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$1$1$2$1(SkyLightOftenWatchViewModel skyLightOftenWatchViewModel, Continuation<? super SkyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$1$1$2$1> continuation) {
        super(2, continuation);
        this.$oftenWatchVm = skyLightOftenWatchViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SkyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$1$1$2$1(this.$oftenWatchVm, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC384440EvX interfaceC384440EvX;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            LiveTabSkylightEnvironment liveTabSkylightEnvironment = this.$oftenWatchVm.LIZ.LIZIZ;
            if (liveTabSkylightEnvironment != null && (interfaceC384440EvX = liveTabSkylightEnvironment.LIZJ) != null) {
                interfaceC384440EvX.LJFF();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
