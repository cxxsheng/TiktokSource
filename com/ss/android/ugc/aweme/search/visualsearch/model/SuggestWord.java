package com.ss.android.ugc.aweme.search.visualsearch.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class SuggestWord implements Serializable {

    @SerializedName("id")
    public String id;

    @SerializedName("prefix")
    public String prefix;

    @SerializedName("tag_text")
    public String tagText;

    @SerializedName("text")
    public String text;

    @SerializedName("type")
    public Integer type;

    public final String getId() {
        return this.id;
    }

    public final String getPrefix() {
        return this.prefix;
    }

    public final String getTagText() {
        return this.tagText;
    }

    public final String getText() {
        return this.text;
    }

    public final Integer getType() {
        return this.type;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setPrefix(String str) {
        this.prefix = str;
    }

    public final void setTagText(String str) {
        this.tagText = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setType(Integer num) {
        this.type = num;
    }
}
