package com.bytedance.android.livesdk.rank.model;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.api.ranklist.RanklistRoomResponse.ResponseData")
/* loaded from: classes51.dex */
public class CurrentRankListResponse {

    @SerializedName("currency")
    public String currency;

    @SerializedName("has_more")
    public boolean hasMore;
    public boolean isFake;

    @SerializedName("music_wave")
    public String musicWave;

    @SerializedName("ranks")
    public List<CurrentRankItem> ranks;

    @SerializedName("rules_url")
    public String rulesUrl;

    @SerializedName("seats")
    public List<CurrentRankItem> seats;

    @SerializedName("total")
    public long total;

    @SerializedName("user_count_desc")
    public String userCountStr;

    public String getUserCountStr() {
        return this.userCountStr;
    }
}
