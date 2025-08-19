package com.bytedance.android.livesdk.rank.model;

import O.O;
import X.InterfaceC310190Bz4;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoDecode;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.api.ranklist.RanklistHourResponse.Rank")
/* loaded from: classes51.dex */
public class RankItem implements InterfaceC310190Bz4<RankItem> {

    @SerializedName("score")
    public long LIZ;

    @SerializedName("gap_description")
    public String LIZIZ;

    @SerializedName("delta")
    public long LIZJ;

    @SerializedName("rich_description")
    public String LIZLLL;

    @SerializedName("city_code")
    public String LJ;

    @SerializedName("gap_rich_description")
    public String LJFF;

    @SerializedName("shop_tags")
    public List<String> LJI;

    @SerializedName("fixed_footer_description")
    public String LJII;

    @SerializedName("fansclub_name")
    @IgnoreProtoDecode
    public String LJIIIIZZ;

    @SerializedName("contributor_text")
    @IgnoreProtoDecode
    public String LJIIIZ;

    @SerializedName("button_text")
    @IgnoreProtoDecode
    public String LJIIJ;

    @SerializedName("rank")
    public int rank;

    @SerializedName("user")
    public User user;

    public User getUser() {
        return this.user;
    }

    public final int hashCode() {
        long liveRoomId;
        long j = ((int) this.LIZ) * 37;
        User user = this.user;
        if (user == null) {
            liveRoomId = 0;
        } else {
            liveRoomId = user.getLiveRoomId();
        }
        int iHashCode = (((((int) (j + liveRoomId)) * 37) + this.user.hashCode()) * 37) + this.rank;
        String str = this.LIZIZ;
        if (str != null) {
            return (iHashCode * 37) + str.hashCode();
        }
        return iHashCode;
    }

    public final String toString() {
        String nickName;
        String idString;
        Long lValueOf = Long.valueOf(this.LIZ);
        Integer numValueOf = Integer.valueOf(this.rank);
        User user = this.user;
        String string = "null";
        if (user == null) {
            nickName = "null";
        } else {
            nickName = user.getNickName();
        }
        User user2 = this.user;
        if (user2 == null) {
            idString = "null";
        } else {
            idString = user2.getIdString();
        }
        String str = this.LJII;
        User user3 = this.user;
        if (user3 != null && user3.getAvatarThumb() != null) {
            string = this.user.getAvatarThumb().toString();
        }
        return O.C("fanTicketCount=", lValueOf, "&rank=", numValueOf, "&name=", nickName, "&id=", idString, "&footerDescription=", str, "&icon_url=", string);
    }

    public void setDelta(long j) {
        this.LIZJ = j;
    }

    public void setDescription(String str) {
        this.LIZIZ = str;
    }

    public void setFanTicketCount(long j) {
        this.LIZ = j;
    }

    public void setRank(int i) {
        this.rank = i;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @Override // X.InterfaceC310190Bz4
    public final boolean LIZ(RankItem rankItem) {
        return equals(rankItem);
    }

    @Override // X.InterfaceC310190Bz4
    public final boolean LIZIZ(RankItem rankItem) {
        return this.user.getUserId().equals(rankItem.getUser().getUserId());
    }

    public final boolean equals(Object obj) {
        long liveRoomId;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RankItem)) {
            return false;
        }
        RankItem rankItem = (RankItem) obj;
        User user = this.user;
        long liveRoomId2 = 0;
        if (user == null) {
            liveRoomId = 0;
        } else {
            liveRoomId = user.getLiveRoomId();
        }
        if (this.LIZ == rankItem.LIZ) {
            User user2 = rankItem.user;
            if (user2 != null) {
                liveRoomId2 = user2.getLiveRoomId();
            }
            if (liveRoomId == liveRoomId2 && this.rank == rankItem.rank) {
                User user3 = this.user;
                User user4 = rankItem.user;
                if (user3 == user4 || (user3 != null && user3.equals(user4))) {
                    String str = this.LIZIZ;
                    String str2 = rankItem.LIZIZ;
                    if (str == str2 || (str != null && str.equals(str2))) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
