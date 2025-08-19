package com.ss.android.ugc.aweme.ad.comment.fragment.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class Tag implements Serializable {

    @SerializedName("count")
    public int count;

    @SerializedName("name")
    public String name;

    @SerializedName("tag_id")
    public String tagId;

    public final int getCount() {
        return this.count;
    }

    public final String getName() {
        return this.name;
    }

    public final String getTagId() {
        return this.tagId;
    }

    public final void setCount(int i) {
        this.count = i;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setTagId(String str) {
        this.tagId = str;
    }
}
