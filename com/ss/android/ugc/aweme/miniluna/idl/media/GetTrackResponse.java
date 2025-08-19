package com.ss.android.ugc.aweme.miniluna.idl.media;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.miniluna.idl.base.StatusInfo;

/* loaded from: classes42.dex */
public final class GetTrackResponse extends BaseResponse {

    @SerializedName("lyric")
    public NetTrackLyric a;

    @SerializedName("track")
    public NetTrack b;

    @SerializedName("track_player")
    public NetPlayerInfo c;

    @SerializedName("risk_result")
    public Integer d;

    @SerializedName("expire_at")
    public Long e;

    @SerializedName("status_info")
    public final StatusInfo f;

    public final Long LJJLIIIJLJLI() {
        return this.e;
    }

    public final NetTrackLyric LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public final Integer LJJLIIJ() {
        return this.d;
    }

    public final NetTrack LJJLJ() {
        return this.b;
    }

    public final NetPlayerInfo LJJLJLI() {
        return this.c;
    }

    public final StatusInfo getStatusInfo() {
        return this.f;
    }
}
