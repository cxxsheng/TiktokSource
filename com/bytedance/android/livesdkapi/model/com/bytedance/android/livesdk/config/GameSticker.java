package com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes48.dex */
public final class GameSticker {

    @SerializedName("game_sticker_type")
    public final int LIZ;

    @SerializedName("game_id")
    public final String LIZIZ = "";

    @SerializedName("game_name")
    public final String LIZJ = "";

    @SerializedName("component_mode")
    public final String LIZLLL = "";

    @SerializedName("size_mode")
    public final String LJ = "";

    @SerializedName("align_mode")
    public final String LJFF = "";

    @SerializedName("log_event")
    public final String LJI = "";

    @SerializedName("enable")
    public final boolean LJII;

    @SerializedName("enable_landscape")
    public final boolean LJIIIIZZ;

    @SerializedName("enable_pad")
    public final boolean LJIIIZ;

    public final String getAlignMode() {
        return this.LJFF;
    }

    public final String getComponentMode() {
        return this.LIZLLL;
    }

    public final boolean getEnable() {
        return this.LJII;
    }

    public final boolean getEnableLandscape() {
        return this.LJIIIIZZ;
    }

    public final boolean getEnablePad() {
        return this.LJIIIZ;
    }

    public final String getGameId() {
        return this.LIZIZ;
    }

    public final String getGameName() {
        return this.LIZJ;
    }

    public final String getLogEvent() {
        return this.LJI;
    }

    public final String getSizeMode() {
        return this.LJ;
    }

    public final int getStickerType() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameSticker(stickerType=");
        sb.append(this.LIZ);
        sb.append(", gameId=");
        sb.append(this.LIZIZ);
        sb.append(", gameName=");
        sb.append(this.LIZJ);
        sb.append(", componentMode=");
        sb.append(this.LIZLLL);
        sb.append(", sizeMode=");
        sb.append(this.LJ);
        sb.append(", alignMode=");
        sb.append(this.LJFF);
        sb.append(", logEvent=");
        sb.append(this.LJI);
        sb.append(", enable=");
        sb.append(this.LJII);
        sb.append(", enableLandscape=");
        sb.append(this.LJIIIIZZ);
        sb.append(", enablePad=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
