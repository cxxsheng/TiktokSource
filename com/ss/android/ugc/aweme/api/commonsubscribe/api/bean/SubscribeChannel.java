package com.ss.android.ugc.aweme.api.commonsubscribe.api.bean;

import X.InterfaceC390210FBo;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class SubscribeChannel implements Serializable, InterfaceC390210FBo<SubscribeChannel> {

    @SerializedName("default_show_status")
    public int defaultShowStatus;

    @SerializedName("icon_url")
    public String iconUrl;

    @SerializedName("channel_id")
    public String id;

    @SerializedName("sub_status")
    public int subStatus;

    @SerializedName("text_desc")
    public String textDesc;

    public final int getDefaultShowStatus() {
        return this.defaultShowStatus;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getId() {
        return this.id;
    }

    public final int getSubStatus() {
        return this.subStatus;
    }

    public final String getTextDesc() {
        return this.textDesc;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.InterfaceC390210FBo
    public SubscribeChannel clone() {
        SubscribeChannel subscribeChannel = new SubscribeChannel();
        subscribeChannel.id = this.id;
        subscribeChannel.textDesc = this.textDesc;
        subscribeChannel.iconUrl = this.iconUrl;
        subscribeChannel.subStatus = this.subStatus;
        subscribeChannel.defaultShowStatus = this.defaultShowStatus;
        return subscribeChannel;
    }

    public final void setDefaultShowStatus(int i) {
        this.defaultShowStatus = i;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setSubStatus(int i) {
        this.subStatus = i;
    }

    public final void setTextDesc(String str) {
        this.textDesc = str;
    }

    public final void update(SubscribeChannel subscribeChannel) {
        if (subscribeChannel == null) {
            return;
        }
        this.id = subscribeChannel.id;
        this.textDesc = subscribeChannel.textDesc;
        this.iconUrl = subscribeChannel.iconUrl;
        this.subStatus = subscribeChannel.subStatus;
        this.defaultShowStatus = subscribeChannel.defaultShowStatus;
    }
}
