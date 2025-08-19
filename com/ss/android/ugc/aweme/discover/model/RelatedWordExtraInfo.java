package com.ss.android.ugc.aweme.discover.model;

import X.C709902j8;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes30.dex */
public final class RelatedWordExtraInfo implements Serializable {

    @SerializedName("schema")
    public String schema;

    @SerializedName("related_hot")
    public String relatedHot = "";

    @SerializedName("words_type")
    public String wordsType = "";

    @SerializedName("img_desc")
    public final String imgDesc = "";

    @SerializedName("img_url")
    public final String imgUrl = "";

    @SerializedName("img_height")
    public final String imgHeight = "";

    @SerializedName("img_width")
    public final String imgWidth = "";

    @SerializedName("accessibility_text")
    public String accessibilityText = "";

    public final String getAccessibilityText() {
        return this.accessibilityText;
    }

    public final String getImgDesc() {
        return this.imgDesc;
    }

    public final String getImgHeight() {
        return this.imgHeight;
    }

    public final String getImgUrl() {
        return this.imgUrl;
    }

    public final String getImgWidth() {
        return this.imgWidth;
    }

    public final String getRelatedHot() {
        return this.relatedHot;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getWordsType() {
        return this.wordsType;
    }

    public int hashCode() {
        String str = this.schema;
        int iHashCode = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        }
        return 31 + iHashCode;
    }

    public final void setAccessibilityText(String str) {
        this.accessibilityText = str;
    }

    public final void setRelatedHot(String str) {
        this.relatedHot = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setWordsType(String str) {
        this.wordsType = str;
    }

    public boolean equals(Object obj) {
        String str;
        if (this == obj) {
            return true;
        }
        RelatedWordExtraInfo relatedWordExtraInfo = (RelatedWordExtraInfo) obj;
        String str2 = this.schema;
        if (relatedWordExtraInfo != null) {
            str = relatedWordExtraInfo.schema;
        } else {
            str = null;
        }
        return C709902j8.LIZ(str2, str);
    }
}
