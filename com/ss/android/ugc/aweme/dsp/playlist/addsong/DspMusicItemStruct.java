package com.ss.android.ugc.aweme.dsp.playlist.addsong;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DspMusicItemStruct implements Serializable {

    @SerializedName("media_type")
    public NetMediaType mediaType = NetMediaType.UGC_CLIP;

    @SerializedName("music_id")
    public String musicId;

    @SerializedName("original_id")
    public String originalId;

    @SerializedName("play_event_params")
    public DspMusicItemPlayParams playEventParams;

    @SerializedName("song_id")
    public String songId;

    @SerializedName("item_id")
    public String videoId;

    public final NetMediaType getMediaType() {
        return this.mediaType;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final String getOriginalId() {
        return this.originalId;
    }

    public final DspMusicItemPlayParams getPlayEventParams() {
        return this.playEventParams;
    }

    public final String getSongId() {
        return this.songId;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public String toString() {
        String json = GsonProtectorUtils.toJson(new Gson(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public final void setMusicId(String str) {
        this.musicId = str;
    }

    public final void setOriginalId(String str) {
        this.originalId = str;
    }

    public final void setPlayEventParams(DspMusicItemPlayParams dspMusicItemPlayParams) {
        this.playEventParams = dspMusicItemPlayParams;
    }

    public final void setSongId(String str) {
        this.songId = str;
    }

    public final void setVideoId(String str) {
        this.videoId = str;
    }

    public final void setMediaType(NetMediaType netMediaType) {
        Intrinsics.checkNotNullParameter(netMediaType, "<set-?>");
        this.mediaType = netMediaType;
    }
}
