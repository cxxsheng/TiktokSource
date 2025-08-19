package com.ss.android.ugc.aweme.xtab.newtab.component;

import X.C932530aGW;
import X.C933140aHV;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xtab.newtab.component.LiveChannelRefreshControlComponent$onViewCreated$3", f = "LiveChannelRefreshControlComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LiveChannelRefreshControlComponent$onViewCreated$3 extends SuspendLambda implements Function3<Boolean, C933140aHV, Continuation<? super Unit>, Object> {
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ LiveChannelRefreshControlComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveChannelRefreshControlComponent$onViewCreated$3(LiveChannelRefreshControlComponent liveChannelRefreshControlComponent, Continuation<? super LiveChannelRefreshControlComponent$onViewCreated$3> continuation) {
        super(3, continuation);
        this.this$0 = liveChannelRefreshControlComponent;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, C933140aHV c933140aHV, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), c933140aHV, continuation);
    }

    public final Object invoke(boolean z, C933140aHV c933140aHV, Continuation<? super Unit> continuation) {
        LiveChannelRefreshControlComponent$onViewCreated$3 liveChannelRefreshControlComponent$onViewCreated$3 = new LiveChannelRefreshControlComponent$onViewCreated$3(this.this$0, continuation);
        liveChannelRefreshControlComponent$onViewCreated$3.Z$0 = z;
        return liveChannelRefreshControlComponent$onViewCreated$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.Z$0) {
                this.this$0.LJIJ();
                C932530aGW.LJ(this.this$0.c, "restart PartialRefreshTask due to refresh trigged");
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
