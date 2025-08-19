package com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes48.dex */
public final class GameStickerSetting {

    @SerializedName("enable")
    public boolean LIZ = true;

    @SerializedName("enable_pad")
    public final boolean LIZIZ = true;

    @SerializedName("enable_fold")
    public final boolean LIZJ;

    @SerializedName("message_threshold")
    public final int LIZLLL;

    @SerializedName("enable_pk")
    public final boolean LJ;

    @SerializedName("debug_log")
    public final boolean LJFF;

    @SerializedName("stickers")
    public final List<GameSticker> LJI;

    public final boolean getDebugLog() {
        return this.LJFF;
    }

    public final boolean getEnable() {
        return this.LIZ;
    }

    public final boolean getEnableFold() {
        return this.LIZJ;
    }

    public final boolean getEnablePad() {
        return this.LIZIZ;
    }

    public final boolean getEnablePk() {
        return this.LJ;
    }

    public final int getMessageThreshold() {
        return this.LIZLLL;
    }

    public final List<GameSticker> getStickers() {
        return this.LJI;
    }
}
