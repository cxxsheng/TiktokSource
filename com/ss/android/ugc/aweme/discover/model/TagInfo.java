package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class TagInfo implements Serializable {

    @SerializedName("height")
    public Integer height;

    @SerializedName("icon")
    public String icon;

    @SerializedName("width")
    public Integer width;

    public final Integer getHeight() {
        return this.height;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public final void setHeight(Integer num) {
        this.height = num;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setWidth(Integer num) {
        this.width = num;
    }
}
