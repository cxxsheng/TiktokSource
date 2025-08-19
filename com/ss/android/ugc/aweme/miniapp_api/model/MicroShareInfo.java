package com.ss.android.ugc.aweme.miniapp_api.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes38.dex */
public class MicroShareInfo implements Serializable {

    @SerializedName("channel")
    public String channel;

    public String getChannel() {
        return this.channel;
    }

    public void setChannel(String str) {
        this.channel = str;
    }
}
