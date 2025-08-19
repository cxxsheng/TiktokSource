package com.ss.android.ugc.gamora.editor.sticker.panel.utils;

import X.InterfaceC1379550ltW;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.IMStickerListResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS1S0210100_9;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.sticker.panel.utils.EditStickerPanelMobHelperKt$mobEmojiDataInAll$$inlined$mobOpti$1", f = "EditStickerPanelMobHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class EditStickerPanelMobHelperKt$mobEmojiDataInAll$$inlined$mobOpti$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC1379550ltW $datas$inlined;
    public final /* synthetic */ IMStickerListResponse $imStickerList$inlined;
    public final /* synthetic */ boolean $isSuccess$inlined;
    public final /* synthetic */ long $loadTime$inlined;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditStickerPanelMobHelperKt$mobEmojiDataInAll$$inlined$mobOpti$1(Continuation continuation, InterfaceC1379550ltW interfaceC1379550ltW, boolean z, long j, IMStickerListResponse iMStickerListResponse) {
        super(2, continuation);
        this.$datas$inlined = interfaceC1379550ltW;
        this.$isSuccess$inlined = z;
        this.$loadTime$inlined = j;
        this.$imStickerList$inlined = iMStickerListResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditStickerPanelMobHelperKt$mobEmojiDataInAll$$inlined$mobOpti$1(continuation, this.$datas$inlined, this.$isSuccess$inlined, this.$loadTime$inlined, this.$imStickerList$inlined);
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
            CreativeMonitorExperiment.LJII("emoji_tab_data_statistical", new ALambdaS1S0210100_9(this.$datas$inlined, this.$isSuccess$inlined, this.$loadTime$inlined, this.$imStickerList$inlined, 2));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
