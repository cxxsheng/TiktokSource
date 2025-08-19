package com.ss.android.ugc.aweme.discover.commodity.api.v3;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes20.dex */
public final class ResultSectionConfig implements Serializable {

    @SerializedName("channel")
    public String channel;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> extra;

    @SerializedName("search_id")
    public String searchId;

    @SerializedName("section_id")
    public String sectionId;

    @SerializedName("section_name")
    public String sectionName;

    @SerializedName("tab_name")
    public String tabName;

    @SerializedName("tab_type")
    public String tabType;

    public final String getChannel() {
        return this.channel;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final String getSectionId() {
        return this.sectionId;
    }

    public final String getSectionName() {
        return this.sectionName;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public final String getTabType() {
        return this.tabType;
    }

    public final void setChannel(String str) {
        this.channel = str;
    }

    public final void setExtra(Map<String, String> map) {
        this.extra = map;
    }

    public final void setSearchId(String str) {
        this.searchId = str;
    }

    public final void setSectionId(String str) {
        this.sectionId = str;
    }

    public final void setSectionName(String str) {
        this.sectionName = str;
    }

    public final void setTabName(String str) {
        this.tabName = str;
    }

    public final void setTabType(String str) {
        this.tabType = str;
    }
}
