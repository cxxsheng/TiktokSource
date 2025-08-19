package com.ss.android.ugc.aweme.search.common.absettings;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes26.dex */
public final class ProjectConfig implements Serializable {

    @SerializedName("online_ak")
    public String onlineAk = "";

    @SerializedName("local_test_ak")
    public String localTestAk = "";

    @SerializedName("type")
    public String type = "";

    @SerializedName("name")
    public String name = "";

    @SerializedName("start_time")
    public Long startTime = 0L;

    @SerializedName("end_time")
    public Long endTime = 0L;

    @SerializedName("fetch_frequency")
    public Long fetchFrequency = 0L;

    @SerializedName("fetch_when")
    public List<String> fetchWhen = new ArrayList();

    public final Long getEndTime() {
        return this.endTime;
    }

    public final Long getFetchFrequency() {
        return this.fetchFrequency;
    }

    public final List<String> getFetchWhen() {
        return this.fetchWhen;
    }

    public final String getLocalTestAk() {
        return this.localTestAk;
    }

    public final String getName() {
        return this.name;
    }

    public final String getOnlineAk() {
        return this.onlineAk;
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public final String getType() {
        return this.type;
    }

    public final void setEndTime(Long l) {
        this.endTime = l;
    }

    public final void setFetchFrequency(Long l) {
        this.fetchFrequency = l;
    }

    public final void setFetchWhen(List<String> list) {
        this.fetchWhen = list;
    }

    public final void setLocalTestAk(String str) {
        this.localTestAk = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setOnlineAk(String str) {
        this.onlineAk = str;
    }

    public final void setStartTime(Long l) {
        this.startTime = l;
    }

    public final void setType(String str) {
        this.type = str;
    }
}
