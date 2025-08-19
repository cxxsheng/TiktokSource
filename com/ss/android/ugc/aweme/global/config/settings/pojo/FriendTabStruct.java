package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes49.dex */
public class FriendTabStruct {

    @SerializedName("default_follow_tab")
    public Boolean defaultFollowTab;

    @SerializedName("friend_tab_desc")
    public String friendTabDesc;

    public Boolean getDefaultFollowTab() throws NullValueException {
        Boolean bool = this.defaultFollowTab;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public String getFriendTabDesc() throws NullValueException {
        String str = this.friendTabDesc;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }
}
