package com.ss.android.ugc.aweme.usercenter.internal.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.usercenter.model.BasicUserIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.CloseFriendIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.ColorRingIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.FamiliarIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.FriendIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.table.follow.FollowIdlModel;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class UCRowStruct implements Serializable {

    @SerializedName("user")
    public BasicUserIdlModel basicUser;

    @SerializedName("close_friend")
    public CloseFriendIdlModel closeFriend;

    @SerializedName("color_ring")
    public ColorRingIdlModel colorRing;

    @SerializedName("familiar")
    public FamiliarIdlModel familiar;

    @SerializedName("follow")
    public FollowIdlModel follow;

    @SerializedName("friend")
    public FriendIdlModel friend;

    @SerializedName("modify_time")
    public long modifyTime;

    @SerializedName("op_type")
    public int operationType;

    public final BasicUserIdlModel getBasicUser() {
        return this.basicUser;
    }

    public final CloseFriendIdlModel getCloseFriend() {
        return this.closeFriend;
    }

    public final ColorRingIdlModel getColorRing() {
        return this.colorRing;
    }

    public final FamiliarIdlModel getFamiliar() {
        return this.familiar;
    }

    public final FollowIdlModel getFollow() {
        return this.follow;
    }

    public final FriendIdlModel getFriend() {
        return this.friend;
    }

    public final long getModifyTime() {
        return this.modifyTime;
    }

    public final int getOperationType() {
        return this.operationType;
    }

    public final void setBasicUser(BasicUserIdlModel basicUserIdlModel) {
        this.basicUser = basicUserIdlModel;
    }

    public final void setCloseFriend(CloseFriendIdlModel closeFriendIdlModel) {
        this.closeFriend = closeFriendIdlModel;
    }

    public final void setColorRing(ColorRingIdlModel colorRingIdlModel) {
        this.colorRing = colorRingIdlModel;
    }

    public final void setFamiliar(FamiliarIdlModel familiarIdlModel) {
        this.familiar = familiarIdlModel;
    }

    public final void setFollow(FollowIdlModel followIdlModel) {
        this.follow = followIdlModel;
    }

    public final void setFriend(FriendIdlModel friendIdlModel) {
        this.friend = friendIdlModel;
    }

    public final void setModifyTime(long j) {
        this.modifyTime = j;
    }

    public final void setOperationType(int i) {
        this.operationType = i;
    }
}
