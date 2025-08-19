package com.ss.android.ugc.aweme.miniluna.idl.media;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.miniluna.idl.base.StatusInfo;

/* loaded from: classes42.dex */
public final class GetVideoResponse extends BaseResponse {

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public NetVideo a;

    @SerializedName("video_player")
    public NetPlayerInfo b;

    @SerializedName("risk_result")
    public Integer c;

    @SerializedName("expire_at")
    public Long d;

    @SerializedName("status_info")
    public final StatusInfo e;

    public final Long LJJLIIIJLJLI() {
        return this.d;
    }

    public final Integer LJJLIIIJLLLLLLLZ() {
        return this.c;
    }

    public final NetVideo LJJLIIJ() {
        return this.a;
    }

    public final NetPlayerInfo LJJLJ() {
        return this.b;
    }

    public final StatusInfo getStatusInfo() {
        return this.e;
    }
}
