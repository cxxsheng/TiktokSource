package com.ss.android.ugc.aweme.flower.packet;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes44.dex */
public final class BtnStateConfig implements Serializable {

    @SerializedName("co_bg")
    public String bgColor;

    @SerializedName("ic_url")
    public String iconUrl;

    @SerializedName("need_ic")
    public boolean needIcon = true;

    @SerializedName("text")
    public String text;

    @SerializedName("co_text")
    public String textColor;

    public final String getBgColor() {
        return this.bgColor;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final boolean getNeedIcon() {
        return this.needIcon;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final void setBgColor(String str) {
        this.bgColor = str;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setNeedIcon(boolean z) {
        this.needIcon = z;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTextColor(String str) {
        this.textColor = str;
    }
}
