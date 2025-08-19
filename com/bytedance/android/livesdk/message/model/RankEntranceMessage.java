package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.rank.RankEntranceInfo;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.RankListHourEnterMessage")
/* loaded from: classes51.dex */
public class RankEntranceMessage extends BaseLiveMessage {

    @SerializedName("hour_enter_info")
    public RankEntranceInfo rankEntranceInfo;

    public RankEntranceInfo getRankEntranceInfo() {
        return this.rankEntranceInfo;
    }

    public RankEntranceMessage() {
        setType(MessageType.RANK_ENTRANCE);
    }

    public void setRankEntranceInfo(RankEntranceInfo rankEntranceInfo) {
        this.rankEntranceInfo = rankEntranceInfo;
    }
}
