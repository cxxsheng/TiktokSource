package com.ss.android.ugc.aweme.im.sdk.group.review.autocreate;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes31.dex */
public final class AutoCreateInfoGetResponse implements Serializable {

    @SerializedName("auto_created_group_count")
    public int autoCreatedGroupCount;

    @SerializedName("group_entry_limit")
    public String groupEntryLimit;

    @SerializedName("max_auto_create_count")
    public int maxAutoCreateCount;

    @SerializedName("show_entrance")
    public int showEntrance;

    @SerializedName("status_code")
    public int statusCode;

    @SerializedName("switch_status")
    public int switchStatus;

    @SerializedName("status_msg")
    public String statusMsg = "";

    @SerializedName("name_prefix")
    public String namePrefix = "";

    @SerializedName("allow_ask_praise_user_join")
    public int allowAskPraiseUserJoin = 1;

    @SerializedName("allow_adv_user_join")
    public int allowAdvUserJoin = 1;

    @SerializedName("setting_valid")
    public int settingValid = 1;

    public final int getAllowAdvUserJoin() {
        return this.allowAdvUserJoin;
    }

    public final int getAllowAskPraiseUserJoin() {
        return this.allowAskPraiseUserJoin;
    }

    public final int getAutoCreatedGroupCount() {
        return this.autoCreatedGroupCount;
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

    public final int getSettingValid() {
        return this.settingValid;
    }

    public final int getShowEntrance() {
        return this.showEntrance;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final int getSwitchStatus() {
        return this.switchStatus;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("statusCode: ");
        sb.append(this.statusCode);
        sb.append(", statusMsg: ");
        sb.append(this.statusMsg);
        sb.append(", switchStatus: ");
        sb.append(this.switchStatus);
        sb.append(", namePrefix: ");
        sb.append(this.namePrefix);
        sb.append(", maxAutoCreateCount: ");
        sb.append(this.maxAutoCreateCount);
        sb.append(", groupEntryLimit: ");
        sb.append(this.groupEntryLimit);
        sb.append(", allowAskPraiseUserJoin: ");
        sb.append(this.allowAskPraiseUserJoin);
        sb.append(", allowAdvUserJoin: ");
        sb.append(this.allowAdvUserJoin);
        sb.append(", autoCreatedGroupCount: ");
        sb.append(this.autoCreatedGroupCount);
        sb.append(", showEntrance: ");
        sb.append(this.showEntrance);
        sb.append(", settingValid: ");
        sb.append(this.settingValid);
        return StringBuilderCache.release(sb);
    }

    public final void setAllowAdvUserJoin(int i) {
        this.allowAdvUserJoin = i;
    }

    public final void setAllowAskPraiseUserJoin(int i) {
        this.allowAskPraiseUserJoin = i;
    }

    public final void setAutoCreatedGroupCount(int i) {
        this.autoCreatedGroupCount = i;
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

    public final void setSettingValid(int i) {
        this.settingValid = i;
    }

    public final void setShowEntrance(int i) {
        this.showEntrance = i;
    }

    public final void setStatusCode(int i) {
        this.statusCode = i;
    }

    public final void setStatusMsg(String str) {
        this.statusMsg = str;
    }

    public final void setSwitchStatus(int i) {
        this.switchStatus = i;
    }
}
