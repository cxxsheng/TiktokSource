package com.ss.android.ugc.aweme.services.external.ui;

import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import java.io.Serializable;

/* loaded from: classes22.dex */
public final class StickerVideoConfig implements Serializable {
    public FlashMobExtraData flashMobExtraData;
    public InteractStickerStruct flashMobStickerStruct;
    public Long liveStickerTime;
    public InteractStickerStruct musicStickerStruct;

    public final FlashMobExtraData getFlashMobExtraData() {
        return this.flashMobExtraData;
    }

    public final InteractStickerStruct getFlashMobStickerStruct() {
        return this.flashMobStickerStruct;
    }

    public final Long getLiveStickerTime() {
        return this.liveStickerTime;
    }

    public final InteractStickerStruct getMusicStickerStruct() {
        return this.musicStickerStruct;
    }

    public final void setFlashMobExtraData(FlashMobExtraData flashMobExtraData) {
        this.flashMobExtraData = flashMobExtraData;
    }

    public final void setFlashMobStickerStruct(InteractStickerStruct interactStickerStruct) {
        this.flashMobStickerStruct = interactStickerStruct;
    }

    public final void setLiveStickerTime(Long l) {
        this.liveStickerTime = l;
    }

    public final void setMusicStickerStruct(InteractStickerStruct interactStickerStruct) {
        this.musicStickerStruct = interactStickerStruct;
    }
}
