package com.ss.android.ugc.aweme.miniluna.idl.base;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes12.dex */
public final class NetResourceCnt {

    @SerializedName("ugc_video_cnt")
    public Integer ugcVideoCnt = 0;

    @SerializedName("track_cnt")
    public Integer trackCnt = 0;

    @SerializedName("mv_cnt")
    public Integer mvCnt = 0;

    public final Integer getMvCnt() {
        return this.mvCnt;
    }

    public final Integer getTrackCnt() {
        return this.trackCnt;
    }

    public final Integer getUgcVideoCnt() {
        return this.ugcVideoCnt;
    }

    public final void setMvCnt(Integer num) {
        this.mvCnt = num;
    }

    public final void setTrackCnt(Integer num) {
        this.trackCnt = num;
    }

    public final void setUgcVideoCnt(Integer num) {
        this.ugcVideoCnt = num;
    }
}
