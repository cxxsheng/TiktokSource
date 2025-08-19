package com.ss.android.ugc.aweme.ml.video.channel.pad.v2;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.pad.v2.PadMLFullScreenComponent$observeRefreshingState$2", f = "PadMLFullScreenComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class PadMLFullScreenComponent$observeRefreshingState$2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ PadMLFullScreenComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadMLFullScreenComponent$observeRefreshingState$2(PadMLFullScreenComponent padMLFullScreenComponent, Continuation<? super PadMLFullScreenComponent$observeRefreshingState$2> continuation) {
        super(2, continuation);
        this.this$0 = padMLFullScreenComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PadMLFullScreenComponent$observeRefreshingState$2 padMLFullScreenComponent$observeRefreshingState$2 = new PadMLFullScreenComponent$observeRefreshingState$2(this.this$0, continuation);
        padMLFullScreenComponent$observeRefreshingState$2.Z$0 = ((Boolean) obj).booleanValue();
        return padMLFullScreenComponent$observeRefreshingState$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.Z$0) {
                PadMLFullScreenComponent padMLFullScreenComponent = this.this$0;
                TransmitHandler transmitHandler = padMLFullScreenComponent.f11345m;
                QmiHandler.removeCallbacks2(transmitHandler, padMLFullScreenComponent.p);
                transmitHandler.postDelayed(padMLFullScreenComponent.p, 5000L);
            } else {
                PadMLFullScreenComponent padMLFullScreenComponent2 = this.this$0;
                QmiHandler.removeCallbacks2(padMLFullScreenComponent2.f11345m, padMLFullScreenComponent2.p);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
