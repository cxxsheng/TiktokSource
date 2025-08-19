package com.ss.android.ugc.aweme.collect.component;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes52.dex */
public final class DitoLabel implements Serializable {

    @SerializedName("icon_url")
    public final UrlModel imageUrl;

    @SerializedName("selector_type")
    public final int labelType;

    @SerializedName("selector_value")
    public String labelValue;

    @SerializedName("name")
    public final String text;

    public final UrlModel getImageUrl() {
        return this.imageUrl;
    }

    public final int getLabelType() {
        return this.labelType;
    }

    public final String getLabelValue() {
        return this.labelValue;
    }

    public final String getText() {
        return this.text;
    }

    public DitoLabel() {
        this(null, null, 0, null);
    }

    public final void setLabelValue(String str) {
        this.labelValue = str;
    }

    public DitoLabel(UrlModel urlModel, String str, int i, String str2) {
        this.imageUrl = urlModel;
        this.text = str;
        this.labelType = i;
        this.labelValue = str2;
    }
}
