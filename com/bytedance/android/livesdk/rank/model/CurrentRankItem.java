package com.bytedance.android.livesdk.rank.model;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;

@ProtoMessage("webcast.api.ranklist.RanklistRoomResponse.Rank")
/* loaded from: classes51.dex */
public class CurrentRankItem {

    @SerializedName("gap_description")
    public String LIZ;

    @SerializedName("delta")
    public long LIZIZ;

    @SerializedName("score_description")
    public String LIZJ;

    @SerializedName("exactly_score")
    public String exactlyScore;

    @SerializedName("score")
    public long fanTicketCount;

    @SerializedName("is_hidden")
    public boolean isHidden;

    @SerializedName("rank")
    public int rank;

    @SerializedName("user")
    public User user;

    public CurrentRankItem() {
        new HashMap();
        this.isHidden = false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CurrentRankItem{user=");
        sb.append(this.user);
        sb.append(", fanTicketCount=");
        sb.append(this.fanTicketCount);
        sb.append(", rank=");
        sb.append(this.rank);
        sb.append(", description='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", delta=");
        sb.append(this.LIZIZ);
        sb.append(", isHidden=");
        sb.append(this.isHidden);
        sb.append(", isTopFans=");
        sb.append(false);
        sb.append(", isAnchorTop=");
        sb.append(false);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setRank(int i) {
        this.rank = i;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
