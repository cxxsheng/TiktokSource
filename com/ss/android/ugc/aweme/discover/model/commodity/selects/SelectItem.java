package com.ss.android.ugc.aweme.discover.model.commodity.selects;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes49.dex */
public class SelectItem {

    @SerializedName("english_text")
    public String englishText;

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
}
