package com.ss.android.ugc.aweme.tools.ktv.edit.sticker;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes10.dex */
public final class KtvEffectExtra {

    @SerializedName("LinkLyricsStyle")
    public final String lyricStyle = "";

    @SerializedName("KaraokeTitleId")
    public final String titleId = "";

    @SerializedName("KaraokeFontId")
    public final String fontId = "";

    @SerializedName("LyricsStyleDefaultColor")
    public final String color = "";

    public final String getColor() {
        return this.color;
    }

    public final String getFontId() {
        return this.fontId;
    }

    public final String getLyricStyle() {
        return this.lyricStyle;
    }

    public final String getTitleId() {
        return this.titleId;
    }
}
