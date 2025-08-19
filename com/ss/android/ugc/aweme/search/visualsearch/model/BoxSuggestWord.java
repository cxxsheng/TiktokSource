package com.ss.android.ugc.aweme.search.visualsearch.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class BoxSuggestWord implements Serializable {

    @SerializedName("id")
    public String id;

    @SerializedName("text")
    public String text;

    public final String getId() {
        return this.id;
    }

    public final String getText() {
        return this.text;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setText(String str) {
        this.text = str;
    }
}
