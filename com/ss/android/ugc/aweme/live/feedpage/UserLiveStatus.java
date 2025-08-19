package com.ss.android.ugc.aweme.live.feedpage;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes13.dex */
public final class UserLiveStatus {

    @SerializedName("user_id")
    public long LIZ;

    @SerializedName("room_id")
    public long LIZIZ;

    @SerializedName("live_status")
    public int LIZJ;

    @SerializedName("filter_reason")
    public String LIZLLL = "";

    @SerializedName("ad_type")
    public long LJ;

    public final long LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LIZ;
    }

    public final int getLiveStatus() {
        return this.LIZJ;
    }

    public final void LJ() {
        this.LIZLLL = "";
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStatus{userId=");
        sb.append(this.LIZ);
        sb.append(", roomId=");
        sb.append(this.LIZIZ);
        sb.append(", liveStatus=");
        sb.append(this.LIZJ);
        sb.append(", filterReason=");
        sb.append(this.LIZLLL);
        sb.append(", adType=");
        sb.append(this.LJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LJFF(long j) {
        this.LIZ = j;
    }

    public final void setLiveStatus(int i) {
        this.LIZJ = i;
    }

    public final void setRoomId(long j) {
        this.LIZIZ = j;
    }
}
