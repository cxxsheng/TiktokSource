package com.ss.android.ugc.aweme.im.sdk.group.review.autocreate;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes31.dex */
public final class AutoCreateInfoSetRequest implements Serializable {

    @SerializedName("max_auto_create_count")
    public int maxAutoCreateCount;

    @SerializedName("switch_status")
    public int switchStatus;

    @SerializedName("name_prefix")
    public String namePrefix = "";

    @SerializedName("group_entry_limit")
    public String groupEntryLimit = "";

    @SerializedName("allow_ask_praise_user_join")
    public int allowAskPraiseUserJoin = 1;

    @SerializedName("allow_adv_user_join")
    public int allowAdvUserJoin = 1;

    public final int getAllowAdvUserJoin() {
        return this.allowAdvUserJoin;
    }

    public final int getAllowAskPraiseUserJoin() {
        return this.allowAskPraiseUserJoin;
    }

    public final String getGroupEntryLimit() {
        return this.groupEntryLimit;
    }

    public final int getMaxAutoCreateCount() {
        return this.maxAutoCreateCount;
    }

    public final String getNamePrefix() {
        return this.namePrefix;
    }

    public final int getSwitchStatus() {
        return this.switchStatus;
    }

    public final void setAllowAdvUserJoin(int i) {
        this.allowAdvUserJoin = i;
    }

    public final void setAllowAskPraiseUserJoin(int i) {
        this.allowAskPraiseUserJoin = i;
    }

    public final void setGroupEntryLimit(String str) {
        this.groupEntryLimit = str;
    }

    public final void setMaxAutoCreateCount(int i) {
        this.maxAutoCreateCount = i;
    }

    public final void setNamePrefix(String str) {
        this.namePrefix = str;
    }

    public final void setSwitchStatus(int i) {
        this.switchStatus = i;
    }
}
