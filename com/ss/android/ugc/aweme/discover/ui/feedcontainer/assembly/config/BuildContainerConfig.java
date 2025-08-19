package com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes15.dex */
public final class BuildContainerConfig implements Serializable {

    @SerializedName("btm_id_dict")
    public Map<String, String> btmIdDict;

    @SerializedName("enter_from")
    public String enterFrom;

    @SerializedName("enter_from_dict")
    public Map<String, String> enterFromDict;

    @SerializedName("force_update_when_click_more")
    public boolean forceUpdateWhenClickMore;

    @SerializedName("search_channel_dict")
    public Map<String, String> searchChannelDict;

    @SerializedName("btm_id")
    public String btmId = "";

    @SerializedName("search_channel")
    public String searchChannel = "";

    @SerializedName("search_type")
    public String searchType = "";

    public final String getBtmId() {
        return this.btmId;
    }

    public final Map<String, String> getBtmIdDict() {
        return this.btmIdDict;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final Map<String, String> getEnterFromDict() {
        return this.enterFromDict;
    }

    public final boolean getForceUpdateWhenClickMore() {
        return this.forceUpdateWhenClickMore;
    }

    public final String getSearchChannel() {
        return this.searchChannel;
    }

    public final Map<String, String> getSearchChannelDict() {
        return this.searchChannelDict;
    }

    public final String getSearchType() {
        return this.searchType;
    }

    public final void setBtmId(String str) {
        this.btmId = str;
    }

    public final void setBtmIdDict(Map<String, String> map) {
        this.btmIdDict = map;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEnterFromDict(Map<String, String> map) {
        this.enterFromDict = map;
    }

    public final void setForceUpdateWhenClickMore(boolean z) {
        this.forceUpdateWhenClickMore = z;
    }

    public final void setSearchChannel(String str) {
        this.searchChannel = str;
    }

    public final void setSearchChannelDict(Map<String, String> map) {
        this.searchChannelDict = map;
    }

    public final void setSearchType(String str) {
        this.searchType = str;
    }
}
