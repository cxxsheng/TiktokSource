package com.ss.android.ugc.gamora.editor.sticker.panel.utils;

import X.InterfaceC1379550ltW;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS8S3100000_9;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.sticker.panel.utils.EditStickerPanelMobHelperKt$mobDeleteSticker$$inlined$mobOpti$1", f = "EditStickerPanelMobHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class EditStickerPanelMobHelperKt$mobDeleteSticker$$inlined$mobOpti$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC1379550ltW $datas$inlined;
    public final /* synthetic */ String $stickerId$inlined;
    public final /* synthetic */ String $tabName$inlined;
    public final /* synthetic */ String $type$inlined;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditStickerPanelMobHelperKt$mobDeleteSticker$$inlined$mobOpti$1(Continuation continuation, String str, String str2, InterfaceC1379550ltW interfaceC1379550ltW, String str3) {
        super(2, continuation);
        this.$tabName$inlined = str;
        this.$type$inlined = str2;
        this.$datas$inlined = interfaceC1379550ltW;
        this.$stickerId$inlined = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditStickerPanelMobHelperKt$mobDeleteSticker$$inlined$mobOpti$1(continuation, this.$tabName$inlined, this.$type$inlined, this.$datas$inlined, this.$stickerId$inlined);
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
            CreativeMonitorExperiment.LJII("delete_edit_sticker", new ALambdaS8S3100000_9(this.$tabName$inlined, this.$type$inlined, this.$datas$inlined, this.$stickerId$inlined, 7));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
