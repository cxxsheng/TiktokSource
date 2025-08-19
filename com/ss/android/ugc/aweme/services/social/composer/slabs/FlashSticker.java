package com.ss.android.ugc.aweme.services.social.composer.slabs;

import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.creative.FlashMobExtraData;

/* loaded from: classes5.dex */
public final class FlashSticker extends InteractSticker {
    public FlashMobExtraData flashMobExtraData;
    public InteractStickerStruct interactStickerStruct;

    public final FlashMobExtraData getFlashMobExtraData() {
        return this.flashMobExtraData;
    }

    public final InteractStickerStruct getInteractStickerStruct() {
        return this.interactStickerStruct;
    }

    public final void setFlashMobExtraData(FlashMobExtraData flashMobExtraData) {
        this.flashMobExtraData = flashMobExtraData;
    }

    public final void setInteractStickerStruct(InteractStickerStruct interactStickerStruct) {
        this.interactStickerStruct = interactStickerStruct;
    }
}
