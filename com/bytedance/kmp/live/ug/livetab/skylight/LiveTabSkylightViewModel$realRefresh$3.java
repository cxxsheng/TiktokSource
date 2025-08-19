package com.bytedance.kmp.live.ug.livetab.skylight;

import X.C384240EvD;
import X.InterfaceC384220EvB;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightViewModel$realRefresh$3", f = "LiveTabSkylightViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LiveTabSkylightViewModel$realRefresh$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ LiveTabSkylightViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveTabSkylightViewModel$realRefresh$3(LiveTabSkylightViewModel liveTabSkylightViewModel, Continuation<? super LiveTabSkylightViewModel$realRefresh$3> continuation) {
        super(2, continuation);
        this.this$0 = liveTabSkylightViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LiveTabSkylightViewModel$realRefresh$3(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC384220EvB interfaceC384220EvB;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            LiveTabSkylightEnvironment liveTabSkylightEnvironment = this.this$0.LIZIZ.LIZIZ;
            if (liveTabSkylightEnvironment != null && (interfaceC384220EvB = liveTabSkylightEnvironment.LIZLLL) != null) {
                interfaceC384220EvB.LJ(new C384240EvD(true, 29));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
