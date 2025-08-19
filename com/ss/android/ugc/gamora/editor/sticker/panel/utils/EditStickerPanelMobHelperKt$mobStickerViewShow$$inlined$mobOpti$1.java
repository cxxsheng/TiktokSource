package com.ss.android.ugc.gamora.editor.sticker.panel.utils;

import X.C0TFJ;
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
import kotlin.jvm.internal.ALambdaS154S1100000_29;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.sticker.panel.utils.EditStickerPanelMobHelperKt$mobStickerViewShow$$inlined$mobOpti$1", f = "EditStickerPanelMobHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class EditStickerPanelMobHelperKt$mobStickerViewShow$$inlined$mobOpti$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC1379550ltW $dataProvider$inlined;
    public final /* synthetic */ String $enterMethod$inlined;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditStickerPanelMobHelperKt$mobStickerViewShow$$inlined$mobOpti$1(Continuation continuation, InterfaceC1379550ltW interfaceC1379550ltW, String str) {
        super(2, continuation);
        this.$dataProvider$inlined = interfaceC1379550ltW;
        this.$enterMethod$inlined = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditStickerPanelMobHelperKt$mobStickerViewShow$$inlined$mobOpti$1(continuation, this.$dataProvider$inlined, this.$enterMethod$inlined);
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
            CreativeMonitorExperiment.LJFF(this.$dataProvider$inlined.rf(), C0TFJ.LIZ(this.$dataProvider$inlined), new ALambdaS154S1100000_29(this.$dataProvider$inlined, this.$enterMethod$inlined, 23));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
