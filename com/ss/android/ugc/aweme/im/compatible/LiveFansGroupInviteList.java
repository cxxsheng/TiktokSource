package com.ss.android.ugc.aweme.im.compatible;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes31.dex */
public final class LiveFansGroupInviteList implements Serializable {

    @SerializedName("invite_group_users")
    public ArrayList<String> followedUidList;

    @SerializedName("send_invitation_card_users")
    public ArrayList<String> followingUidList;

    public final ArrayList<String> getFollowedUidList() {
        return this.followedUidList;
    }

    public final ArrayList<String> getFollowingUidList() {
        return this.followingUidList;
    }

    public final void setFollowedUidList(ArrayList<String> arrayList) {
        this.followedUidList = arrayList;
    }

    public final void setFollowingUidList(ArrayList<String> arrayList) {
        this.followingUidList = arrayList;
    }
}
