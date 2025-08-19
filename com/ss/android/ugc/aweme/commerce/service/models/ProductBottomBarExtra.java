package com.ss.android.ugc.aweme.commerce.service.models;

import X.C1326040kVD;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes22.dex */
public final class ProductBottomBarExtra implements Serializable {
    public static final C1326040kVD Companion = new Object() { // from class: X.0kVD
    };

    @SerializedName("label_name")
    public String labelName;

    @SerializedName("tag_level")
    public Integer tagLevel;

    @SerializedName("tag_name")
    public String tagName;

    public final String getLabelName() {
        return this.labelName;
    }

    public final Integer getTagLevel() {
        return this.tagLevel;
    }

    public final String getTagName() {
        return this.tagName;
    }

    public final void setLabelName(String str) {
        this.labelName = str;
    }

    public final void setTagLevel(Integer num) {
        this.tagLevel = num;
    }

    public final void setTagName(String str) {
        this.tagName = str;
    }
}
