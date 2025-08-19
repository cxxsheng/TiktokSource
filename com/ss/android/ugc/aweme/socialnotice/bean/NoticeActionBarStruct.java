package com.ss.android.ugc.aweme.socialnotice.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.HashMap;

/* loaded from: classes44.dex */
public final class NoticeActionBarStruct implements Serializable {

    @SerializedName("action_bar_type")
    public int actionBarType = 1;

    @SerializedName("background_color")
    public Color backgroundColor;

    @SerializedName("extra_map")
    public HashMap<String, String> extra;

    @SerializedName("icon")
    public IconUrl iconUrl;

    @SerializedName("schema")
    public String schema;

    @SerializedName("text")
    public String text;

    @SerializedName("text_color")
    public Color textColor;

    public final int getActionBarType() {
        return this.actionBarType;
    }

    public final Color getBackgroundColor() {
        return this.backgroundColor;
    }

    public final HashMap<String, String> getExtra() {
        return this.extra;
    }

    public final IconUrl getIconUrl() {
        return this.iconUrl;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getText() {
        return this.text;
    }

    public final Color getTextColor() {
        return this.textColor;
    }

    public final void setActionBarType(int i) {
        this.actionBarType = i;
    }

    public final void setBackgroundColor(Color color) {
        this.backgroundColor = color;
    }

    public final void setExtra(HashMap<String, String> map) {
        this.extra = map;
    }

    public final void setIconUrl(IconUrl iconUrl) {
        this.iconUrl = iconUrl;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTextColor(Color color) {
        this.textColor = color;
    }
}
