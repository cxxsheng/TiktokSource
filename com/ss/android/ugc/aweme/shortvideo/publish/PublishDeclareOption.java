package com.ss.android.ugc.aweme.shortvideo.publish;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes11.dex */
public final class PublishDeclareOption {

    @SerializedName("choose_value")
    public String chooseValue;

    @SerializedName("group")
    public String group;

    @SerializedName("icon_url")
    public String iconUrl;

    @SerializedName("relate_pic_url")
    public String picUrl;
    public boolean selected;

    @SerializedName("select_url")
    public String selectedIcon;

    @SerializedName("text")
    public String text;

    @SerializedName("jump_url")
    public String url;

    public final String getChooseValue() {
        return this.chooseValue;
    }

    public final String getGroup() {
        return this.group;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getPicUrl() {
        return this.picUrl;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public final String getSelectedIcon() {
        return this.selectedIcon;
    }

    public final String getText() {
        return this.text;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setChooseValue(String str) {
        this.chooseValue = str;
    }

    public final void setGroup(String str) {
        this.group = str;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setPicUrl(String str) {
        this.picUrl = str;
    }

    public final void setSelected(boolean z) {
        this.selected = z;
    }

    public final void setSelectedIcon(String str) {
        this.selectedIcon = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }
}
