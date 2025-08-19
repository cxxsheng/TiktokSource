package com.bytedance.android.livesdk.livecommerce.playback.main;

import X.C0E5M;
import X.C0OFF;
import X.C0OFM;
import X.C620530OFk;
import X.InterfaceC338530D8u;
import com.bytedance.android.ec.model.playback.ExplainReplayResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel$initNormalData$1$1$response$1", f = "ExplainPlaybackViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class ExplainPlaybackViewModel$initNormalData$1$1$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ExplainReplayResponse>, Object> {
    public final /* synthetic */ C620530OFk $tempExplainPlaybackOriginData;
    public int label;
    public final /* synthetic */ ExplainPlaybackViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExplainPlaybackViewModel$initNormalData$1$1$response$1(ExplainPlaybackViewModel explainPlaybackViewModel, C620530OFk c620530OFk, Continuation<? super ExplainPlaybackViewModel$initNormalData$1$1$response$1> continuation) {
        super(2, continuation);
        this.this$0 = explainPlaybackViewModel;
        this.$tempExplainPlaybackOriginData = c620530OFk;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExplainPlaybackViewModel$initNormalData$1$1$response$1(this.this$0, this.$tempExplainPlaybackOriginData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ExplainReplayResponse> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C0E5M c0e5m = C0E5M.LIZ;
            InterfaceC338530D8u interfaceC338530D8u = c0e5m.get(C0OFF.LIZ);
            if (interfaceC338530D8u != null) {
                interfaceC338530D8u.LIZ("request_start");
            }
            String str = C0OFM.k;
            InterfaceC338530D8u interfaceC338530D8u2 = c0e5m.get(C0OFM.k);
            if (interfaceC338530D8u2 != null) {
                interfaceC338530D8u2.LIZ("request_start");
            }
            return this.this$0.d.LIZ(this.$tempExplainPlaybackOriginData.LIZ);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
