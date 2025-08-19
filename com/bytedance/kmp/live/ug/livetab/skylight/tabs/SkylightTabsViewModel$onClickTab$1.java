package com.bytedance.kmp.live.ug.livetab.skylight.tabs;

import X.InterfaceC384440EvX;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightEnvironment;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.model.KMPTabUIInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsViewModel$onClickTab$1", f = "SkylightTabsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SkylightTabsViewModel$onClickTab$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ KMPTabUIInfo $tab;
    public int label;
    public final /* synthetic */ SkylightTabsViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkylightTabsViewModel$onClickTab$1(SkylightTabsViewModel skylightTabsViewModel, KMPTabUIInfo kMPTabUIInfo, Continuation<? super SkylightTabsViewModel$onClickTab$1> continuation) {
        super(2, continuation);
        this.this$0 = skylightTabsViewModel;
        this.$tab = kMPTabUIInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SkylightTabsViewModel$onClickTab$1(this.this$0, this.$tab, continuation);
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
            LiveTabSkylightEnvironment liveTabSkylightEnvironment = this.this$0.LIZ.LIZIZ;
            if (liveTabSkylightEnvironment != null && (interfaceC384440EvX = liveTabSkylightEnvironment.LIZJ) != null) {
                interfaceC384440EvX.LIZIZ(this.$tab);
                interfaceC384440EvX.LIZJ(5);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
