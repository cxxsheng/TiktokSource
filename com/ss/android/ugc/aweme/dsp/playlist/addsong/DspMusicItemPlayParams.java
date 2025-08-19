package com.ss.android.ugc.aweme.dsp.playlist.addsong;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaPlayParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DspMusicItemPlayParams implements Serializable {

    @SerializedName("lyric_type")
    public final String lyricType;

    @SerializedName("play_params")
    public final MiniLunaPlayParams playParams;

    @SerializedName("request_id")
    public final String requestId;

    @SerializedName("with_translation")
    public final Integer withTranslation;

    public final DspMusicItemPlayParams copy(MiniLunaPlayParams miniLunaPlayParams, String str, Integer num, String str2) {
        return new DspMusicItemPlayParams(miniLunaPlayParams, str, num, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DspMusicItemPlayParams)) {
            return false;
        }
        DspMusicItemPlayParams dspMusicItemPlayParams = (DspMusicItemPlayParams) obj;
        return Intrinsics.areEqual(this.playParams, dspMusicItemPlayParams.playParams) && Intrinsics.areEqual(this.lyricType, dspMusicItemPlayParams.lyricType) && Intrinsics.areEqual(this.withTranslation, dspMusicItemPlayParams.withTranslation) && Intrinsics.areEqual(this.requestId, dspMusicItemPlayParams.requestId);
    }

    public int hashCode() {
        MiniLunaPlayParams miniLunaPlayParams = this.playParams;
        int iHashCode = (miniLunaPlayParams == null ? 0 : miniLunaPlayParams.hashCode()) * 31;
        String str = this.lyricType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.withTranslation;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.requestId;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DspMusicItemPlayParams(playParams=");
        sb.append(this.playParams);
        sb.append(", lyricType=");
        sb.append(this.lyricType);
        sb.append(", withTranslation=");
        sb.append(this.withTranslation);
        sb.append(", requestId=");
        sb.append(this.requestId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLyricType() {
        return this.lyricType;
    }

    public final MiniLunaPlayParams getPlayParams() {
        return this.playParams;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final Integer getWithTranslation() {
        return this.withTranslation;
    }

    public DspMusicItemPlayParams(MiniLunaPlayParams miniLunaPlayParams, String str, Integer num, String str2) {
        this.playParams = miniLunaPlayParams;
        this.lyricType = str;
        this.withTranslation = num;
        this.requestId = str2;
    }
}
