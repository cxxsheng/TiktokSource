package com.bytedance.android.livesdkapi.depend.message;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.im.RoomUserSeqMessage")
/* loaded from: classes51.dex */
public class RoomUserSeqMessage extends BaseLiveMessage {

    @SerializedName("total_pv_for_anchor")
    public String exactTotalUserStr;

    @SerializedName("online_user_for_anchor")
    public String exactUserCountStr;

    @SerializedName("ranks")
    public List<Contributor> mContributors;

    @SerializedName("popularity")
    public long mPopularity;

    @SerializedName("total")
    public long mTotal;

    @SerializedName("pop_str")
    public String popStr;

    @SerializedName("seats")
    public List<Contributor> seats;

    @SerializedName("up_right_stats_str_complete")
    public String topRightStrComplete;

    @SerializedName("total_user")
    public long totalUser;

    @SerializedName("total_user_str")
    public String totalUserStr;

    @SerializedName("total_str")
    public String userCountStr;

    public String getTotalUserStr() {
        return this.totalUserStr;
    }

    public String getUserCountStr() {
        return this.userCountStr;
    }

    public RoomUserSeqMessage() {
        setType(MessageType.USER_SEQ);
    }
}
