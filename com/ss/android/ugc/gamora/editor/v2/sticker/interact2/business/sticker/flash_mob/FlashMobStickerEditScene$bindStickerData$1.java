package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob;

import X.C739020Ss5;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final /* synthetic */ class FlashMobStickerEditScene$bindStickerData$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public final /* synthetic */ C739020Ss5 $flashMobSticker;
    public final /* synthetic */ FlashMobStickerEditScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashMobStickerEditScene$bindStickerData$1(C739020Ss5 c739020Ss5, FlashMobStickerEditScene flashMobStickerEditScene) {
        super(0, Intrinsics.Kotlin.class, "innerBindStickerData", "bindStickerData$innerBindStickerData(Lcom/ss/android/ugc/gamora/editor/v2/sticker/interact2/runtime/sticker/flash_mob/FlashMobSticker;Lcom/ss/android/ugc/gamora/editor/v2/sticker/interact2/business/sticker/flash_mob/FlashMobStickerEditScene;)V", 0);
        this.$flashMobSticker = c739020Ss5;
        this.this$0 = flashMobStickerEditScene;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        C739020Ss5 c739020Ss5 = this.$flashMobSticker;
        FlashMobStickerEditScene flashMobStickerEditScene = this.this$0;
        KProperty<Object>[] kPropertyArr = FlashMobStickerEditScene.P;
        flashMobStickerEditScene.LLLIIL().updateTitle(c739020Ss5.M.getBizModel().text);
    }
}
