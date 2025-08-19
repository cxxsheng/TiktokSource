package com.ss.android.ugc.aweme.sticker.flash.gather;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.effectmanager.effect.model.Effect;

/* loaded from: classes45.dex */
public final class FlashMobGatherTitleResponse extends BaseResponse {

    @SerializedName("effect")
    public Effect effect;

    @SerializedName("find_same_text")
    public boolean findSameText;

    @SerializedName("flash_mob_sticker")
    public InteractStickerStruct interactStickerStruct;

    public final Effect getEffect() {
        return this.effect;
    }

    public final boolean getFindSameText() {
        return this.findSameText;
    }

    public final InteractStickerStruct getInteractStickerStruct() {
        return this.interactStickerStruct;
    }

    public final void setEffect(Effect effect) {
        this.effect = effect;
    }

    public final void setFindSameText(boolean z) {
        this.findSameText = z;
    }

    public final void setInteractStickerStruct(InteractStickerStruct interactStickerStruct) {
        this.interactStickerStruct = interactStickerStruct;
    }
}
