package com.bytedance.kmp.live.ug.livetab.skylight;

import X.C384320EvL;
import X.InterfaceC384520Evf;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightUserComponentKt$LiveTabSkylightUserComponent$1$1", f = "LiveTabSkylightUserComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LiveTabSkylightUserComponentKt$LiveTabSkylightUserComponent$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC384520Evf $perf;
    public final /* synthetic */ C384320EvL $uiState;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveTabSkylightUserComponentKt$LiveTabSkylightUserComponent$1$1(C384320EvL c384320EvL, InterfaceC384520Evf interfaceC384520Evf, Continuation<? super LiveTabSkylightUserComponentKt$LiveTabSkylightUserComponent$1$1> continuation) {
        super(2, continuation);
        this.$uiState = c384320EvL;
        this.$perf = interfaceC384520Evf;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LiveTabSkylightUserComponentKt$LiveTabSkylightUserComponent$1$1(this.$uiState, this.$perf, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC384520Evf interfaceC384520Evf;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$uiState.LIZIZ && (interfaceC384520Evf = this.$perf) != null) {
                interfaceC384520Evf.LIZ();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
