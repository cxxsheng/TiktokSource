package com.ss.android.ugc.aweme.teen.base.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenChannel implements Serializable {

    @SerializedName("channel_id")
    public String channelId;

    @SerializedName("channel_name")
    public String channelName;
    public Integer clientIcon;

    @SerializedName("icon")
    public UrlModel icon;

    public final TeenChannel copy(String str, String str2, UrlModel urlModel) {
        return new TeenChannel(str, str2, urlModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenChannel)) {
            return false;
        }
        TeenChannel teenChannel = (TeenChannel) obj;
        return Intrinsics.areEqual(this.channelId, teenChannel.channelId) && Intrinsics.areEqual(this.channelName, teenChannel.channelName) && Intrinsics.areEqual(this.icon, teenChannel.icon);
    }

    public int hashCode() {
        String str = this.channelId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.channelName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel = this.icon;
        return iHashCode2 + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenChannel(channelId=");
        sb.append(this.channelId);
        sb.append(", channelName=");
        sb.append(this.channelName);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final String getChannelName() {
        return this.channelName;
    }

    public final Integer getClientIcon() {
        return this.clientIcon;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public TeenChannel() {
        this(null, null, null);
    }

    public final void setChannelId(String str) {
        this.channelId = str;
    }

    public final void setChannelName(String str) {
        this.channelName = str;
    }

    public final void setClientIcon(Integer num) {
        this.clientIcon = num;
    }

    public final void setIcon(UrlModel urlModel) {
        this.icon = urlModel;
    }

    public TeenChannel(String str, String str2, UrlModel urlModel) {
        this.channelId = str;
        this.channelName = str2;
        this.icon = urlModel;
    }
}
