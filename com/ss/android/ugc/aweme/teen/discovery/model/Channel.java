package com.ss.android.ugc.aweme.teen.discovery.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes22.dex */
public final class Channel implements Serializable {

    @SerializedName("icon")
    public UrlModel channelIcon;

    @SerializedName("channel_id")
    public String channelId;

    @SerializedName("channel_name")
    public String channelName;

    @SerializedName("channel_type")
    public int channelType = 1;

    @SerializedName("kind")
    public int kind;

    @SerializedName("title_icon")
    public UrlModel titleIcon;

    public final UrlModel getChannelIcon() {
        return this.channelIcon;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final String getChannelName() {
        return this.channelName;
    }

    public final int getChannelType() {
        return this.channelType;
    }

    public final int getKind() {
        return this.kind;
    }

    public final UrlModel getTitleIcon() {
        return this.titleIcon;
    }

    public final void setChannelIcon(UrlModel urlModel) {
        this.channelIcon = urlModel;
    }

    public final void setChannelId(String str) {
        this.channelId = str;
    }

    public final void setChannelName(String str) {
        this.channelName = str;
    }

    public final void setChannelType(int i) {
        this.channelType = i;
    }

    public final void setKind(int i) {
        this.kind = i;
    }

    public final void setTitleIcon(UrlModel urlModel) {
        this.titleIcon = urlModel;
    }
}
