package com.bytedance.kmp.live.ug.livetab.skylight;

import X.C0EV9;
import X.C384320EvL;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightKt$LiveTabSkylight$2$1", f = "LiveTabSkylight.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LiveTabSkylightKt$LiveTabSkylight$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LiveTabSkylightEnvironment $environment;
    public final /* synthetic */ C0EV9<C384320EvL> $uiState$delegate;
    public final /* synthetic */ LiveTabSkylightViewModel $viewModel;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveTabSkylightKt$LiveTabSkylight$2$1(LiveTabSkylightEnvironment liveTabSkylightEnvironment, LiveTabSkylightViewModel liveTabSkylightViewModel, C0EV9<C384320EvL> c0ev9, Continuation<? super LiveTabSkylightKt$LiveTabSkylight$2$1> continuation) {
        super(2, continuation);
        this.$environment = liveTabSkylightEnvironment;
        this.$viewModel = liveTabSkylightViewModel;
        this.$uiState$delegate = c0ev9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LiveTabSkylightKt$LiveTabSkylight$2$1(this.$environment, this.$viewModel, this.$uiState$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$uiState$delegate.getValue().LJI != this.$environment.LJIIIZ) {
                this.$viewModel.LIZ.getValue().LJI = this.$environment.LJIIIZ;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
