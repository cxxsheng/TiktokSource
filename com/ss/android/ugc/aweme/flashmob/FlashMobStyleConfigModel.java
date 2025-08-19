package com.ss.android.ugc.aweme.flashmob;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes22.dex */
public final class FlashMobStyleConfigModel {

    @SerializedName("flash_mob_sticker_config")
    public final FlashMobStickerConfig flashMobStickerConfig = new FlashMobStickerConfig();

    @SerializedName("flash_title_config")
    public final FlashTitleConfig flashTitleConfig = new FlashTitleConfig();

    @SerializedName("flash_avatars_config")
    public final FlashAvatarsConfig flashAvatarsConfig = new FlashAvatarsConfig();

    @SerializedName("flash_join_btn_config")
    public final FlashJoinBtnConfig flashJoinBtnConfig = new FlashJoinBtnConfig();

    public final FlashAvatarsConfig getFlashAvatarsConfig() {
        return this.flashAvatarsConfig;
    }

    public final FlashJoinBtnConfig getFlashJoinBtnConfig() {
        return this.flashJoinBtnConfig;
    }

    public final FlashMobStickerConfig getFlashMobStickerConfig() {
        return this.flashMobStickerConfig;
    }

    public final FlashTitleConfig getFlashTitleConfig() {
        return this.flashTitleConfig;
    }
}
