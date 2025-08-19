package com.ss.android.ugc.aweme.playlet.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes28.dex */
public final class RelatedItemTagInfo implements Serializable {

    @SerializedName("sort_index")
    public int sortIndex;

    @SerializedName("tag")
    public int tag;

    @SerializedName("tag_name")
    public String tagName;

    public final int getSortIndex() {
        return this.sortIndex;
    }

    public final int getTag() {
        return this.tag;
    }

    public final String getTagName() {
        return this.tagName;
    }

    public final void setSortIndex(int i) {
        this.sortIndex = i;
    }

    public final void setTag(int i) {
        this.tag = i;
    }

    public final void setTagName(String str) {
        this.tagName = str;
    }
}
