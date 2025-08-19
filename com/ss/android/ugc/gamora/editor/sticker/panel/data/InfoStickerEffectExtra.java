package com.ss.android.ugc.gamora.editor.sticker.panel.data;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes24.dex */
public final class InfoStickerEffectExtra {

    @SerializedName("function_sticker_icon")
    public String functionalIconUrl;

    @SerializedName("function_sticker_name")
    public String functionalName;

    @SerializedName("is_function_sticker")
    public boolean isFunctionalSticker;

    @SerializedName("sticker_type")
    public int stickerType;

    public final String getFunctionalIconUrl() {
        return this.functionalIconUrl;
    }

    public final String getFunctionalName() {
        return this.functionalName;
    }

    public final int getStickerType() {
        return this.stickerType;
    }

    public final boolean isFunctionalSticker() {
        return this.isFunctionalSticker;
    }

    public final void setFunctionalIconUrl(String str) {
        this.functionalIconUrl = str;
    }

    public final void setFunctionalName(String str) {
        this.functionalName = str;
    }

    public final void setFunctionalSticker(boolean z) {
        this.isFunctionalSticker = z;
    }

    public final void setStickerType(int i) {
        this.stickerType = i;
    }
}
