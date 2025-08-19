package com.ss.android.ugc.gamora.editor.sticker.panel.utils;

import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS0S3001000_9;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.sticker.panel.utils.EditStickerPanelMobHelperKt$mobPanelClose$$inlined$mobOpti$1", f = "EditStickerPanelMobHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class EditStickerPanelMobHelperKt$mobPanelClose$$inlined$mobOpti$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $closeMethod$inlined;
    public final /* synthetic */ int $position$inlined;
    public final /* synthetic */ String $shootWay$inlined;
    public final /* synthetic */ String $tabName$inlined;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditStickerPanelMobHelperKt$mobPanelClose$$inlined$mobOpti$1(Continuation continuation, String str, String str2, int i, String str3) {
        super(2, continuation);
        this.$shootWay$inlined = str;
        this.$tabName$inlined = str2;
        this.$position$inlined = i;
        this.$closeMethod$inlined = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditStickerPanelMobHelperKt$mobPanelClose$$inlined$mobOpti$1(continuation, this.$shootWay$inlined, this.$tabName$inlined, this.$position$inlined, this.$closeMethod$inlined);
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
            CreativeMonitorExperiment.LJII("prop_panel_close", new ALambdaS0S3001000_9(this.$shootWay$inlined, this.$tabName$inlined, this.$position$inlined, this.$closeMethod$inlined, 0));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
