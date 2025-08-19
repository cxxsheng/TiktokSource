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
import kotlin.jvm.internal.ALambdaS0S6121000_29;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.sticker.panel.utils.EditStickerPanelMobHelperKt$mobStickerClick$$inlined$mobOpti$1", f = "EditStickerPanelMobHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class EditStickerPanelMobHelperKt$mobStickerClick$$inlined$mobOpti$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC1379550ltW $datas$inlined;
    public final /* synthetic */ String $effectId$inlined;
    public final /* synthetic */ boolean $isIM$inlined;
    public final /* synthetic */ boolean $isInSearchMode$inlined;
    public final /* synthetic */ int $position$inlined;
    public final /* synthetic */ String $selectFrom$inlined;
    public final /* synthetic */ String $subTabName$inlined;
    public final /* synthetic */ String $tabId$inlined;
    public final /* synthetic */ String $tabName$inlined;
    public final /* synthetic */ String $type$inlined;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditStickerPanelMobHelperKt$mobStickerClick$$inlined$mobOpti$1(Continuation continuation, InterfaceC1379550ltW interfaceC1379550ltW, String str, String str2, String str3, String str4, boolean z, int i, String str5, String str6, boolean z2) {
        super(2, continuation);
        this.$datas$inlined = interfaceC1379550ltW;
        this.$tabName$inlined = str;
        this.$type$inlined = str2;
        this.$selectFrom$inlined = str3;
        this.$effectId$inlined = str4;
        this.$isInSearchMode$inlined = z;
        this.$position$inlined = i;
        this.$subTabName$inlined = str5;
        this.$tabId$inlined = str6;
        this.$isIM$inlined = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditStickerPanelMobHelperKt$mobStickerClick$$inlined$mobOpti$1(continuation, this.$datas$inlined, this.$tabName$inlined, this.$type$inlined, this.$selectFrom$inlined, this.$effectId$inlined, this.$isInSearchMode$inlined, this.$position$inlined, this.$subTabName$inlined, this.$tabId$inlined, this.$isIM$inlined);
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
            CreativeMonitorExperiment.LJFF("prop_click", C0TFJ.LIZ(this.$datas$inlined), new ALambdaS0S6121000_29(this.$datas$inlined, this.$tabName$inlined, this.$type$inlined, this.$selectFrom$inlined, this.$effectId$inlined, this.$isInSearchMode$inlined, this.$position$inlined, this.$subTabName$inlined, this.$tabId$inlined, this.$isIM$inlined, 1));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
