package com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic;

import X.C1378960lsZ;
import X.C1379300lt7;
import com.ss.ugc.effectplatform.model.net.InfoStickerListResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic.StickerPanelMobComponent$onLoadPanelFail$1", f = "StickerPanelMobComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class StickerPanelMobComponent$onLoadPanelFail$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InfoStickerListResponse $failedResult;
    public final /* synthetic */ C1378960lsZ $panelLoadInfo;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerPanelMobComponent$onLoadPanelFail$1(C1378960lsZ c1378960lsZ, InfoStickerListResponse infoStickerListResponse, Continuation<? super StickerPanelMobComponent$onLoadPanelFail$1> continuation) {
        super(2, continuation);
        this.$panelLoadInfo = c1378960lsZ;
        this.$failedResult = infoStickerListResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StickerPanelMobComponent$onLoadPanelFail$1(this.$panelLoadInfo, this.$failedResult, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String message;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1378960lsZ c1378960lsZ = this.$panelLoadInfo;
            InfoStickerListResponse infoStickerListResponse = this.$failedResult;
            int status_code = 0;
            c1378960lsZ.LIZLLL = false;
            if (infoStickerListResponse != null) {
                status_code = infoStickerListResponse.getStatus_code();
            }
            c1378960lsZ.LJ = status_code;
            if (infoStickerListResponse == null || (message = infoStickerListResponse.getMessage()) == null) {
                message = "";
            }
            c1378960lsZ.LJFF = message;
            C1379300lt7.LIZJ(c1378960lsZ);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
