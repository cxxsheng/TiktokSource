package com.bytedance.oscar.channel.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes14.dex */
public final class Logs {

    @SerializedName("network_replay_url")
    public String networkReplayUrl = "";

    public final String getNetworkReplayUrl() {
        return this.networkReplayUrl;
    }

    public final void setNetworkReplayUrl(String str) {
        this.networkReplayUrl = str;
    }
}
