package com.ss.android.ugc.aweme.im.service.model;

import X.C1836800xn1;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes31.dex */
public final class CheckMsgInfo implements Serializable {
    public static final C1836800xn1 Companion = new Object() { // from class: X.0xn1
    };

    @SerializedName("block_members")
    public List<Long> blockMembers;

    @SerializedName("entry_limit_info")
    public List<EntryInfo> entryLimitInfos;

    @SerializedName("exists_members")
    public List<? extends IMUser> existsMembers;

    @SerializedName("group_category")
    public String groupCategory;

    @SerializedName("group_create_type")
    public String groupCreateType;

    @SerializedName("group_type")
    public String groupType;

    @SerializedName("invalid_members")
    public List<? extends IMUser> invalidMembers;

    @SerializedName("show_text")
    public String showText;

    @SerializedName("status_code")
    public Integer statusCode;

    @SerializedName("status_msg")
    public String statusMsg;

    public final List<Long> getBlockMembers() {
        return this.blockMembers;
    }

    public final List<EntryInfo> getEntryLimitInfos() {
        return this.entryLimitInfos;
    }

    public final List<IMUser> getExistsMembers() {
        return this.existsMembers;
    }

    public final String getGroupCategory() {
        return this.groupCategory;
    }

    public final String getGroupCreateType() {
        return this.groupCreateType;
    }

    public final String getGroupType() {
        return this.groupType;
    }

    public final List<IMUser> getInvalidMembers() {
        return this.invalidMembers;
    }

    public final String getShowText() {
        return this.showText;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("statusCode: ");
        sb.append(this.statusCode);
        sb.append(", statusMsg: ");
        sb.append(this.statusMsg);
        sb.append(", invalidMembers=");
        sb.append(this.invalidMembers);
        sb.append(", blockMembers=");
        sb.append(this.blockMembers);
        sb.append(",entryLimitInfos=");
        sb.append(this.entryLimitInfos);
        sb.append(", showText=");
        sb.append(this.showText);
        sb.append(" ,group_create_type=");
        sb.append(this.groupCreateType);
        sb.append(", group_type=");
        sb.append(this.groupType);
        sb.append(", group_category=");
        sb.append(this.groupCategory);
        return StringBuilderCache.release(sb);
    }

    public final void setBlockMembers(List<Long> list) {
        this.blockMembers = list;
    }

    public final void setEntryLimitInfos(List<EntryInfo> list) {
        this.entryLimitInfos = list;
    }

    public final void setExistsMembers(List<? extends IMUser> list) {
        this.existsMembers = list;
    }

    public final void setGroupCategory(String str) {
        this.groupCategory = str;
    }

    public final void setGroupCreateType(String str) {
        this.groupCreateType = str;
    }

    public final void setGroupType(String str) {
        this.groupType = str;
    }

    public final void setInvalidMembers(List<? extends IMUser> list) {
        this.invalidMembers = list;
    }

    public final void setShowText(String str) {
        this.showText = str;
    }

    public final void setStatusCode(Integer num) {
        this.statusCode = num;
    }

    public final void setStatusMsg(String str) {
        this.statusMsg = str;
    }
}
