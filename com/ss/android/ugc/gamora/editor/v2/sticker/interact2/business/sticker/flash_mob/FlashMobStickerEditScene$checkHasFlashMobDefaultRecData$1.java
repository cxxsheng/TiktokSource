package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob;

import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobDefaultRecListApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final /* synthetic */ class FlashMobStickerEditScene$checkHasFlashMobDefaultRecData$1 extends FunctionReferenceImpl implements Function1<FlashMobDefaultRecListApi.FlashMobRecList, Unit> {
    public FlashMobStickerEditScene$checkHasFlashMobDefaultRecData$1(Object obj) {
        super(1, obj, FlashMobStickerEditScene.class, "setFlashMobDefaultRecData", "setFlashMobDefaultRecData(Lcom/ss/android/ugc/gamora/editor/v2/sticker/interact2/business/sticker/flash_mob/FlashMobDefaultRecListApi$FlashMobRecList;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(FlashMobDefaultRecListApi.FlashMobRecList flashMobRecList) {
        invoke2(flashMobRecList);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(FlashMobDefaultRecListApi.FlashMobRecList p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((FlashMobStickerEditScene) this.receiver).LLLJIL(p0);
    }
}
