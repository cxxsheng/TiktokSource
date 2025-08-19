package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob;

import X.C742400SxX;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public final /* synthetic */ class FlashMobStickerEditScene$gatherSameTitle$1 extends FunctionReferenceImpl implements Function1<InteractStickerStruct, Unit> {
    public FlashMobStickerEditScene$gatherSameTitle$1(Object obj) {
        super(1, obj, C742400SxX.class, "onSuccess", "onSuccess(Lcom/ss/android/ugc/aweme/sticker/data/InteractStickerStruct;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InteractStickerStruct interactStickerStruct) {
        invoke2(interactStickerStruct);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InteractStickerStruct interactStickerStruct) {
        ((C742400SxX) this.receiver).LIZIZ(interactStickerStruct);
    }
}
