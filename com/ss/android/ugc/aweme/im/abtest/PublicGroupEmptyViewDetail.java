package com.ss.android.ugc.aweme.im.abtest;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes31.dex */
public final class PublicGroupEmptyViewDetail implements Serializable {

    @SerializedName("des")
    public String des;

    @SerializedName("icon")
    public String icon;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final String getDes() {
        return this.des;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setDes(String str) {
        this.des = str;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
