package com.bytedance.kmp.live.ug.livetab.skylight;

import X.C384320EvL;
import X.InterfaceC384440EvX;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightViewModel$preloadTabs$2", f = "LiveTabSkylightViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LiveTabSkylightViewModel$preloadTabs$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ LiveTabSkylightViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveTabSkylightViewModel$preloadTabs$2(LiveTabSkylightViewModel liveTabSkylightViewModel, Continuation<? super LiveTabSkylightViewModel$preloadTabs$2> continuation) {
        super(2, continuation);
        this.this$0 = liveTabSkylightViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LiveTabSkylightViewModel$preloadTabs$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        int i2;
        InterfaceC384440EvX interfaceC384440EvX;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C384320EvL value = this.this$0.LIZ.getValue();
            int i3 = 0;
            if (!value.LIZIZ) {
                i = 0;
            } else {
                i = value.LJIIIIZZ + value.LJIIIZ + value.LJIIJ;
            }
            if (!value.LIZLLL) {
                i2 = 0;
            } else {
                i2 = value.LJIILJJIL + value.LJIILL + value.LJIILLIIL;
            }
            int i4 = i + i2;
            if (value.LJFF) {
                i3 = value.LJIJJ;
            }
            if (i4 + i3 == 0) {
                C384320EvL c384320EvL = new C384320EvL(value.LJI, 126);
                c384320EvL.LJFF = true;
                this.this$0.LIZ.setValue(c384320EvL);
                LiveTabSkylightEnvironment liveTabSkylightEnvironment = this.this$0.LIZIZ.LIZIZ;
                if (liveTabSkylightEnvironment != null && (interfaceC384440EvX = liveTabSkylightEnvironment.LIZJ) != null) {
                    interfaceC384440EvX.LJ(51);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
