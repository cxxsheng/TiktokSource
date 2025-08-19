package com.ss.android.ugc.aweme.setting.model;

import X.C02TQ;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes49.dex */
public class FriendTabStruct {

    @SerializedName("default_follow_tab")
    public boolean defaultFollowTab;

    @SerializedName("friend_tab_desc")
    public String friendTabDesc;

    public Class getGsonSetClass() {
        return FriendTabStruct.class;
    }

    public void setGsonField(String str, Object obj) {
        int iHashCode = str.hashCode();
        if (iHashCode == -1502173499) {
            if (str.equals("default_follow_tab")) {
                this.defaultFollowTab = C02TQ.LIZ(obj);
            }
        } else if (iHashCode == 1967629692 && str.equals("friend_tab_desc")) {
            this.friendTabDesc = C02TQ.LJI(obj);
        }
    }

    public String getFriendTabDesc() {
        return this.friendTabDesc;
    }

    public boolean isDefaultFollowTab() {
        return this.defaultFollowTab;
    }

    public FriendTabStruct setDefaultFollowTab(boolean z) {
        this.defaultFollowTab = z;
        return this;
    }

    public FriendTabStruct setFriendTabDesc(String str) {
        this.friendTabDesc = str;
        return this;
    }
}
