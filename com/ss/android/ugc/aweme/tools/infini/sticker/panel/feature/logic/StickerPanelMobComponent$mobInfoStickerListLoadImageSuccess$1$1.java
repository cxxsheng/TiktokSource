package com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic;

import X.C1378960lsZ;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic.StickerPanelMobComponent$mobInfoStickerListLoadImageSuccess$1$1", f = "StickerPanelMobComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class StickerPanelMobComponent$mobInfoStickerListLoadImageSuccess$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1378960lsZ $panelLoadInfo;
    public int label;
    public final /* synthetic */ StickerPanelMobComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerPanelMobComponent$mobInfoStickerListLoadImageSuccess$1$1(StickerPanelMobComponent stickerPanelMobComponent, C1378960lsZ c1378960lsZ, Continuation<? super StickerPanelMobComponent$mobInfoStickerListLoadImageSuccess$1$1> continuation) {
        super(2, continuation);
        this.this$0 = stickerPanelMobComponent;
        this.$panelLoadInfo = c1378960lsZ;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StickerPanelMobComponent$mobInfoStickerListLoadImageSuccess$1$1(this.this$0, this.$panelLoadInfo, continuation);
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
            StickerPanelMobComponent stickerPanelMobComponent = this.this$0;
            C1378960lsZ c1378960lsZ = this.$panelLoadInfo;
            stickerPanelMobComponent.getClass();
            CreativeMonitorExperiment.LJII("sticker_panel_load_duration", new ALambdaS913S0100000_29(c1378960lsZ, 1018));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
