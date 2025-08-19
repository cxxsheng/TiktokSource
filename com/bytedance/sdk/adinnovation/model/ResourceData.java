package com.bytedance.sdk.adinnovation.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes12.dex */
public class ResourceData implements Serializable {

    @SerializedName("channel_names")
    public List<String> channelNames;

    public List<String> getChannelNames() {
        return this.channelNames;
    }

    public void setChannelNames(List<String> list) {
        this.channelNames = list;
    }
}
