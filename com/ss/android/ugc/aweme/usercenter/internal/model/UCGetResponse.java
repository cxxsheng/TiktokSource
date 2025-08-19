package com.ss.android.ugc.aweme.usercenter.internal.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.UCBaseSyncResp;
import com.ss.android.ugc.aweme.usercenter.model.BasicUserIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.CloseFriendIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.ColorRingIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.FamiliarIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.FriendIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.table.follow.FollowIdlModel;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes54.dex */
public final class UCGetResponse extends UCBaseSyncResp implements Serializable {

    @SerializedName("user_rows")
    public final List<BasicUserIdlModel> basicUsers;

    @SerializedName("close_friend_rows")
    public final List<CloseFriendIdlModel> closeFriends;

    @SerializedName("color_ring")
    public final List<ColorRingIdlModel> colorRings;

    @SerializedName("familiar_rows")
    public final List<FamiliarIdlModel> familiars;

    @SerializedName("follow_rows")
    public final List<FollowIdlModel> follows;

    @SerializedName("friend_rows")
    public final List<FriendIdlModel> friends;

    @SerializedName("table_meta")
    public final String tableMeta;

    public final List<BasicUserIdlModel> getBasicUsers() {
        return this.basicUsers;
    }

    public final List<CloseFriendIdlModel> getCloseFriends() {
        return this.closeFriends;
    }

    public final List<ColorRingIdlModel> getColorRings() {
        return this.colorRings;
    }

    public final List<FamiliarIdlModel> getFamiliars() {
        return this.familiars;
    }

    public final List<FollowIdlModel> getFollows() {
        return this.follows;
    }

    public final List<FriendIdlModel> getFriends() {
        return this.friends;
    }

    public final String getTableMeta() {
        return this.tableMeta;
    }
}
