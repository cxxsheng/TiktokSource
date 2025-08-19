package com.ss.android.ugc.gamora.editor.sticker.panel;

import X.C1379310lt8;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.sticker.panel.InfoStickerPanelMobKt$mobDownloadEffect$$inlined$mobOpti$1", f = "InfoStickerPanelMob.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class InfoStickerPanelMobKt$mobDownloadEffect$$inlined$mobOpti$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1379310lt8 $downloadStickerInfo$inlined;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfoStickerPanelMobKt$mobDownloadEffect$$inlined$mobOpti$1(Continuation continuation, C1379310lt8 c1379310lt8) {
        super(2, continuation);
        this.$downloadStickerInfo$inlined = c1379310lt8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfoStickerPanelMobKt$mobDownloadEffect$$inlined$mobOpti$1(continuation, this.$downloadStickerInfo$inlined);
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
            C1379310lt8 c1379310lt8 = this.$downloadStickerInfo$inlined;
            if (c1379310lt8 != null) {
                CreativeMonitorExperiment.LJII("tool_performance_infosticker_apply", new ALambdaS913S0100000_29(c1379310lt8, 1165));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
