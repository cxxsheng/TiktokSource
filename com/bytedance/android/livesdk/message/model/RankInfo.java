package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.SunDailyRankMessage.RankInfo")
/* loaded from: classes51.dex */
public class RankInfo {

    @SerializedName("rank")
    public int rank;

    @SerializedName("rank_type")
    public int rankType;

    public int getRank() {
        return this.rank;
    }

    public int getRankType() {
        return this.rankType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RankInfo{rankType=");
        sb.append(this.rankType);
        sb.append(", rank=");
        sb.append(this.rank);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
