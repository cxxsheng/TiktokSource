package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class FlashMobStickerEditScene$updateStickerTitle$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public final /* synthetic */ String $title;
    public final /* synthetic */ FlashMobStickerEditScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashMobStickerEditScene$updateStickerTitle$1(FlashMobStickerEditScene flashMobStickerEditScene, String str) {
        super(0, Intrinsics.Kotlin.class, "innerUpdateStickerTitle", "updateStickerTitle$innerUpdateStickerTitle(Lcom/ss/android/ugc/gamora/editor/v2/sticker/interact2/business/sticker/flash_mob/FlashMobStickerEditScene;Ljava/lang/String;)V", 0);
        this.this$0 = flashMobStickerEditScene;
        this.$title = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        FlashMobStickerEditScene.LLLLJ(this.this$0, this.$title);
    }
}
