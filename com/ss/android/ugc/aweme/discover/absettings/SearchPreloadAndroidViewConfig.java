package com.ss.android.ugc.aweme.discover.absettings;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class SearchPreloadAndroidViewConfig implements Serializable {

    @SerializedName("tag_name")
    public String tagName = "";

    @SerializedName("amount")
    public int amount = 1;

    public final int getAmount() {
        return this.amount;
    }

    public final String getTagName() {
        return this.tagName;
    }

    public final void setAmount(int i) {
        this.amount = i;
    }

    public final void setTagName(String str) {
        this.tagName = str;
    }
}
