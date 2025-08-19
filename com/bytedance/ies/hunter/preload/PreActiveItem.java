package com.bytedance.ies.hunter.preload;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes26.dex */
public class PreActiveItem implements Serializable {

    @SerializedName("action")
    public final String action;

    @SerializedName("channel_name")
    public final String channelName;

    @SerializedName("deploy_type")
    public final String deployType;

    @SerializedName("position_id_str")
    public final String positionIdStr;

    public final String getAction() {
        return this.action;
    }

    public final String getChannelName() {
        return this.channelName;
    }

    public final String getDeployType() {
        return this.deployType;
    }

    public final String getPositionIdStr() {
        return this.positionIdStr;
    }

    public PreActiveItem() {
        this(null, null, "active", null);
    }

    public PreActiveItem(String str, String str2, String str3, String str4) {
        this.positionIdStr = str;
        this.channelName = str2;
        this.action = str3;
        this.deployType = str4;
    }
}
