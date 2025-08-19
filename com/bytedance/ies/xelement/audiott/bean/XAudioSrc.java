package com.bytedance.ies.xelement.audiott.bean;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes48.dex */
public final class XAudioSrc {

    @SerializedName("play_model")
    public final PlayModel playModel;

    @SerializedName("play_url")
    public final String playUrl;

    @SerializedName("id")
    public final String songId;

    public final PlayModel getPlayModel() {
        return this.playModel;
    }

    public final String getPlayUrl() {
        return this.playUrl;
    }

    public final String getSongId() {
        return this.songId;
    }

    public XAudioSrc() {
        this("", "", null);
    }

    public XAudioSrc(String str, String str2, PlayModel playModel) {
        this.songId = str;
        this.playUrl = str2;
        this.playModel = playModel;
    }
}
