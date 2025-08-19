package com.ss.android.ugc.aweme.im.sdk.workbench.detail.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes38.dex */
public final class SubCardInfo implements Serializable {

    @SerializedName("attention")
    public String attention;

    @SerializedName("desc")
    public String desc;

    @SerializedName("icon")
    public String icon;

    public final String getAttention() {
        return this.attention;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final void setAttention(String str) {
        this.attention = str;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }
}
