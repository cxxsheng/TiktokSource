package com.ss.android.ugc.aweme.comment.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class CommentLabelStruct implements Serializable {

    @SerializedName("url")
    public String labelClickUrl;

    @SerializedName("color")
    public String labelColor;

    @SerializedName("icon")
    public UrlModel labelIcon;

    @SerializedName("text")
    public String labelText;

    @SerializedName("type")
    public int labelType = -1;

    public final String getLabelClickUrl() {
        return this.labelClickUrl;
    }

    public final String getLabelColor() {
        return this.labelColor;
    }

    public final UrlModel getLabelIcon() {
        return this.labelIcon;
    }

    public final String getLabelText() {
        return this.labelText;
    }

    public final int getLabelType() {
        return this.labelType;
    }

    public final void setLabelClickUrl(String str) {
        this.labelClickUrl = str;
    }

    public final void setLabelColor(String str) {
        this.labelColor = str;
    }

    public final void setLabelIcon(UrlModel urlModel) {
        this.labelIcon = urlModel;
    }

    public final void setLabelText(String str) {
        this.labelText = str;
    }

    public final void setLabelType(int i) {
        this.labelType = i;
    }
}
