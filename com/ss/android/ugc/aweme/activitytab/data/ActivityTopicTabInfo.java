package com.ss.android.ugc.aweme.activitytab.data;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes47.dex */
public final class ActivityTopicTabInfo implements Serializable {

    @SerializedName("ddl_time")
    public long ddlTime;

    @SerializedName("is_disabled")
    public boolean isDisabled;

    @SerializedName("channel_info")
    public ActivityTopicTabConfig tabConfig;

    @SerializedName("version_id")
    public int version;

    @SerializedName("entry_id")
    public String entryId = "";

    @SerializedName("enter_from")
    public String enterFrom = "";

    public final long getDdlTime() {
        return this.ddlTime;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEntryId() {
        return this.entryId;
    }

    public final ActivityTopicTabConfig getTabConfig() {
        return this.tabConfig;
    }

    public final int getVersion() {
        return this.version;
    }

    public final boolean isDisabled() {
        return this.isDisabled;
    }

    public final void setDdlTime(long j) {
        this.ddlTime = j;
    }

    public final void setDisabled(boolean z) {
        this.isDisabled = z;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEntryId(String str) {
        this.entryId = str;
    }

    public final void setTabConfig(ActivityTopicTabConfig activityTopicTabConfig) {
        this.tabConfig = activityTopicTabConfig;
    }

    public final void setVersion(int i) {
        this.version = i;
    }
}
